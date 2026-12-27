// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;
import com.badlogic.gdx.box2d.structs.b2AABB;
import com.badlogic.gdx.box2d.structs.b2Vec2;

/**
 * Input for casting an AABB through a dynamic tree
 */
public final class b2BoxCastInput extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(19).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2BoxCastInput(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2BoxCastInput(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2BoxCastInput() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2BoxCastInput.b2BoxCastInputPointer asPointer() {
        return new b2BoxCastInput.b2BoxCastInputPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2BoxCastInput.b2BoxCastInputPointer ptr) {
        ptr.setPointer(this);
    }

    /**
     * The AABB to cast, in the tree's frame.
     */
    public b2AABB box() {
        return new b2AABB(getPointer(), false);
    }

    /**
     * The AABB to cast, in the tree's frame.
     */
    public void box(b2AABB toSetPtr) {
        toSetPtr.setPointer(getPointer(), 16, this);
    }

    /**
     * The AABB to cast, in the tree's frame.
     */
    public b2AABB getBox() {
        return new b2AABB(getBufPtr().duplicate(0, 16), true);
    }

    /**
     * The AABB to cast, in the tree's frame.
     */
    public void getBox(b2AABB toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 0, 16);
    }

    /**
     * The AABB to cast, in the tree's frame.
     */
    public void setBox(b2AABB toCopyFrom) {
        getBufPtr().copyFrom(0, toCopyFrom.getBufPtr(), 0, 16);
    }

    /**
     * The sweep translation.
     */
    public b2Vec2 translation() {
        return new b2Vec2(getPointer() + (16), false);
    }

    /**
     * The sweep translation.
     */
    public void translation(b2Vec2 toSetPtr) {
        toSetPtr.setPointer(getPointer() + (16), 8, this);
    }

    /**
     * The sweep translation.
     */
    public b2Vec2 getTranslation() {
        return new b2Vec2(getBufPtr().duplicate(16, 8), true);
    }

    /**
     * The sweep translation.
     */
    public void getTranslation(b2Vec2 toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 16, 8);
    }

    /**
     * The sweep translation.
     */
    public void setTranslation(b2Vec2 toCopyFrom) {
        getBufPtr().copyFrom(16, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * The maximum fraction of the translation to consider, typically 1.
     */
    public float maxFraction() {
        return getBufPtr().getFloat(24);
    }

    /**
     * The maximum fraction of the translation to consider, typically 1.
     */
    public void maxFraction(float maxFraction) {
        getBufPtr().setFloat(24, maxFraction);
    }

    public static final class b2BoxCastInputPointer extends StackElementPointer<b2BoxCastInput> {

        public b2BoxCastInputPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2BoxCastInputPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2BoxCastInputPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2BoxCastInputPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2BoxCastInputPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2BoxCastInputPointer() {
            this(1, true);
        }

        public b2BoxCastInputPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2BoxCastInput createStackElement(long ptr, boolean freeOnGC) {
            return new b2BoxCastInput(ptr, freeOnGC);
        }
    }
}
