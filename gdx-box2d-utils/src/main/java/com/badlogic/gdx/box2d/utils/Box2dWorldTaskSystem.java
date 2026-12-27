package com.badlogic.gdx.box2d.utils;

import com.badlogic.gdx.box2d.Box2d;
import com.badlogic.gdx.box2d.Constants;
import com.badlogic.gdx.box2d.structs.b2WorldDef;
import com.badlogic.gdx.jnigen.runtime.closure.ClosureObject;
import com.badlogic.gdx.jnigen.runtime.closure.PointingPoolManager;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.utils.Disposable;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.AbstractQueuedSynchronizer;

/**
 * This class implements a basic TaskSystem in java, for multithreading of a box2d world.
 * One {@link Box2dWorldTaskSystem} handles one world.
 * The MultiThreader will create and keep alive the configured amount of workers,
 * After every world step, {@link Box2dWorldTaskSystem#afterStep()} needs to be called.
 * After the world is destroyed, {@link Box2dWorldTaskSystem#dispose()} needs to be called.
 * This class, like box2d, is not thread safe.
 */
public class Box2dWorldTaskSystem implements Disposable {

    private final Thread[] workers;
    private final int numWorkers;
    private final AtomicInteger aliveWorkers;
    private final Box2dWorldTaskSystemDeathHandler deathHandler;
    private final Box2dTask[] tasks = new Box2dTask[Constants.B2_MAX_TASKS];
    private final BlockingQueue<Box2dTask> ready = new ArrayBlockingQueue<>(tasks.length);
    private final ClosureObject<Box2d.b2EnqueueTaskCallbackFcn> enqueueTaskCallback;
    private final ClosureObject<Box2d.b2FinishTaskCallbackFcn> finishTaskCallback;
    private final VoidPointer taskHandle = new VoidPointer(0L, false);

    private int taskCount = 0;
    private volatile boolean running = true;

    /**
     * This method creates and configures a {@link b2WorldDef} to use a newly created {@link Box2dWorldTaskSystem}
     *
     * After the world is destroyed, {@link Box2dWorldTaskSystem#dispose()} needs to be called.
     *
     * @param worldDef The world to configure
     * @param numWorkers The amount of worker
     * @param deathHandler Handler for when the task system dies. see {@link Box2dWorldTaskSystemDeathHandler}
     * @param enablePooling Whether the TaskSystem should avoid per-frame allocation
     * @return The created {@link Box2dWorldTaskSystem}
     */
    public static Box2dWorldTaskSystem createForWorld(b2WorldDef worldDef, int numWorkers, Box2dWorldTaskSystemDeathHandler deathHandler, boolean enablePooling) {
        Box2dWorldTaskSystem multiThreader = new Box2dWorldTaskSystem(numWorkers, deathHandler, enablePooling);
        multiThreader.configureForWorld(worldDef);
        return multiThreader;
    }

