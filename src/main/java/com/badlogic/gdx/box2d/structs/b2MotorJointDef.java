// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;
import com.badlogic.gdx.box2d.structs.b2JointDef;
import com.badlogic.gdx.box2d.structs.b2Vec2;

/**
 * A motor joint is used to control the relative velocity and/or transform between two bodies. With
 * a velocity of zero this acts like top-down friction.
 * @ingroup motor_joint
 */
public final class b2MotorJointDef extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(56).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2MotorJointDef(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2MotorJointDef(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2MotorJointDef() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2MotorJointDef.b2MotorJointDefPointer asPointer() {
        return new b2MotorJointDef.b2MotorJointDefPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2MotorJointDef.b2MotorJointDefPointer ptr) {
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
     * The desired linear velocity
     */
    public b2Vec2 linearVelocity() {
        return new b2Vec2(getPointer() + (CHandler.IS_64_BIT ? 80 : 76), false);
    }

    /**
     * The desired linear velocity
     */
    public void linearVelocity(b2Vec2 toSetPtr) {
        toSetPtr.setPointer(getPointer() + (CHandler.IS_64_BIT ? 80 : 76), 8, this);
    }

    /**
     * The desired linear velocity
     */
    public b2Vec2 getLinearVelocity() {
        return new b2Vec2(getBufPtr().duplicate(CHandler.IS_64_BIT ? 80 : 76, 8), true);
    }

    /**
     * The desired linear velocity
     */
    public void getLinearVelocity(b2Vec2 toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), CHandler.IS_64_BIT ? 80 : 76, 8);
    }

    /**
     * The desired linear velocity
     */
    public void setLinearVelocity(b2Vec2 toCopyFrom) {
        getBufPtr().copyFrom(CHandler.IS_64_BIT ? 80 : 76, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * The maximum motor force in newtons
     */
    public float maxVelocityForce() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 88 : 84);
    }

    /**
     * The maximum motor force in newtons
     */
    public void maxVelocityForce(float maxVelocityForce) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 88 : 84, maxVelocityForce);
    }

    /**
     * The desired angular velocity
     */
    public float angularVelocity() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 92 : 88);
    }

    /**
     * The desired angular velocity
     */
    public void angularVelocity(float angularVelocity) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 92 : 88, angularVelocity);
    }

    /**
     * The maximum motor torque in newton-meters
     */
    public float maxVelocityTorque() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 96 : 92);
    }

    /**
     * The maximum motor torque in newton-meters
     */
    public void maxVelocityTorque(float maxVelocityTorque) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 96 : 92, maxVelocityTorque);
    }

    /**
     * Linear spring hertz for position control
     */
    public float linearHertz() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 100 : 96);
    }

    /**
     * Linear spring hertz for position control
     */
    public void linearHertz(float linearHertz) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 100 : 96, linearHertz);
    }

    /**
     * Linear spring damping ratio
     */
    public float linearDampingRatio() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 104 : 100);
    }

    /**
     * Linear spring damping ratio
     */
    public void linearDampingRatio(float linearDampingRatio) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 104 : 100, linearDampingRatio);
    }

    /**
     * Maximum spring force in newtons
     */
    public float maxSpringForce() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 108 : 104);
    }

    /**
     * Maximum spring force in newtons
     */
    public void maxSpringForce(float maxSpringForce) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 108 : 104, maxSpringForce);
    }

    /**
     * Angular spring hertz for position control
     */
    public float angularHertz() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 112 : 108);
    }

    /**
     * Angular spring hertz for position control
     */
    public void angularHertz(float angularHertz) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 112 : 108, angularHertz);
    }

    /**
     * Angular spring damping ratio
     */
    public float angularDampingRatio() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 116 : 112);
    }

    /**
     * Angular spring damping ratio
     */
    public void angularDampingRatio(float angularDampingRatio) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 116 : 112, angularDampingRatio);
    }

    /**
     * Maximum spring torque in newton-meters
     */
    public float maxSpringTorque() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 120 : 116);
    }

    /**
     * Maximum spring torque in newton-meters
     */
    public void maxSpringTorque(float maxSpringTorque) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 120 : 116, maxSpringTorque);
    }

    /**
     * Used internally to detect a valid definition. DO NOT SET.
     */
    public int internalValue() {
        return getBufPtr().getInt(CHandler.IS_64_BIT ? 124 : 120);
    }

    /**
     * Used internally to detect a valid definition. DO NOT SET.
     */
    public void internalValue(int internalValue) {
        getBufPtr().setInt(CHandler.IS_64_BIT ? 124 : 120, internalValue);
    }

    public static final class b2MotorJointDefPointer extends StackElementPointer<b2MotorJointDef> {

        public b2MotorJointDefPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2MotorJointDefPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2MotorJointDefPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2MotorJointDefPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2MotorJointDefPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2MotorJointDefPointer() {
            this(1, true);
        }

        public b2MotorJointDefPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2MotorJointDef createStackElement(long ptr, boolean freeOnGC) {
            return new b2MotorJointDef(ptr, freeOnGC);
        }
    }
}
