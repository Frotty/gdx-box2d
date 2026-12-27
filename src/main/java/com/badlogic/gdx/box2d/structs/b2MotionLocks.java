// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;

/**
 * Motion locks to restrict the body movement
 * @ingroup body
 */
public final class b2MotionLocks extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(55).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2MotionLocks(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2MotionLocks(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2MotionLocks() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2MotionLocks.b2MotionLocksPointer asPointer() {
        return new b2MotionLocks.b2MotionLocksPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2MotionLocks.b2MotionLocksPointer ptr) {
        ptr.setPointer(this);
    }

    /**
     * Prevent translation along the x-axis
     */
    public boolean linearX() {
        return getBufPtr().getBoolean(0);
    }

    /**
     * Prevent translation along the x-axis
     */
    public void linearX(boolean linearX) {
        getBufPtr().setBoolean(0, linearX);
    }

    /**
     * Prevent translation along the y-axis
     */
    public boolean linearY() {
        return getBufPtr().getBoolean(1);
    }

    /**
     * Prevent translation along the y-axis
     */
    public void linearY(boolean linearY) {
        getBufPtr().setBoolean(1, linearY);
    }

    /**
     * Prevent rotation around the z-axis
     */
    public boolean angularZ() {
        return getBufPtr().getBoolean(2);
    }

    /**
     * Prevent rotation around the z-axis
     */
    public void angularZ(boolean angularZ) {
        getBufPtr().setBoolean(2, angularZ);
    }

    public static final class b2MotionLocksPointer extends StackElementPointer<b2MotionLocks> {

        public b2MotionLocksPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2MotionLocksPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2MotionLocksPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2MotionLocksPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2MotionLocksPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2MotionLocksPointer() {
            this(1, true);
        }

        public b2MotionLocksPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2MotionLocks createStackElement(long ptr, boolean freeOnGC) {
            return new b2MotionLocks(ptr, freeOnGC);
        }
    }
}
