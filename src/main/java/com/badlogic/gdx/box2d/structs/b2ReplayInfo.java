// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;
import com.badlogic.gdx.box2d.structs.b2AABB;

/**
 * Static metadata describing a recording, resolved once when the player opens the file.
 * @ingroup replay
 */
public final class b2ReplayInfo extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(70).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2ReplayInfo(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2ReplayInfo(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2ReplayInfo() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2ReplayInfo.b2ReplayInfoPointer asPointer() {
        return new b2ReplayInfo.b2ReplayInfoPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2ReplayInfo.b2ReplayInfoPointer ptr) {
        ptr.setPointer(this);
    }

    /**
     * total recorded steps
     */
    public int frameCount() {
        return getBufPtr().getInt(0);
    }

    /**
     * total recorded steps
     */
    public void frameCount(int frameCount) {
        getBufPtr().setInt(0, frameCount);
    }

    /**
     * worker count used for the replay world
     */
    public int workerCount() {
        return getBufPtr().getInt(4);
    }

    /**
     * worker count used for the replay world
     */
    public void workerCount(int workerCount) {
        getBufPtr().setInt(4, workerCount);
    }

    /**
     * dt of the recorded steps
     */
    public float timeStep() {
        return getBufPtr().getFloat(8);
    }

    /**
     * dt of the recorded steps
     */
    public void timeStep(float timeStep) {
        getBufPtr().setFloat(8, timeStep);
    }

    /**
     * recorded sub-steps
     */
    public int subStepCount() {
        return getBufPtr().getInt(12);
    }

    /**
     * recorded sub-steps
     */
    public void subStepCount(int subStepCount) {
        getBufPtr().setInt(12, subStepCount);
    }

    /**
     * length units per meter in effect when recorded
     */
    public float lengthScale() {
        return getBufPtr().getFloat(16);
    }

    /**
     * length units per meter in effect when recorded
     */
    public void lengthScale(float lengthScale) {
        getBufPtr().setFloat(16, lengthScale);
    }

    /**
     * accumulated world bounds over the recording, zero-extent if unavailable
     */
    public b2AABB bounds() {
        return new b2AABB(getPointer() + (20), false);
    }

    /**
     * accumulated world bounds over the recording, zero-extent if unavailable
     */
    public void bounds(b2AABB toSetPtr) {
        toSetPtr.setPointer(getPointer() + (20), 16, this);
    }

    /**
     * accumulated world bounds over the recording, zero-extent if unavailable
     */
    public b2AABB getBounds() {
        return new b2AABB(getBufPtr().duplicate(20, 16), true);
    }

    /**
     * accumulated world bounds over the recording, zero-extent if unavailable
     */
    public void getBounds(b2AABB toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 20, 16);
    }

    /**
     * accumulated world bounds over the recording, zero-extent if unavailable
     */
    public void setBounds(b2AABB toCopyFrom) {
        getBufPtr().copyFrom(20, toCopyFrom.getBufPtr(), 0, 16);
    }

    public static final class b2ReplayInfoPointer extends StackElementPointer<b2ReplayInfo> {

        public b2ReplayInfoPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2ReplayInfoPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2ReplayInfoPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2ReplayInfoPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2ReplayInfoPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2ReplayInfoPointer() {
            this(1, true);
        }

        public b2ReplayInfoPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2ReplayInfo createStackElement(long ptr, boolean freeOnGC) {
            return new b2ReplayInfo(ptr, freeOnGC);
        }
    }
}