    private Box2dWorldTaskSystem(int numWorkers, Box2dWorldTaskSystemDeathHandler deathHandler, boolean enablePooling) {
        if (numWorkers <= 1)
            throw new IllegalArgumentException("Number of workers must be greater than 1");

        numWorkers = Math.min(numWorkers, Constants.B2_MAX_WORKERS);
        this.numWorkers = numWorkers;
        this.workers = new Thread[numWorkers];
        this.aliveWorkers = new AtomicInteger(numWorkers);
        this.deathHandler = deathHandler;

        for (int i = 0; i < tasks.length; i++) tasks[i] = new Box2dTask();

        for (int i = 0; i < numWorkers; i++) {
            final int workerId = i;
            workers[i] = new Thread(() -> {
                try {
                    while (running) ready.take().execute();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    if (running)
                        onThreadDies();
                }
            }, "Box2d-Worker-" + workerId);
            workers[i].setDaemon(true);
            workers[i].start();
        }

        enqueueTaskCallback = ClosureObject.fromClosure((task, taskContext, userContext) -> {
            if (!running)
                throw new IllegalStateException("Scheduler shut down");
            // Box2D owns partitioning and worker indices. Invoke each submitted context exactly once.
            if (taskCount == tasks.length) {
                task.getClosure().b2TaskCallbackFcn_call(taskContext);
                return VoidPointer.NULL;
            }
            Box2dTask submitted = tasks[taskCount++];
            submitted.prepare(task, taskContext);
            ready.add(submitted);
            taskHandle.setPointer(taskCount);
            return taskHandle;
        });

        finishTaskCallback = ClosureObject.fromClosure((userTask, userContext) -> {
            if (!running)
                throw new IllegalStateException("Scheduler shut down");

            int taskId = (int) userTask.getPointer() - 1;
            try {
                tasks[taskId].await();
            } catch (InterruptedException e) {
                throw new Box2dWorldTaskSystemInterruptException(e);
            }
        });

        if (enablePooling) {
            PointingPoolManager poolManager = new PointingPoolManager(2);
            poolManager.addPool(VoidPointer::new, 2);
            enqueueTaskCallback.setPoolManager(poolManager);
            finishTaskCallback.setPoolManager(poolManager);
        }
    }

    private void onThreadDies() {
        if (aliveWorkers.getAndDecrement() == numWorkers) {
            deathHandler.taskSystemDied();
        }
    }

    private void configureForWorld(b2WorldDef worldDef) {
        worldDef.enqueueTask(enqueueTaskCallback);
        worldDef.finishTask(finishTaskCallback);
        worldDef.workerCount(numWorkers);
    }

    /**
     * This method needs to be called after every world step
     */
    public void afterStep() {
        taskCount = 0;
    }

    /**
     * Cleans up all resources. Should not be called before destroying the world.
     */
    @Override
    public void dispose() {
        running = false;

        for (Thread worker : workers) {
            worker.interrupt();
            try {
                worker.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        enqueueTaskCallback.free();
        finishTaskCallback.free();
    }

    private static class Box2dTask extends AbstractQueuedSynchronizer {
        private ClosureObject<Box2d.b2TaskCallbackFcn> task;
        private final VoidPointer taskContext = new VoidPointer(0L, false);

        void prepare(ClosureObject<Box2d.b2TaskCallbackFcn> task, VoidPointer context) {
            this.task = task;
            // The callback's pointer wrapper may return to its pool as soon as enqueue returns.
            taskContext.setPointer(context.getPointer());
            setState(1);
        }

        void execute() {
            task.getClosure().b2TaskCallbackFcn_call(taskContext);
            releaseShared(1);
        }

        void await() throws InterruptedException {
            acquireSharedInterruptibly(1);
        }

        @Override
        protected int tryAcquireShared(int acquires) {
            return getState() == 0 ? 1 : -1;
        }

        @Override
        protected boolean tryReleaseShared(int releases) {
            setState(0);
            return true;
        }
    }

    public static class Box2dWorldTaskSystemInterruptException extends RuntimeException {
        public Box2dWorldTaskSystemInterruptException(InterruptedException e) {
            super(e);
        }
    }

    @FunctionalInterface
    public interface Box2dWorldTaskSystemDeathHandler {
        /**
         * So, your task system died, hooray! This was caused by an exception on a worker thread. <br>
         * The most important thing to do now is, to call {@link Thread#interrupt()} on the thread, that runs {@link Box2d#b2World_Step}.<br>
         * This will make your {@link Box2d#b2World_Step} method throw a {@link Box2dWorldTaskSystemInterruptException}.<br>
         * Now you have two options:<br>
         * 1. Let everything crash and don't catch the exception <br>
         * 2. Catch the exception and handle it gracefully. After you caught the exception, you can safely dispose the current TaskSystem.
         *      You should also be able to gracefully tear down the world, but that's more risky. In any case, you shouldn't use the world further and create a new one. <br>
         * The exception that made the worker thread crash can be seen over the {@link Thread#setDefaultUncaughtExceptionHandler}}
         */
        void taskSystemDied();
    }

}
