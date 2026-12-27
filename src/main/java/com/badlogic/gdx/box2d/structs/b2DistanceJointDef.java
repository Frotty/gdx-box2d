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
 * Distance joint definition Connects a point on body A with a point on body B by a segment. Useful
 * for ropes and springs.
 * @ingroup distance_joint
 */
public final class b2DistanceJointDef extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(38).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2DistanceJointDef(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2DistanceJointDef(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2DistanceJointDef() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2DistanceJointDef.b2DistanceJointDefPointer asPointer() {
        return new b2DistanceJointDef.b2DistanceJointDefPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2DistanceJointDef.b2DistanceJointDefPointer ptr) {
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
     * The rest length of this joint. Clamped to a stable minimum value.
     */
    public float length() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 80 : 76);
    }

    /**
     * The rest length of this joint. Clamped to a stable minimum value.
     */
    public void length(float length) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 80 : 76, length);
    }

    /**
     *  Enable the distance constraint to behave like a spring. If false then the distance joint
     * 	 will be rigid, overriding the limit and motor.
     */
    public boolean enableSpring() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 84 : 80);
    }

    /**
     *  Enable the distance constraint to behave like a spring. If false then the distance joint
     * 	 will be rigid, overriding the limit and motor.
     */
    public void enableSpring(boolean enableSpring) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 84 : 80, enableSpring);
    }

    /**
     * The lower spring force controls how much tension it can sustain.
     */
    public float lowerSpringForce() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 88 : 84);
    }

    /**
     * The lower spring force controls how much tension it can sustain.
     */
    public void lowerSpringForce(float lowerSpringForce) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 88 : 84, lowerSpringForce);
    }

    /**
     * The upper spring force controls how much compression it can sustain.
     */
    public float upperSpringForce() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 92 : 88);
    }

    /**
     * The upper spring force controls how much compression it can sustain.
     */
    public void upperSpringForce(float upperSpringForce) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 92 : 88, upperSpringForce);
    }

    /**
     * The spring linear stiffness Hertz, cycles per second.
     */
    public float hertz() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 96 : 92);
    }

    /**
     * The spring linear stiffness Hertz, cycles per second.
     */
    public void hertz(float hertz) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 96 : 92, hertz);
    }

    /**
     * The spring linear damping ratio, non-dimensional
     */
    public float dampingRatio() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 100 : 96);
    }

    /**
     * The spring linear damping ratio, non-dimensional
     */
    public void dampingRatio(float dampingRatio) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 100 : 96, dampingRatio);
    }

    /**
     * Enable/disable the joint limit
     */
    public boolean enableLimit() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 104 : 100);
    }

    /**
     * Enable/disable the joint limit
     */
    public void enableLimit(boolean enableLimit) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 104 : 100, enableLimit);
    }

    /**
     * Minimum length for limit. Clamped to a stable minimum value.
     */
    public float minLength() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 108 : 104);
    }

    /**
     * Minimum length for limit. Clamped to a stable minimum value.
     */
    public void minLength(float minLength) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 108 : 104, minLength);
    }

    /**
     * Maximum length for limit. Must be greater than or equal to the minimum length.
     */
    public float maxLength() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 112 : 108);
    }

    /**
     * Maximum length for limit. Must be greater than or equal to the minimum length.
     */
    public void maxLength(float maxLength) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 112 : 108, maxLength);
    }

    /**
     * Enable/disable the joint motor
     */
    public boolean enableMotor() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 116 : 112);
    }

    /**
     * Enable/disable the joint motor
     */
    public void enableMotor(boolean enableMotor) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 116 : 112, enableMotor);
    }

    /**
     * The maximum motor force, usually in newtons
     */
    public float maxMotorForce() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 120 : 116);
    }

    /**
     * The maximum motor force, usually in newtons
     */
    public void maxMotorForce(float maxMotorForce) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 120 : 116, maxMotorForce);
    }

    /**
     * The desired motor speed, usually in meters per second
     */
    public float motorSpeed() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 124 : 120);
    }

    /**
     * The desired motor speed, usually in meters per second
     */
    public void motorSpeed(float motorSpeed) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 124 : 120, motorSpeed);
    }

    /**
     * Used internally to detect a valid definition. DO NOT SET.
     */
    public int internalValue() {
        return getBufPtr().getInt(CHandler.IS_64_BIT ? 128 : 124);
    }

    /**
     * Used internally to detect a valid definition. DO NOT SET.
     */
    public void internalValue(int internalValue) {
        getBufPtr().setInt(CHandler.IS_64_BIT ? 128 : 124, internalValue);
    }

    public static final class b2DistanceJointDefPointer extends StackElementPointer<b2DistanceJointDef> {

        public b2DistanceJointDefPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2DistanceJointDefPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2DistanceJointDefPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2DistanceJointDefPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2DistanceJointDefPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2DistanceJointDefPointer() {
            this(1, true);
        }

        public b2DistanceJointDefPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2DistanceJointDef createStackElement(long ptr, boolean freeOnGC) {
            return new b2DistanceJointDef(ptr, freeOnGC);
        }
    }
}
