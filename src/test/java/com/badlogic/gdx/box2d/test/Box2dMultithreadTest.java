package com.badlogic.gdx.box2d.test;

import com.badlogic.gdx.box2d.Box2d;
import com.badlogic.gdx.box2d.enums.b2BodyType;
import com.badlogic.gdx.box2d.structs.b2BodyDef;
import com.badlogic.gdx.box2d.structs.b2BodyId;
import com.badlogic.gdx.box2d.structs.b2Polygon;
import com.badlogic.gdx.box2d.structs.b2Rot;
import com.badlogic.gdx.box2d.structs.b2ShapeDef;
import com.badlogic.gdx.box2d.structs.b2Vec2;
import com.badlogic.gdx.box2d.structs.b2WorldDef;
import com.badlogic.gdx.box2d.structs.b2WorldId;
import com.badlogic.gdx.jnigen.runtime.closure.ClosureObject;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static com.badlogic.gdx.box2d.Box2d.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Box2dMultithreadTest {

    private static final int e_columns = 10;
    private static final int e_rows = 10;
    private static final int e_count = e_columns * e_rows;

    public static void tiltedStacks(int testIndex, int workerCount, b2Vec2[][] finalPositions, b2Rot[][] finalRotations) {

        AtomicInteger taskCount = new AtomicInteger(0);
        AtomicInteger completed = new AtomicInteger();
        HashMap<Long, Future<?>> userTasks = new HashMap<>();
        ExecutorService executor = Executors.newFixedThreadPool(workerCount);

        ClosureObject<Box2d.b2EnqueueTaskCallbackFcn> enqueueTask = ClosureObject.fromClosure((task, context, userContext) -> {
            long handle = taskCount.incrementAndGet();
            userTasks.put(handle, executor.submit(() -> {
                task.getClosure().b2TaskCallbackFcn_call(context);
                completed.incrementAndGet();
            }));
            return new VoidPointer(handle, false);
        });

        ClosureObject<Box2d.b2FinishTaskCallbackFcn> finishTask = ClosureObject.fromClosure((userTask, userContext) -> {
            try {
                userTasks.remove(userTask.getPointer()).get();
            } catch (InterruptedException | ExecutionException e) {
                throw new RuntimeException(e);
            }
        });

        b2WorldDef worldDef = b2DefaultWorldDef();
        worldDef.enqueueTask(enqueueTask);
        worldDef.finishTask(finishTask);
        worldDef.workerCount(workerCount);
        worldDef.enableSleep(false);

        b2WorldId worldId = b2CreateWorld(worldDef.asPointer());
        try {
            simulate(testIndex, worldId, finalPositions, finalRotations);
            assertTrue(userTasks.isEmpty(), "Each non-null task handle needs a finish callback");
            if (workerCount > 1) assertTrue(taskCount.get() > 0, "Expected custom task submissions");
            assertEquals(taskCount.get(), completed.get());
        } finally {
            executor.shutdown();
            try {
                if (!executor.awaitTermination(5, TimeUnit.SECONDS)) executor.shutdownNow();
            } catch (InterruptedException e) {
                executor.shutdownNow();
                Thread.currentThread().interrupt();
            }
            b2DestroyWorld(worldId);
            finishTask.free();
            enqueueTask.free();
        }
    }

    private static void simulate(int testIndex, b2WorldId worldId, b2Vec2[][] finalPositions, b2Rot[][] finalRotations) {
        b2BodyId[] bodies = new b2BodyId[e_count];

        {
            b2BodyDef bd = b2DefaultBodyDef();
            bd.position().x(0.0f);
            bd.position().y(-1.0f);
            b2BodyId groundId = b2CreateBody(worldId, bd.asPointer());

            b2Polygon box = b2MakeBox(1000.0f, 1.0f);
            b2ShapeDef sd = b2DefaultShapeDef();
            b2CreatePolygonShape(groundId, sd.asPointer(), box.asPointer());
        }

        b2Polygon box = b2MakeRoundedBox(0.45f, 0.45f, 0.05f);
        b2ShapeDef sd = b2DefaultShapeDef();
        sd.density(1.0f);
        sd.material().friction(0.3f);

        float offset = 0.2f;
        float dx = 5.0f;
        float xroot = -0.5f * dx * (e_columns - 1.0f);

        for (int j = 0; j < e_columns; ++j) {
            float x = xroot + j * dx;
            for (int i = 0; i < e_rows; ++i) {
                b2BodyDef bd = b2DefaultBodyDef();
                bd.type(b2BodyType.b2_dynamicBody);
                int n = j * e_rows + i;
                bd.position().x(x + offset * i);
                bd.position().y(0.5f + 1.0f * i);

                b2BodyId bodyId = b2CreateBody(worldId, bd.asPointer());
                bodies[n] = bodyId;
                b2CreatePolygonShape(bodyId, sd.asPointer(), box.asPointer());
            }
        }

        float timeStep = 1.0f / 60.0f;
        int subStepCount = 3;
        for (int i = 0; i < 100; ++i) {
            b2World_Step(worldId, timeStep, subStepCount);
        }

        for (int i = 0; i < e_count; ++i) {
            finalPositions[testIndex][i] = b2Body_GetPosition(bodies[i]);
            finalRotations[testIndex][i] = b2Body_GetRotation(bodies[i]);
        }

    }

    // Test multithreaded determinism
    @Test
    public void MultithreadingTest() {

        Box2d.initialize();

        b2Vec2[][] finalPositions = new b2Vec2[2][e_count];
        b2Rot[][] finalRotations = new b2Rot[2][e_count];
        // Test with 4 threads
        tiltedStacks(0, 4, finalPositions, finalRotations);
        // Test with 1 thread
        tiltedStacks(1, 1, finalPositions, finalRotations);

        // Both runs should produce identical results
        for (int i = 0; i < e_count; ++i) {
            b2Vec2 p1 = finalPositions[0][i];
            b2Vec2 p2 = finalPositions[1][i];
            b2Rot rot1 = finalRotations[0][i];
            b2Rot rot2 = finalRotations[1][i];

            assertEquals(p1.x(), p2.x());
            assertEquals(p1.y(), p2.y());
            assertEquals(rot1.c(), rot2.c());
            assertEquals(rot1.s(), rot2.s());
        }
    }
}
