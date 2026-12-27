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
 * A mover joint is used to move a dynamic character mover through velocity commands. The x and y
 * directions are handled separately. Does not affect rotation.
 * @ingroup mover_joint
 */
public final class b2MoverJointDef extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(57).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2MoverJointDef(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2MoverJointDef(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2MoverJointDef() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2MoverJointDef.b2MoverJointDefPointer asPointer() {
        return new b2MoverJointDef.b2MoverJointDefPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2MoverJointDef.b2MoverJointDefPointer ptr) {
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
     * The maximum motor force in newtons.
     */
    public b2Vec2 maxVelocityForce() {
        return new b2Vec2(getPointer() + (CHandler.IS_64_BIT ? 88 : 84), false);
    }

    /**
     * The maximum motor force in newtons.
     */
    public void maxVelocityForce(b2Vec2 toSetPtr) {
        toSetPtr.setPointer(getPointer() + (CHandler.IS_64_BIT ? 88 : 84), 8, this);
    }

    /**
     * The maximum motor force in newtons.
     */
    public b2Vec2 getMaxVelocityForce() {
        return new b2Vec2(getBufPtr().duplicate(CHandler.IS_64_BIT ? 88 : 84, 8), true);
    }

    /**
     * The maximum motor force in newtons.
     */
    public void getMaxVelocityForce(b2Vec2 toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), CHandler.IS_64_BIT ? 88 : 84, 8);
    }

    /**
     * The maximum motor force in newtons.
     */
    public void setMaxVelocityForce(b2Vec2 toCopyFrom) {
        getBufPtr().copyFrom(CHandler.IS_64_BIT ? 88 : 84, toCopyFrom.getBufPtr(), 0, 8);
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

    public static final class b2MoverJointDefPointer extends StackElementPointer<b2MoverJointDef> {

        public b2MoverJointDefPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2MoverJointDefPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2MoverJointDefPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2MoverJointDefPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2MoverJointDefPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2MoverJointDefPointer() {
            this(1, true);
        }

        public b2MoverJointDefPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2MoverJointDef createStackElement(long ptr, boolean freeOnGC) {
            return new b2MoverJointDef(ptr, freeOnGC);
        }
    }
}
