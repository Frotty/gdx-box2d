// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;
import com.badlogic.gdx.box2d.structs.b2Vec2;

/**
 * A manifold point is a contact point belonging to a contact manifold. It holds details related to
 * the geometry and dynamics of the contact points. Box2D uses speculative collision so some
 * contact points may be separated. You may use the totalNormalImpulse to determine if there was an
 * interaction during the time step.
 */
public final class b2ManifoldPoint extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(52).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2ManifoldPoint(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2ManifoldPoint(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2ManifoldPoint() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2ManifoldPoint.b2ManifoldPointPointer asPointer() {
        return new b2ManifoldPoint.b2ManifoldPointPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2ManifoldPoint.b2ManifoldPointPointer ptr) {
        ptr.setPointer(this);
    }

    /**
     *  Location of the contact point relative to bodyA's center of mass in world space. This can be
     * 	 converted to a world point using:
     * 	 b2Pos worldPointA = b2OffsetPos(b2Body_GetWorldCenter(myBodyIdA), anchorA);
     */
    public b2Vec2 anchorA() {
        return new b2Vec2(getPointer(), false);
    }

    /**
     *  Location of the contact point relative to bodyA's center of mass in world space. This can be
     * 	 converted to a world point using:
     * 	 b2Pos worldPointA = b2OffsetPos(b2Body_GetWorldCenter(myBodyIdA), anchorA);
     */
    public void anchorA(b2Vec2 toSetPtr) {
        toSetPtr.setPointer(getPointer(), 8, this);
    }

    /**
     *  Location of the contact point relative to bodyA's center of mass in world space. This can be
     * 	 converted to a world point using:
     * 	 b2Pos worldPointA = b2OffsetPos(b2Body_GetWorldCenter(myBodyIdA), anchorA);
     */
    public b2Vec2 getAnchorA() {
        return new b2Vec2(getBufPtr().duplicate(0, 8), true);
    }

    /**
     *  Location of the contact point relative to bodyA's center of mass in world space. This can be
     * 	 converted to a world point using:
     * 	 b2Pos worldPointA = b2OffsetPos(b2Body_GetWorldCenter(myBodyIdA), anchorA);
     */
    public void getAnchorA(b2Vec2 toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 0, 8);
    }

    /**
     *  Location of the contact point relative to bodyA's center of mass in world space. This can be
     * 	 converted to a world point using:
     * 	 b2Pos worldPointA = b2OffsetPos(b2Body_GetWorldCenter(myBodyIdA), anchorA);
     */
    public void setAnchorA(b2Vec2 toCopyFrom) {
        getBufPtr().copyFrom(0, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * Similar for body B.
     */
    public b2Vec2 anchorB() {
        return new b2Vec2(getPointer() + (8), false);
    }

    /**
     * Similar for body B.
     */
    public void anchorB(b2Vec2 toSetPtr) {
        toSetPtr.setPointer(getPointer() + (8), 8, this);
    }

    /**
     * Similar for body B.
     */
    public b2Vec2 getAnchorB() {
        return new b2Vec2(getBufPtr().duplicate(8, 8), true);
    }

    /**
     * Similar for body B.
     */
    public void getAnchorB(b2Vec2 toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 8, 8);
    }

    /**
     * Similar for body B.
     */
    public void setAnchorB(b2Vec2 toCopyFrom) {
        getBufPtr().copyFrom(8, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * The separation of the contact point, negative if penetrating
     */
    public float separation() {
        return getBufPtr().getFloat(16);
    }

    /**
     * The separation of the contact point, negative if penetrating
     */
    public void separation(float separation) {
        getBufPtr().setFloat(16, separation);
    }

    /**
     * The impulse along the manifold normal vector.
     */
    public float normalImpulse() {
        return getBufPtr().getFloat(20);
    }

    /**
     * The impulse along the manifold normal vector.
     */
    public void normalImpulse(float normalImpulse) {
        getBufPtr().setFloat(20, normalImpulse);
    }

    /**
     * The friction impulse
     */
    public float tangentImpulse() {
        return getBufPtr().getFloat(24);
    }

    /**
     * The friction impulse
     */
    public void tangentImpulse(float tangentImpulse) {
        getBufPtr().setFloat(24, tangentImpulse);
    }

    /**
     *  The total normal impulse applied across sub-stepping and restitution. This is important to
     * 	 identify speculative contact points that had an interaction in the time step. This includes
     * 	 the warm starting impulse, the sub-step delta impulse, and the restitution impulse.
     */
    public float totalNormalImpulse() {
        return getBufPtr().getFloat(28);
    }

    /**
     *  The total normal impulse applied across sub-stepping and restitution. This is important to
     * 	 identify speculative contact points that had an interaction in the time step. This includes
     * 	 the warm starting impulse, the sub-step delta impulse, and the restitution impulse.
     */
    public void totalNormalImpulse(float totalNormalImpulse) {
        getBufPtr().setFloat(28, totalNormalImpulse);
    }

    /**
     *  Relative normal velocity pre-solve. Negative when approaching. This is only computed if hit
     * 	 events are enabled. It may be computed otherwise as a side effect of SIMD bundling, but that
     * 	 is not guaranteed.
     */
    public float normalVelocity() {
        return getBufPtr().getFloat(32);
    }

    /**
     *  Relative normal velocity pre-solve. Negative when approaching. This is only computed if hit
     * 	 events are enabled. It may be computed otherwise as a side effect of SIMD bundling, but that
     * 	 is not guaranteed.
     */
    public void normalVelocity(float normalVelocity) {
        getBufPtr().setFloat(32, normalVelocity);
    }

    /**
     * Cached separation used for contact recycling
     */
    public float baseSeparation() {
        return getBufPtr().getFloat(36);
    }

    /**
     * Cached separation used for contact recycling
     */
    public void baseSeparation(float baseSeparation) {
        getBufPtr().setFloat(36, baseSeparation);
    }

    /**
     * Uniquely identifies a contact point between two shapes
     */
    public char id() {
        return getBufPtr().getChar(40);
    }

    /**
     * Uniquely identifies a contact point between two shapes
     */
    public void id(char id) {
        getBufPtr().setChar(40, id);
    }

    /**
     * Did this contact point exist the previous step?
     */
    public boolean persisted() {
        return getBufPtr().getBoolean(42);
    }

    /**
     * Did this contact point exist the previous step?
     */
    public void persisted(boolean persisted) {
        getBufPtr().setBoolean(42, persisted);
    }

    public static final class b2ManifoldPointPointer extends StackElementPointer<b2ManifoldPoint> {

        public b2ManifoldPointPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2ManifoldPointPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2ManifoldPointPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2ManifoldPointPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2ManifoldPointPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2ManifoldPointPointer() {
            this(1, true);
        }

        public b2ManifoldPointPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2ManifoldPoint createStackElement(long ptr, boolean freeOnGC) {
            return new b2ManifoldPoint(ptr, freeOnGC);
        }
    }
}
