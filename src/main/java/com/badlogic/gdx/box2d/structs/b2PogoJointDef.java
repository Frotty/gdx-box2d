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
 * Pogo joint definition
 * @ingroup pogo_joint
 */
public final class b2PogoJointDef extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(61).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2PogoJointDef(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2PogoJointDef(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2PogoJointDef() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2PogoJointDef.b2PogoJointDefPointer asPointer() {
        return new b2PogoJointDef.b2PogoJointDefPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2PogoJointDef.b2PogoJointDefPointer ptr) {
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
     * Normal vector at the contact
     */
    public b2Vec2 normal() {
        return new b2Vec2(getPointer() + (CHandler.IS_64_BIT ? 80 : 76), false);
    }

    /**
     * Normal vector at the contact
     */
    public void normal(b2Vec2 toSetPtr) {
        toSetPtr.setPointer(getPointer() + (CHandler.IS_64_BIT ? 80 : 76), 8, this);
    }

    /**
     * Normal vector at the contact
     */
    public b2Vec2 getNormal() {
        return new b2Vec2(getBufPtr().duplicate(CHandler.IS_64_BIT ? 80 : 76, 8), true);
    }

    /**
     * Normal vector at the contact
     */
    public void getNormal(b2Vec2 toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), CHandler.IS_64_BIT ? 80 : 76, 8);
    }

    /**
     * Normal vector at the contact
     */
    public void setNormal(b2Vec2 toCopyFrom) {
        getBufPtr().copyFrom(CHandler.IS_64_BIT ? 80 : 76, toCopyFrom.getBufPtr(), 0, 8);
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
     * Spring length.
     */
    public float restLength() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 96 : 92);
    }

    /**
     * Spring length.
     */
    public void restLength(float restLength) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 96 : 92, restLength);
    }

    /**
     * Maximum tension force. Controls how sticky the mover is to ground.
     */
    public float maxTensionForce() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 100 : 96);
    }

    /**
     * Maximum tension force. Controls how sticky the mover is to ground.
     */
    public void maxTensionForce(float maxTensionForce) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 100 : 96, maxTensionForce);
    }

    /**
     * Maximum compression force. How hard the pogo pushes the mover up from the ground.
     */
    public float maxCompressionForce() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 104 : 100);
    }

    /**
     * Maximum compression force. How hard the pogo pushes the mover up from the ground.
     */
    public void maxCompressionForce(float maxCompressionForce) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 104 : 100, maxCompressionForce);
    }

    /**
     *  The initial pogo internal impulse. The pogo is typically recreated every frame. This gives a
     * 	 way to move the internal state forward for smoother spring behavior.
     */
    public float impulse() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 108 : 104);
    }

    /**
     *  The initial pogo internal impulse. The pogo is typically recreated every frame. This gives a
     * 	 way to move the internal state forward for smoother spring behavior.
     */
    public void impulse(float impulse) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 108 : 104, impulse);
    }

    /**
     *  The initial pogo internal velocity. The pogo is typically recreated every frame. This gives
     * 	 a way to move the internal state forward for smoother spring behavior.
     */
    public float velocity() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 112 : 108);
    }

    /**
     *  The initial pogo internal velocity. The pogo is typically recreated every frame. This gives
     * 	 a way to move the internal state forward for smoother spring behavior.
     */
    public void velocity(float velocity) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 112 : 108, velocity);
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

    public static final class b2PogoJointDefPointer extends StackElementPointer<b2PogoJointDef> {

        public b2PogoJointDefPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2PogoJointDefPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2PogoJointDefPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2PogoJointDefPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2PogoJointDefPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2PogoJointDefPointer() {
            this(1, true);
        }

        public b2PogoJointDefPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2PogoJointDef createStackElement(long ptr, boolean freeOnGC) {
            return new b2PogoJointDef(ptr, freeOnGC);
        }
    }
}
