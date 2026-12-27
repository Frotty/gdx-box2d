// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;
import com.badlogic.gdx.box2d.structs.b2Vec2;
import com.badlogic.gdx.box2d.structs.b2LocalManifoldPoint;

/**
 * Contact manifold in local coordinates (frame A).
 */
public final class b2LocalManifold extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(49).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2LocalManifold(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2LocalManifold(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2LocalManifold() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2LocalManifold.b2LocalManifoldPointer asPointer() {
        return new b2LocalManifold.b2LocalManifoldPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2LocalManifold.b2LocalManifoldPointer ptr) {
        ptr.setPointer(this);
    }

    /**
     * The unit normal vector in frame A, points from shape A to shape B
     */
    public b2Vec2 normal() {
        return new b2Vec2(getPointer(), false);
    }

    /**
     * The unit normal vector in frame A, points from shape A to shape B
     */
    public void normal(b2Vec2 toSetPtr) {
        toSetPtr.setPointer(getPointer(), 8, this);
    }

    /**
     * The unit normal vector in frame A, points from shape A to shape B
     */
    public b2Vec2 getNormal() {
        return new b2Vec2(getBufPtr().duplicate(0, 8), true);
    }

    /**
     * The unit normal vector in frame A, points from shape A to shape B
     */
    public void getNormal(b2Vec2 toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 0, 8);
    }

    /**
     * The unit normal vector in frame A, points from shape A to shape B
     */
    public void setNormal(b2Vec2 toCopyFrom) {
        getBufPtr().copyFrom(0, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * The manifold points, up to two are possible in 2D
     */
    public b2LocalManifoldPoint.b2LocalManifoldPointPointer points() {
        return new b2LocalManifoldPoint.b2LocalManifoldPointPointer(getPointer() + (8), false, 2);
    }

    /**
     * The manifold points, up to two are possible in 2D
     */
    public void points(b2LocalManifoldPoint.b2LocalManifoldPointPointer toSetPtr) {
        toSetPtr.setPointer(getPointer() + (8), 32, this);
    }

    /**
     * The manifold points, up to two are possible in 2D
     */
    public b2LocalManifoldPoint.b2LocalManifoldPointPointer getPoints() {
        return new b2LocalManifoldPoint.b2LocalManifoldPointPointer(getBufPtr().duplicate(8, 32), false, 2);
    }

    /**
     * The manifold points, up to two are possible in 2D
     */
    public void getPoints(b2LocalManifoldPoint.b2LocalManifoldPointPointer toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 8, 32);
    }

    /**
     * The manifold points, up to two are possible in 2D
     */
    public void setPoints(b2LocalManifoldPoint.b2LocalManifoldPointPointer toCopyFrom) {
        getBufPtr().copyFrom(8, toCopyFrom.getBufPtr(), 0, 32);
    }

    /**
     * The number of contact points, will be 0, 1, or 2
     */
    public int pointCount() {
        return getBufPtr().getInt(40);
    }

    /**
     * The number of contact points, will be 0, 1, or 2
     */
    public void pointCount(int pointCount) {
        getBufPtr().setInt(40, pointCount);
    }

    public static final class b2LocalManifoldPointer extends StackElementPointer<b2LocalManifold> {

        public b2LocalManifoldPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2LocalManifoldPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2LocalManifoldPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2LocalManifoldPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2LocalManifoldPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2LocalManifoldPointer() {
            this(1, true);
        }

        public b2LocalManifoldPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2LocalManifold createStackElement(long ptr, boolean freeOnGC) {
            return new b2LocalManifold(ptr, freeOnGC);
        }
    }
}
