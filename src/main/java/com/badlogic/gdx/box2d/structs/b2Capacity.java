// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;

/**
 * Optional world capacities that can be used to avoid run-time allocations.
 * @see b2World_GetMaxCapacity
 * @ingroup world
 */
public final class b2Capacity extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(20).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2Capacity(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2Capacity(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2Capacity() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2Capacity.b2CapacityPointer asPointer() {
        return new b2Capacity.b2CapacityPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2Capacity.b2CapacityPointer ptr) {
        ptr.setPointer(this);
    }

    /**
     * Number of expected static shapes.
     */
    public int staticShapeCount() {
        return getBufPtr().getInt(0);
    }

    /**
     * Number of expected static shapes.
     */
    public void staticShapeCount(int staticShapeCount) {
        getBufPtr().setInt(0, staticShapeCount);
    }

    /**
     * Number of expected dynamic and kinematic shapes.
     */
    public int dynamicShapeCount() {
        return getBufPtr().getInt(4);
    }

    /**
     * Number of expected dynamic and kinematic shapes.
     */
    public void dynamicShapeCount(int dynamicShapeCount) {
        getBufPtr().setInt(4, dynamicShapeCount);
    }

    /**
     * Number of expected static bodies.
     */
    public int staticBodyCount() {
        return getBufPtr().getInt(8);
    }

    /**
     * Number of expected static bodies.
     */
    public void staticBodyCount(int staticBodyCount) {
        getBufPtr().setInt(8, staticBodyCount);
    }

    /**
     * Number of expected dynamic and kinematic bodies.
     */
    public int dynamicBodyCount() {
        return getBufPtr().getInt(12);
    }

    /**
     * Number of expected dynamic and kinematic bodies.
     */
    public void dynamicBodyCount(int dynamicBodyCount) {
        getBufPtr().setInt(12, dynamicBodyCount);
    }

    /**
     * Number of expected contacts.
     */
    public int contactCount() {
        return getBufPtr().getInt(16);
    }

    /**
     * Number of expected contacts.
     */
    public void contactCount(int contactCount) {
        getBufPtr().setInt(16, contactCount);
    }

    /**
     * Reserve arena allocator space, used for temporary allocations.
     */
    public int arenaByteCount() {
        return getBufPtr().getInt(20);
    }

    /**
     * Reserve arena allocator space, used for temporary allocations.
     */
    public void arenaByteCount(int arenaByteCount) {
        getBufPtr().setInt(20, arenaByteCount);
    }

    public static final class b2CapacityPointer extends StackElementPointer<b2Capacity> {

        public b2CapacityPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2CapacityPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2CapacityPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2CapacityPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2CapacityPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2CapacityPointer() {
            this(1, true);
        }

        public b2CapacityPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2Capacity createStackElement(long ptr, boolean freeOnGC) {
            return new b2Capacity(ptr, freeOnGC);
        }
    }
}
