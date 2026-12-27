// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;
import com.badlogic.gdx.box2d.structs.b2Vec2;
import com.badlogic.gdx.jnigen.runtime.closure.ClosureObject;
import com.badlogic.gdx.box2d.Box2d.b2FrictionCallbackFcn;
import com.badlogic.gdx.box2d.Box2d_Internal.b2FrictionCallbackFcn_Internal;
import com.badlogic.gdx.box2d.Box2d.b2RestitutionCallbackFcn;
import com.badlogic.gdx.box2d.Box2d_Internal.b2RestitutionCallbackFcn_Internal;
import com.badlogic.gdx.box2d.Box2d.b2EnqueueTaskCallbackFcn;
import com.badlogic.gdx.box2d.Box2d_Internal.b2EnqueueTaskCallbackFcn_Internal;
import com.badlogic.gdx.box2d.Box2d.b2FinishTaskCallbackFcn;
import com.badlogic.gdx.box2d.Box2d_Internal.b2FinishTaskCallbackFcn_Internal;
import com.badlogic.gdx.box2d.structs.b2Capacity;

/**
 * World definition used to create a simulation world. Must be initialized using
 * b2DefaultWorldDef().
 * @ingroup world
 */
public final class b2WorldDef extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(98).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2WorldDef(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2WorldDef(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2WorldDef() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2WorldDef.b2WorldDefPointer asPointer() {
        return new b2WorldDef.b2WorldDefPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2WorldDef.b2WorldDefPointer ptr) {
        ptr.setPointer(this);
    }

    /**
     * Gravity vector. Box2D has no up-vector defined.
     */
    public b2Vec2 gravity() {
        return new b2Vec2(getPointer(), false);
    }

    /**
     * Gravity vector. Box2D has no up-vector defined.
     */
    public void gravity(b2Vec2 toSetPtr) {
        toSetPtr.setPointer(getPointer(), 8, this);
    }

    /**
     * Gravity vector. Box2D has no up-vector defined.
     */
    public b2Vec2 getGravity() {
        return new b2Vec2(getBufPtr().duplicate(0, 8), true);
    }

    /**
     * Gravity vector. Box2D has no up-vector defined.
     */
    public void getGravity(b2Vec2 toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 0, 8);
    }

    /**
     * Gravity vector. Box2D has no up-vector defined.
     */
    public void setGravity(b2Vec2 toCopyFrom) {
        getBufPtr().copyFrom(0, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     *  Restitution speed threshold, usually in m/s. Collisions above this speed have restitution
     * 	 applied (will bounce).
     */
    public float restitutionThreshold() {
        return getBufPtr().getFloat(8);
    }

    /**
     *  Restitution speed threshold, usually in m/s. Collisions above this speed have restitution
     * 	 applied (will bounce).
     */
    public void restitutionThreshold(float restitutionThreshold) {
        getBufPtr().setFloat(8, restitutionThreshold);
    }

    /**
     *  Number of iterations of the restitution solver. More iterations can lead to less box
     * 	 spinning.
     * 	 @see B2_MAX_RESTITUTION_ITERATIONS
     */
    public int restitutionIterations() {
        return getBufPtr().getInt(12);
    }

    /**
     *  Number of iterations of the restitution solver. More iterations can lead to less box
     * 	 spinning.
     * 	 @see B2_MAX_RESTITUTION_ITERATIONS
     */
    public void restitutionIterations(int restitutionIterations) {
        getBufPtr().setInt(12, restitutionIterations);
    }

    /**
     * Enable full contact propagation in the restitution solver. Expensive. (Experimental)
     */
    public boolean enableRestitutionPropagation() {
        return getBufPtr().getBoolean(16);
    }

    /**
     * Enable full contact propagation in the restitution solver. Expensive. (Experimental)
     */
    public void enableRestitutionPropagation(boolean enableRestitutionPropagation) {
        getBufPtr().setBoolean(16, enableRestitutionPropagation);
    }

    /**
     * Threshold speed for hit events. Usually meters per second.
     */
    public float hitEventThreshold() {
        return getBufPtr().getFloat(20);
    }

    /**
     * Threshold speed for hit events. Usually meters per second.
     */
    public void hitEventThreshold(float hitEventThreshold) {
        getBufPtr().setFloat(20, hitEventThreshold);
    }

    /**
     *  Contact stiffness. Cycles per second. Increasing this increases the speed of overlap
     * 	 recovery, but can introduce jitter.
     */
    public float contactHertz() {
        return getBufPtr().getFloat(24);
    }

    /**
     *  Contact stiffness. Cycles per second. Increasing this increases the speed of overlap
     * 	 recovery, but can introduce jitter.
     */
    public void contactHertz(float contactHertz) {
        getBufPtr().setFloat(24, contactHertz);
    }

    /**
     *  Contact bounciness. Non-dimensional. You can speed up overlap recovery by decreasing this
     * 	 with the trade-off that overlap resolution becomes more energetic.
     */
    public float contactDampingRatio() {
        return getBufPtr().getFloat(28);
    }

    /**
     *  Contact bounciness. Non-dimensional. You can speed up overlap recovery by decreasing this
     * 	 with the trade-off that overlap resolution becomes more energetic.
     */
    public void contactDampingRatio(float contactDampingRatio) {
        getBufPtr().setFloat(28, contactDampingRatio);
    }

    /**
     *  This parameter controls how fast overlap is resolved and usually has units of meters per
     * 	 second. This only puts a cap on the resolution speed. The resolution speed is increased by
     * 	 increasing the hertz and/or decreasing the damping ratio.
     */
    public float contactSpeed() {
        return getBufPtr().getFloat(32);
    }

    /**
     *  This parameter controls how fast overlap is resolved and usually has units of meters per
     * 	 second. This only puts a cap on the resolution speed. The resolution speed is increased by
     * 	 increasing the hertz and/or decreasing the damping ratio.
     */
    public void contactSpeed(float contactSpeed) {
        getBufPtr().setFloat(32, contactSpeed);
    }

    /**
     * Maximum linear speed. Usually meters per second.
     */
    public float maximumLinearSpeed() {
        return getBufPtr().getFloat(36);
    }

    /**
     * Maximum linear speed. Usually meters per second.
     */
    public void maximumLinearSpeed(float maximumLinearSpeed) {
        getBufPtr().setFloat(36, maximumLinearSpeed);
    }

    /**
     * Optional mixing callback for friction. The default uses sqrt(frictionA * frictionB).
     */
    public ClosureObject<b2FrictionCallbackFcn> frictionCallback() {
        return CHandler.getClosureObject(getBufPtr().getNativePointer(40), b2FrictionCallbackFcn_Internal::b2FrictionCallbackFcn_downcall);
    }

    /**
     * Optional mixing callback for friction. The default uses sqrt(frictionA * frictionB).
     */
    public void frictionCallback(ClosureObject<b2FrictionCallbackFcn> frictionCallback) {
        getBufPtr().setNativePointer(40, frictionCallback.getPointer());
    }

    /**
     * Optional mixing callback for restitution. The default uses max(restitutionA, restitutionB).
     */
    public ClosureObject<b2RestitutionCallbackFcn> restitutionCallback() {
        return CHandler.getClosureObject(getBufPtr().getNativePointer(CHandler.IS_64_BIT ? 48 : 44), b2RestitutionCallbackFcn_Internal::b2RestitutionCallbackFcn_downcall);
    }

    /**
     * Optional mixing callback for restitution. The default uses max(restitutionA, restitutionB).
     */
    public void restitutionCallback(ClosureObject<b2RestitutionCallbackFcn> restitutionCallback) {
        getBufPtr().setNativePointer(CHandler.IS_64_BIT ? 48 : 44, restitutionCallback.getPointer());
    }

    /**
     * Can bodies go to sleep to improve performance
     */
    public boolean enableSleep() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 56 : 48);
    }

    /**
     * Can bodies go to sleep to improve performance
     */
    public void enableSleep(boolean enableSleep) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 56 : 48, enableSleep);
    }

    /**
     * Enable continuous collision
     */
    public boolean enableContinuous() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 57 : 49);
    }

    /**
     * Enable continuous collision
     */
    public void enableContinuous(boolean enableContinuous) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 57 : 49, enableContinuous);
    }

    /**
     *  Number of workers for multithreading. Box2D performs best when using performance cores and
     * 	 accessing a single L3 cache (uniform memory). Efficiency cores and SMT provide little
     * 	 benefit and may even harm performance. This is clamped to the range [1, B2_MAX_WORKERS]. If
     * 	 task callbacks are provided then Box2D will use the user provided task system. If no task
     * 	 callbacks are installed then Box2D will run single-threaded with a worker count of 1, or use
     * 	 the internal scheduler with a worker count greater than 1.
     */
    public int workerCount() {
        return getBufPtr().getInt(CHandler.IS_64_BIT ? 60 : 52);
    }

    /**
     *  Number of workers for multithreading. Box2D performs best when using performance cores and
     * 	 accessing a single L3 cache (uniform memory). Efficiency cores and SMT provide little
     * 	 benefit and may even harm performance. This is clamped to the range [1, B2_MAX_WORKERS]. If
     * 	 task callbacks are provided then Box2D will use the user provided task system. If no task
     * 	 callbacks are installed then Box2D will run single-threaded with a worker count of 1, or use
     * 	 the internal scheduler with a worker count greater than 1.
     */
    public void workerCount(int workerCount) {
        getBufPtr().setInt(CHandler.IS_64_BIT ? 60 : 52, workerCount);
    }

    /**
     * Function to spawn tasks
     */
    public ClosureObject<b2EnqueueTaskCallbackFcn> enqueueTask() {
        return CHandler.getClosureObject(getBufPtr().getNativePointer(CHandler.IS_64_BIT ? 64 : 56), b2EnqueueTaskCallbackFcn_Internal::b2EnqueueTaskCallbackFcn_downcall);
    }

    /**
     * Function to spawn tasks
     */
    public void enqueueTask(ClosureObject<b2EnqueueTaskCallbackFcn> enqueueTask) {
        getBufPtr().setNativePointer(CHandler.IS_64_BIT ? 64 : 56, enqueueTask.getPointer());
    }

    /**
     * Function to finish a task
     */
    public ClosureObject<b2FinishTaskCallbackFcn> finishTask() {
        return CHandler.getClosureObject(getBufPtr().getNativePointer(CHandler.IS_64_BIT ? 72 : 60), b2FinishTaskCallbackFcn_Internal::b2FinishTaskCallbackFcn_downcall);
    }

    /**
     * Function to finish a task
     */
    public void finishTask(ClosureObject<b2FinishTaskCallbackFcn> finishTask) {
        getBufPtr().setNativePointer(CHandler.IS_64_BIT ? 72 : 60, finishTask.getPointer());
    }

    /**
     * User context that is provided to enqueueTask and finishTask
     */
    public VoidPointer userTaskContext() {
        return new VoidPointer(getBufPtr().getNativePointer(CHandler.IS_64_BIT ? 80 : 64), false);
    }

    /**
     * User context that is provided to enqueueTask and finishTask
     */
    public void userTaskContext(VoidPointer userTaskContext) {
        getBufPtr().setNativePointer(CHandler.IS_64_BIT ? 80 : 64, userTaskContext.getPointer());
    }

    /**
     * User data
     */
    public VoidPointer userData() {
        return new VoidPointer(getBufPtr().getNativePointer(CHandler.IS_64_BIT ? 88 : 68), false);
    }

    /**
     * User data
     */
    public void userData(VoidPointer userData) {
        getBufPtr().setNativePointer(CHandler.IS_64_BIT ? 88 : 68, userData.getPointer());
    }

    /**
     * Optional initial capacities
     */
    public b2Capacity capacity() {
        return new b2Capacity(getPointer() + (CHandler.IS_64_BIT ? 96 : 72), false);
    }

    /**
     * Optional initial capacities
     */
    public void capacity(b2Capacity toSetPtr) {
        toSetPtr.setPointer(getPointer() + (CHandler.IS_64_BIT ? 96 : 72), 24, this);
    }

    /**
     * Optional initial capacities
     */
    public b2Capacity copyCapacity() {
        return new b2Capacity(getBufPtr().duplicate(CHandler.IS_64_BIT ? 96 : 72, 24), true);
    }

    /**
     * Optional initial capacities
     */
    public void getCapacity(b2Capacity toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), CHandler.IS_64_BIT ? 96 : 72, 24);
    }

    /**
     * Optional initial capacities
     */
    public void setCapacity(b2Capacity toCopyFrom) {
        getBufPtr().copyFrom(CHandler.IS_64_BIT ? 96 : 72, toCopyFrom.getBufPtr(), 0, 24);
    }

    /**
     * Used internally to detect a valid definition. DO NOT SET.
     */
    public int internalValue() {
        return getBufPtr().getInt(CHandler.IS_64_BIT ? 120 : 96);
    }

    /**
     * Used internally to detect a valid definition. DO NOT SET.
     */
    public void internalValue(int internalValue) {
        getBufPtr().setInt(CHandler.IS_64_BIT ? 120 : 96, internalValue);
    }

    public static final class b2WorldDefPointer extends StackElementPointer<b2WorldDef> {

        public b2WorldDefPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2WorldDefPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2WorldDefPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2WorldDefPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2WorldDefPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2WorldDefPointer() {
            this(1, true);
        }

        public b2WorldDefPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2WorldDef createStackElement(long ptr, boolean freeOnGC) {
            return new b2WorldDef(ptr, freeOnGC);
        }
    }
}
