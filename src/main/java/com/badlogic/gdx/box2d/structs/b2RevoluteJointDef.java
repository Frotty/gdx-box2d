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
 * Revolute joint definition A point on body B is fixed to a point on body A. Allows relative
 * rotation.
 * @ingroup revolute_joint
 */
public final class b2RevoluteJointDef extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(73).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2RevoluteJointDef(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2RevoluteJointDef(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2RevoluteJointDef() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2RevoluteJointDef.b2RevoluteJointDefPointer asPointer() {
        return new b2RevoluteJointDef.b2RevoluteJointDefPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2RevoluteJointDef.b2RevoluteJointDefPointer ptr) {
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
     * The target angle for the joint in radians. The spring-damper will drive to this angle.
     */
    public float targetAngle() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 80 : 76);
    }

    /**
     * The target angle for the joint in radians. The spring-damper will drive to this angle.
     */
    public void targetAngle(float targetAngle) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 80 : 76, targetAngle);
    }

    /**
     * Enable a rotational spring on the revolute hinge axis
     */
    public boolean enableSpring() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 84 : 80);
    }

    /**
     * Enable a rotational spring on the revolute hinge axis
     */
    public void enableSpring(boolean enableSpring) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 84 : 80, enableSpring);
    }

    /**
     * The spring stiffness Hertz, cycles per second
     */
    public float hertz() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 88 : 84);
    }

    /**
     * The spring stiffness Hertz, cycles per second
     */
    public void hertz(float hertz) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 88 : 84, hertz);
    }

    /**
     * The spring damping ratio, non-dimensional
     */
    public float dampingRatio() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 92 : 88);
    }

    /**
     * The spring damping ratio, non-dimensional
     */
    public void dampingRatio(float dampingRatio) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 92 : 88, dampingRatio);
    }

    /**
     * A flag to enable joint limits
     */
    public boolean enableLimit() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 96 : 92);
    }

    /**
     * A flag to enable joint limits
     */
    public void enableLimit(boolean enableLimit) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 96 : 92, enableLimit);
    }

    /**
     * The lower angle for the joint limit in radians. Minimum of -0.99*pi radians.
     */
    public float lowerAngle() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 100 : 96);
    }

    /**
     * The lower angle for the joint limit in radians. Minimum of -0.99*pi radians.
     */
    public void lowerAngle(float lowerAngle) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 100 : 96, lowerAngle);
    }

    /**
     * The upper angle for the joint limit in radians. Maximum of 0.99*pi radians.
     */
    public float upperAngle() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 104 : 100);
    }

    /**
     * The upper angle for the joint limit in radians. Maximum of 0.99*pi radians.
     */
    public void upperAngle(float upperAngle) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 104 : 100, upperAngle);
    }

    /**
     * A flag to enable the joint motor
     */
    public boolean enableMotor() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 108 : 104);
    }

    /**
     * A flag to enable the joint motor
     */
    public void enableMotor(boolean enableMotor) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 108 : 104, enableMotor);
    }

    /**
     * The maximum motor torque, typically in newton-meters
     */
    public float maxMotorTorque() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 112 : 108);
    }

    /**
     * The maximum motor torque, typically in newton-meters
     */
    public void maxMotorTorque(float maxMotorTorque) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 112 : 108, maxMotorTorque);
    }

    /**
     * The desired motor speed in radians per second
     */
    public float motorSpeed() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 116 : 112);
    }

    /**
     * The desired motor speed in radians per second
     */
    public void motorSpeed(float motorSpeed) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 116 : 112, motorSpeed);
    }

    /**
     * Used internally to detect a valid definition. DO NOT SET.
     */
    public int internalValue() {
        return getBufPtr().getInt(CHandler.IS_64_BIT ? 120 : 116);
    }

    /**
     * Used internally to detect a valid definition. DO NOT SET.
     */
    public void internalValue(int internalValue) {
        getBufPtr().setInt(CHandler.IS_64_BIT ? 120 : 116, internalValue);
    }

    public static final class b2RevoluteJointDefPointer extends StackElementPointer<b2RevoluteJointDef> {

        public b2RevoluteJointDefPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2RevoluteJointDefPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2RevoluteJointDefPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2RevoluteJointDefPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2RevoluteJointDefPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2RevoluteJointDefPointer() {
            this(1, true);
        }

        public b2RevoluteJointDefPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2RevoluteJointDef createStackElement(long ptr, boolean freeOnGC) {
            return new b2RevoluteJointDef(ptr, freeOnGC);
        }
    }
}
