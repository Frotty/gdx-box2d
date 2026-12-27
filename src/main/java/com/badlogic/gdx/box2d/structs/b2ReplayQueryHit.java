// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;
import com.badlogic.gdx.box2d.structs.b2ShapeId;
import com.badlogic.gdx.box2d.structs.b2Vec2;

/**
 * One result of a recorded spatial query.
 * @ingroup replay
 */
public final class b2ReplayQueryHit extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(71).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2ReplayQueryHit(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2ReplayQueryHit(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2ReplayQueryHit() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2ReplayQueryHit.b2ReplayQueryHitPointer asPointer() {
        return new b2ReplayQueryHit.b2ReplayQueryHitPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2ReplayQueryHit.b2ReplayQueryHitPointer ptr) {
        ptr.setPointer(this);
    }

    /**
     * the shape hit
     */
    public b2ShapeId shapeId() {
        return new b2ShapeId(getPointer(), false);
    }

    /**
     * the shape hit
     */
    public void shapeId(b2ShapeId toSetPtr) {
        toSetPtr.setPointer(getPointer(), 8, this);
    }

    /**
     * the shape hit
     */
    public b2ShapeId getShapeId() {
        return new b2ShapeId(getBufPtr().duplicate(0, 8), true);
    }

    /**
     * the shape hit
     */
    public void getShapeId(b2ShapeId toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 0, 8);
    }

    /**
     * the shape hit
     */
    public void setShapeId(b2ShapeId toCopyFrom) {
        getBufPtr().copyFrom(0, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * the hit point on the shape surface
     */
    public b2Vec2 point() {
        return new b2Vec2(getPointer() + (8), false);
    }

    /**
     * the hit point on the shape surface
     */
    public void point(b2Vec2 toSetPtr) {
        toSetPtr.setPointer(getPointer() + (8), 8, this);
    }

    /**
     * the hit point on the shape surface
     */
    public b2Vec2 getPoint() {
        return new b2Vec2(getBufPtr().duplicate(8, 8), true);
    }

    /**
     * the hit point on the shape surface
     */
    public void getPoint(b2Vec2 toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 8, 8);
    }

    /**
     * the hit point on the shape surface
     */
    public void setPoint(b2Vec2 toCopyFrom) {
        getBufPtr().copyFrom(8, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * the unit normal vector at the hit point
     */
    public b2Vec2 normal() {
        return new b2Vec2(getPointer() + (16), false);
    }

    /**
     * the unit normal vector at the hit point
     */
    public void normal(b2Vec2 toSetPtr) {
        toSetPtr.setPointer(getPointer() + (16), 8, this);
    }

    /**
     * the unit normal vector at the hit point
     */
    public b2Vec2 getNormal() {
        return new b2Vec2(getBufPtr().duplicate(16, 8), true);
    }

    /**
     * the unit normal vector at the hit point
     */
    public void getNormal(b2Vec2 toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 16, 8);
    }

    /**
     * the unit normal vector at the hit point
     */
    public void setNormal(b2Vec2 toCopyFrom) {
        getBufPtr().copyFrom(16, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * the query translation fraction
     */
    public float fraction() {
        return getBufPtr().getFloat(24);
    }

    /**
     * the query translation fraction
     */
    public void fraction(float fraction) {
        getBufPtr().setFloat(24, fraction);
    }

    public static final class b2ReplayQueryHitPointer extends StackElementPointer<b2ReplayQueryHit> {

        public b2ReplayQueryHitPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2ReplayQueryHitPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2ReplayQueryHitPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2ReplayQueryHitPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2ReplayQueryHitPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2ReplayQueryHitPointer() {
            this(1, true);
        }

        public b2ReplayQueryHitPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2ReplayQueryHit createStackElement(long ptr, boolean freeOnGC) {
            return new b2ReplayQueryHit(ptr, freeOnGC);
        }
    }
}
