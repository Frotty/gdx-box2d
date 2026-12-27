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
 * Prismatic joint definition Body B may slide along the x-axis in local frame A. Body B cannot
 * rotate relative to body A. The joint translation is zero when the local frame origins coincide
 * in world space.
 * @ingroup prismatic_joint
 */
public final class b2PrismaticJointDef extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(63).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2PrismaticJointDef(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2PrismaticJointDef(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2PrismaticJointDef() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2PrismaticJointDef.b2PrismaticJointDefPointer asPointer() {
        return new b2PrismaticJointDef.b2PrismaticJointDefPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2PrismaticJointDef.b2PrismaticJointDefPointer ptr) {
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
     * Enable a linear spring along the prismatic joint axis
     */
    public boolean enableSpring() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 80 : 76);
    }

    /**
     * Enable a linear spring along the prismatic joint axis
     */
    public void enableSpring(boolean enableSpring) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 80 : 76, enableSpring);
    }

    /**
     * The spring stiffness Hertz, cycles per second
     */
    public float hertz() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 84 : 80);
    }

    /**
     * The spring stiffness Hertz, cycles per second
     */
    public void hertz(float hertz) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 84 : 80, hertz);
    }

    /**
     * The spring damping ratio, non-dimensional
     */
    public float dampingRatio() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 88 : 84);
    }

    /**
     * The spring damping ratio, non-dimensional
     */
    public void dampingRatio(float dampingRatio) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 88 : 84, dampingRatio);
    }

    /**
     *  The target translation for the joint in meters. The spring-damper will drive to this
     * 	 translation.
     */
    public float targetTranslation() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 92 : 88);
    }

    /**
     *  The target translation for the joint in meters. The spring-damper will drive to this
     * 	 translation.
     */
    public void targetTranslation(float targetTranslation) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 92 : 88, targetTranslation);
    }

    /**
     * Enable/disable the joint limit
     */
    public boolean enableLimit() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 96 : 92);
    }

    /**
     * Enable/disable the joint limit
     */
    public void enableLimit(boolean enableLimit) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 96 : 92, enableLimit);
    }

    /**
     * The lower translation limit
     */
    public float lowerTranslation() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 100 : 96);
    }

    /**
     * The lower translation limit
     */
    public void lowerTranslation(float lowerTranslation) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 100 : 96, lowerTranslation);
    }

    /**
     * The upper translation limit
     */
    public float upperTranslation() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 104 : 100);
    }

    /**
     * The upper translation limit
     */
    public void upperTranslation(float upperTranslation) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 104 : 100, upperTranslation);
    }

    /**
     * Enable/disable the joint motor
     */
    public boolean enableMotor() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 108 : 104);
    }

    /**
     * Enable/disable the joint motor
     */
    public void enableMotor(boolean enableMotor) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 108 : 104, enableMotor);
    }

    /**
     * The maximum motor force, typically in newtons
     */
    public float maxMotorForce() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 112 : 108);
    }

    /**
     * The maximum motor force, typically in newtons
     */
    public void maxMotorForce(float maxMotorForce) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 112 : 108, maxMotorForce);
    }

    /**
     * The desired motor speed, typically in meters per second
     */
    public float motorSpeed() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 116 : 112);
    }

    /**
     * The desired motor speed, typically in meters per second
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

    public static final class b2PrismaticJointDefPointer extends StackElementPointer<b2PrismaticJointDef> {

        public b2PrismaticJointDefPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2PrismaticJointDefPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2PrismaticJointDefPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2PrismaticJointDefPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2PrismaticJointDefPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2PrismaticJointDefPointer() {
            this(1, true);
        }

        public b2PrismaticJointDefPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2PrismaticJointDef createStackElement(long ptr, boolean freeOnGC) {
            return new b2PrismaticJointDef(ptr, freeOnGC);
        }
    }
}
