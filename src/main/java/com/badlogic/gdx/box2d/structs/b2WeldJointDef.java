// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;
import com.badlogic.gdx.box2d.structs.b2JointDef;

/**
 * Weld joint definition Connects two bodies together rigidly. This constraint provides springs to
 * mimic soft-body simulation.
 * @note The approximate solver in Box2D cannot hold many bodies together rigidly
 * @ingroup weld_joint
 */
public final class b2WeldJointDef extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(96).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2WeldJointDef(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2WeldJointDef(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2WeldJointDef() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2WeldJointDef.b2WeldJointDefPointer asPointer() {
        return new b2WeldJointDef.b2WeldJointDefPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2WeldJointDef.b2WeldJointDefPointer ptr) {
        ptr.setPointer(this);
    }

    /**
     * Base joint definition
     */
    public b2JointDef base() {
        return new b2JointDef(getPointer(), false);
    }

    /**
     * Base joint definition
     */
    public void base(b2JointDef toSetPtr) {
        toSetPtr.setPointer(getPointer(), CHandler.IS_64_BIT ? 80 : 76, this);
    }

    /**
     * Base joint definition
     */
    public b2JointDef getBase() {
        return new b2JointDef(getBufPtr().duplicate(0, CHandler.IS_64_BIT ? 80 : 76), true);
    }

    /**
     * Base joint definition
     */
    public void getBase(b2JointDef toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 0, CHandler.IS_64_BIT ? 80 : 76);
    }

    /**
     * Base joint definition
     */
    public void setBase(b2JointDef toCopyFrom) {
        getBufPtr().copyFrom(0, toCopyFrom.getBufPtr(), 0, CHandler.IS_64_BIT ? 80 : 76);
    }

    /**
     * Linear stiffness expressed as Hertz (cycles per second). Use zero for maximum stiffness.
     */
    public float linearHertz() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 80 : 76);
    }

    /**
     * Linear stiffness expressed as Hertz (cycles per second). Use zero for maximum stiffness.
     */
    public void linearHertz(float linearHertz) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 80 : 76, linearHertz);
    }

    /**
     * Angular stiffness as Hertz (cycles per second). Use zero for maximum stiffness.
     */
    public float angularHertz() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 84 : 80);
    }

    /**
     * Angular stiffness as Hertz (cycles per second). Use zero for maximum stiffness.
     */
    public void angularHertz(float angularHertz) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 84 : 80, angularHertz);
    }

    /**
     * Linear damping ratio, non-dimensional. Use 1 for critical damping.
     */
    public float linearDampingRatio() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 88 : 84);
    }

    /**
     * Linear damping ratio, non-dimensional. Use 1 for critical damping.
     */
    public void linearDampingRatio(float linearDampingRatio) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 88 : 84, linearDampingRatio);
    }

    /**
     * Angular damping ratio, non-dimensional. Use 1 for critical damping.
     */
    public float angularDampingRatio() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 92 : 88);
    }

    /**
     * Angular damping ratio, non-dimensional. Use 1 for critical damping.
     */
    public void angularDampingRatio(float angularDampingRatio) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 92 : 88, angularDampingRatio);
    }

    /**
     * Used internally to detect a valid definition. DO NOT SET.
     */
    public int internalValue() {
        return getBufPtr().getInt(CHandler.IS_64_BIT ? 96 : 92);
    }

    /**
     * Used internally to detect a valid definition. DO NOT SET.
     */
    public void internalValue(int internalValue) {
        getBufPtr().setInt(CHandler.IS_64_BIT ? 96 : 92, internalValue);
    }

    public static final class b2WeldJointDefPointer extends StackElementPointer<b2WeldJointDef> {

        public b2WeldJointDefPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2WeldJointDefPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2WeldJointDefPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2WeldJointDefPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2WeldJointDefPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2WeldJointDefPointer() {
            this(1, true);
        }

        public b2WeldJointDefPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2WeldJointDef createStackElement(long ptr, boolean freeOnGC) {
            return new b2WeldJointDef(ptr, freeOnGC);
        }
    }
}
