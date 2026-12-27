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
 * Wheel joint definition Body B is a wheel that may rotate freely and slide along the local x-axis
 * in frame A. The joint translation is zero when the local frame origins coincide in world space.
 * @ingroup wheel_joint
 */
public final class b2WheelJointDef extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(97).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2WheelJointDef(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2WheelJointDef(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2WheelJointDef() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2WheelJointDef.b2WheelJointDefPointer asPointer() {
        return new b2WheelJointDef.b2WheelJointDefPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2WheelJointDef.b2WheelJointDefPointer ptr) {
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
     * Enable a linear spring along the local axis
     */
    public boolean enableSpring() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 80 : 76);
    }

    /**
     * Enable a linear spring along the local axis
     */
    public void enableSpring(boolean enableSpring) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 80 : 76, enableSpring);
    }

    /**
     * Spring stiffness in Hertz
     */
    public float hertz() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 84 : 80);
    }

    /**
     * Spring stiffness in Hertz
     */
    public void hertz(float hertz) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 84 : 80, hertz);
    }

    /**
     * Spring damping ratio, non-dimensional
     */
    public float dampingRatio() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 88 : 84);
    }

    /**
     * Spring damping ratio, non-dimensional
     */
    public void dampingRatio(float dampingRatio) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 88 : 84, dampingRatio);
    }

    /**
     * Enable/disable the joint linear limit
     */
    public boolean enableLimit() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 92 : 88);
    }

    /**
     * Enable/disable the joint linear limit
     */
    public void enableLimit(boolean enableLimit) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 92 : 88, enableLimit);
    }

    /**
     * The lower translation limit
     */
    public float lowerTranslation() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 96 : 92);
    }

    /**
     * The lower translation limit
     */
    public void lowerTranslation(float lowerTranslation) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 96 : 92, lowerTranslation);
    }

    /**
     * The upper translation limit
     */
    public float upperTranslation() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 100 : 96);
    }

    /**
     * The upper translation limit
     */
    public void upperTranslation(float upperTranslation) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 100 : 96, upperTranslation);
    }

    /**
     * Enable/disable the joint rotational motor
     */
    public boolean enableMotor() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 104 : 100);
    }

    /**
     * Enable/disable the joint rotational motor
     */
    public void enableMotor(boolean enableMotor) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 104 : 100, enableMotor);
    }

    /**
     * The maximum motor torque, typically in newton-meters
     */
    public float maxMotorTorque() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 108 : 104);
    }

    /**
     * The maximum motor torque, typically in newton-meters
     */
    public void maxMotorTorque(float maxMotorTorque) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 108 : 104, maxMotorTorque);
    }

    /**
     * The desired motor speed in radians per second
     */
    public float motorSpeed() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 112 : 108);
    }

    /**
     * The desired motor speed in radians per second
     */
    public void motorSpeed(float motorSpeed) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 112 : 108, motorSpeed);
    }

    /**
     * Used internally to detect a valid definition. DO NOT SET.
     */
    public int internalValue() {
        return getBufPtr().getInt(CHandler.IS_64_BIT ? 116 : 112);
    }

    /**
     * Used internally to detect a valid definition. DO NOT SET.
     */
    public void internalValue(int internalValue) {
        getBufPtr().setInt(CHandler.IS_64_BIT ? 116 : 112, internalValue);
    }

    public static final class b2WheelJointDefPointer extends StackElementPointer<b2WheelJointDef> {

        public b2WheelJointDefPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2WheelJointDefPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2WheelJointDefPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2WheelJointDefPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2WheelJointDefPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2WheelJointDefPointer() {
            this(1, true);
        }

        public b2WheelJointDefPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2WheelJointDef createStackElement(long ptr, boolean freeOnGC) {
            return new b2WheelJointDef(ptr, freeOnGC);
        }
    }
}
