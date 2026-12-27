// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;
import com.badlogic.gdx.box2d.structs.b2JointId;

/**
 * Joint events report joints that are awake and have a force and/or torque exceeding the
 * threshold. The observed forces and torques are not returned for efficiency reasons.
 */
public final class b2JointEvent extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(46).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2JointEvent(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2JointEvent(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2JointEvent() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2JointEvent.b2JointEventPointer asPointer() {
        return new b2JointEvent.b2JointEventPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2JointEvent.b2JointEventPointer ptr) {
        ptr.setPointer(this);
    }

    /**
     * The joint id
     */
    public b2JointId jointId() {
        return new b2JointId(getPointer(), false);
    }

    /**
     * The joint id
     */
    public void jointId(b2JointId toSetPtr) {
        toSetPtr.setPointer(getPointer(), 8, this);
    }

    /**
     * The joint id
     */
    public b2JointId getJointId() {
        return new b2JointId(getBufPtr().duplicate(0, 8), true);
    }

    /**
     * The joint id
     */
    public void getJointId(b2JointId toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 0, 8);
    }

    /**
     * The joint id
     */
    public void setJointId(b2JointId toCopyFrom) {
        getBufPtr().copyFrom(0, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * The user data from the joint for convenience
     */
    public VoidPointer userData() {
        return new VoidPointer(getBufPtr().getNativePointer(8), false);
    }

    /**
     * The user data from the joint for convenience
     */
    public void userData(VoidPointer userData) {
        getBufPtr().setNativePointer(8, userData.getPointer());
    }

    public static final class b2JointEventPointer extends StackElementPointer<b2JointEvent> {

        public b2JointEventPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2JointEventPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2JointEventPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2JointEventPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2JointEventPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2JointEventPointer() {
            this(1, true);
        }

        public b2JointEventPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2JointEvent createStackElement(long ptr, boolean freeOnGC) {
            return new b2JointEvent(ptr, freeOnGC);
        }
    }
}
