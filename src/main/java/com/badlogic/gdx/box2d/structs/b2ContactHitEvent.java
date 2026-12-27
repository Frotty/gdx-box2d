// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;
import com.badlogic.gdx.box2d.structs.b2ShapeId;
import com.badlogic.gdx.box2d.structs.b2ContactId;
import com.badlogic.gdx.box2d.structs.b2Vec2;

/**
 * A hit event is generated when two shapes collide with a speed faster than the hit event
 * threshold. This may be reported for speculative contacts that have a confirmed impulse.
 */
public final class b2ContactHitEvent extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(32).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2ContactHitEvent(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2ContactHitEvent(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2ContactHitEvent() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2ContactHitEvent.b2ContactHitEventPointer asPointer() {
        return new b2ContactHitEvent.b2ContactHitEventPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2ContactHitEvent.b2ContactHitEventPointer ptr) {
        ptr.setPointer(this);
    }

    /**
     * Id of the first shape
     */
    public b2ShapeId shapeIdA() {
        return new b2ShapeId(getPointer(), false);
    }

    /**
     * Id of the first shape
     */
    public void shapeIdA(b2ShapeId toSetPtr) {
        toSetPtr.setPointer(getPointer(), 8, this);
    }

    /**
     * Id of the first shape
     */
    public b2ShapeId getShapeIdA() {
        return new b2ShapeId(getBufPtr().duplicate(0, 8), true);
    }

    /**
     * Id of the first shape
     */
    public void getShapeIdA(b2ShapeId toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 0, 8);
    }

    /**
     * Id of the first shape
     */
    public void setShapeIdA(b2ShapeId toCopyFrom) {
        getBufPtr().copyFrom(0, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * Id of the second shape
     */
    public b2ShapeId shapeIdB() {
        return new b2ShapeId(getPointer() + (8), false);
    }

    /**
     * Id of the second shape
     */
    public void shapeIdB(b2ShapeId toSetPtr) {
        toSetPtr.setPointer(getPointer() + (8), 8, this);
    }

    /**
     * Id of the second shape
     */
    public b2ShapeId getShapeIdB() {
        return new b2ShapeId(getBufPtr().duplicate(8, 8), true);
    }

    /**
     * Id of the second shape
     */
    public void getShapeIdB(b2ShapeId toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 8, 8);
    }

    /**
     * Id of the second shape
     */
    public void setShapeIdB(b2ShapeId toCopyFrom) {
        getBufPtr().copyFrom(8, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     *  Id of the contact.
     * 	 @warning this contact may have been destroyed
     * 	 @see b2Contact_IsValid
     */
    public b2ContactId contactId() {
        return new b2ContactId(getPointer() + (16), false);
    }

    /**
     *  Id of the contact.
     * 	 @warning this contact may have been destroyed
     * 	 @see b2Contact_IsValid
     */
    public void contactId(b2ContactId toSetPtr) {
        toSetPtr.setPointer(getPointer() + (16), 12, this);
    }

    /**
     *  Id of the contact.
     * 	 @warning this contact may have been destroyed
     * 	 @see b2Contact_IsValid
     */
    public b2ContactId getContactId() {
        return new b2ContactId(getBufPtr().duplicate(16, 12), true);
    }

    /**
     *  Id of the contact.
     * 	 @warning this contact may have been destroyed
     * 	 @see b2Contact_IsValid
     */
    public void getContactId(b2ContactId toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 16, 12);
    }

    /**
     *  Id of the contact.
     * 	 @warning this contact may have been destroyed
     * 	 @see b2Contact_IsValid
     */
    public void setContactId(b2ContactId toCopyFrom) {
        getBufPtr().copyFrom(16, toCopyFrom.getBufPtr(), 0, 12);
    }

    /**
     *  Point where the shapes hit. This is a mid-point between the two surfaces. It could be a
     * 	 speculative point where the shapes were not touching at the beginning of the time step. The
     * 	 point is reconstructed after the step, so when both bodies are moving it may trail the
     * 	 impact by up to one step of motion.
     */
    public b2Vec2 point() {
        return new b2Vec2(getPointer() + (28), false);
    }

    /**
     *  Point where the shapes hit. This is a mid-point between the two surfaces. It could be a
     * 	 speculative point where the shapes were not touching at the beginning of the time step. The
     * 	 point is reconstructed after the step, so when both bodies are moving it may trail the
     * 	 impact by up to one step of motion.
     */
    public void point(b2Vec2 toSetPtr) {
        toSetPtr.setPointer(getPointer() + (28), 8, this);
    }

    /**
     *  Point where the shapes hit. This is a mid-point between the two surfaces. It could be a
     * 	 speculative point where the shapes were not touching at the beginning of the time step. The
     * 	 point is reconstructed after the step, so when both bodies are moving it may trail the
     * 	 impact by up to one step of motion.
     */
    public b2Vec2 getPoint() {
        return new b2Vec2(getBufPtr().duplicate(28, 8), true);
    }

    /**
     *  Point where the shapes hit. This is a mid-point between the two surfaces. It could be a
     * 	 speculative point where the shapes were not touching at the beginning of the time step. The
     * 	 point is reconstructed after the step, so when both bodies are moving it may trail the
     * 	 impact by up to one step of motion.
     */
    public void getPoint(b2Vec2 toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 28, 8);
    }

    /**
     *  Point where the shapes hit. This is a mid-point between the two surfaces. It could be a
     * 	 speculative point where the shapes were not touching at the beginning of the time step. The
     * 	 point is reconstructed after the step, so when both bodies are moving it may trail the
     * 	 impact by up to one step of motion.
     */
    public void setPoint(b2Vec2 toCopyFrom) {
        getBufPtr().copyFrom(28, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * Normal vector pointing from shape A to shape B
     */
    public b2Vec2 normal() {
        return new b2Vec2(getPointer() + (36), false);
    }

    /**
     * Normal vector pointing from shape A to shape B
     */
    public void normal(b2Vec2 toSetPtr) {
        toSetPtr.setPointer(getPointer() + (36), 8, this);
    }

    /**
     * Normal vector pointing from shape A to shape B
     */
    public b2Vec2 getNormal() {
        return new b2Vec2(getBufPtr().duplicate(36, 8), true);
    }

    /**
     * Normal vector pointing from shape A to shape B
     */
    public void getNormal(b2Vec2 toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 36, 8);
    }

    /**
     * Normal vector pointing from shape A to shape B
     */
    public void setNormal(b2Vec2 toCopyFrom) {
        getBufPtr().copyFrom(36, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * The speed the shapes are approaching. Always positive. Typically in meters per second.
     */
    public float approachSpeed() {
        return getBufPtr().getFloat(44);
    }

    /**
     * The speed the shapes are approaching. Always positive. Typically in meters per second.
     */
    public void approachSpeed(float approachSpeed) {
        getBufPtr().setFloat(44, approachSpeed);
    }

    public static final class b2ContactHitEventPointer extends StackElementPointer<b2ContactHitEvent> {

        public b2ContactHitEventPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2ContactHitEventPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2ContactHitEventPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2ContactHitEventPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2ContactHitEventPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2ContactHitEventPointer() {
            this(1, true);
        }

        public b2ContactHitEventPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2ContactHitEvent createStackElement(long ptr, boolean freeOnGC) {
            return new b2ContactHitEvent(ptr, freeOnGC);
        }
    }
}
