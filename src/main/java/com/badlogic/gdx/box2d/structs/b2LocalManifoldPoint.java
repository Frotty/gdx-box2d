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
 * Contact manifold point in local coordinates (frame A).
 */
public final class b2LocalManifoldPoint extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(50).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2LocalManifoldPoint(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2LocalManifoldPoint(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2LocalManifoldPoint() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2LocalManifoldPoint.b2LocalManifoldPointPointer asPointer() {
        return new b2LocalManifoldPoint.b2LocalManifoldPointPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2LocalManifoldPoint.b2LocalManifoldPointPointer ptr) {
        ptr.setPointer(this);
    }

    /**
     * Contact point in frame A
     */
    public b2Vec2 point() {
        return new b2Vec2(getPointer(), false);
    }

    /**
     * Contact point in frame A
     */
    public void point(b2Vec2 toSetPtr) {
        toSetPtr.setPointer(getPointer(), 8, this);
    }

    /**
     * Contact point in frame A
     */
    public b2Vec2 getPoint() {
        return new b2Vec2(getBufPtr().duplicate(0, 8), true);
    }

    /**
     * Contact point in frame A
     */
    public void getPoint(b2Vec2 toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 0, 8);
    }

    /**
     * Contact point in frame A
     */
    public void setPoint(b2Vec2 toCopyFrom) {
        getBufPtr().copyFrom(0, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * The separation of the contact point, negative if penetrating. May be positive or negative.
     */
    public float separation() {
        return getBufPtr().getFloat(8);
    }

    /**
     * The separation of the contact point, negative if penetrating. May be positive or negative.
     */
    public void separation(float separation) {
        getBufPtr().setFloat(8, separation);
    }

    /**
     * Uniquely identifies a contact point between two shapes
     */
    public char id() {
        return getBufPtr().getChar(12);
    }

    /**
     * Uniquely identifies a contact point between two shapes
     */
    public void id(char id) {
        getBufPtr().setChar(12, id);
    }

    public static final class b2LocalManifoldPointPointer extends StackElementPointer<b2LocalManifoldPoint> {

        public b2LocalManifoldPointPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2LocalManifoldPointPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2LocalManifoldPointPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2LocalManifoldPointPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2LocalManifoldPointPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2LocalManifoldPointPointer() {
            this(1, true);
        }

        public b2LocalManifoldPointPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2LocalManifoldPoint createStackElement(long ptr, boolean freeOnGC) {
            return new b2LocalManifoldPoint(ptr, freeOnGC);
        }
    }
}
