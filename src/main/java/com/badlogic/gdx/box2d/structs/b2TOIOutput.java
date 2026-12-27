// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;
import com.badlogic.gdx.box2d.enums.b2TOIState;
import com.badlogic.gdx.box2d.structs.b2Vec2;

/**
 * Time of impact output
 */
public final class b2TOIOutput extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(91).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2TOIOutput(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2TOIOutput(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2TOIOutput() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2TOIOutput.b2TOIOutputPointer asPointer() {
        return new b2TOIOutput.b2TOIOutputPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2TOIOutput.b2TOIOutputPointer ptr) {
        ptr.setPointer(this);
    }

    /**
     * The type of result
     */
    public b2TOIState state() {
        return b2TOIState.getByIndex((int) getBufPtr().getUInt(0));
    }

    /**
     * The type of result
     */
    public void state(b2TOIState state) {
        getBufPtr().setUInt(0, state.getIndex());
    }

    /**
     * The hit point
     */
    public b2Vec2 point() {
        return new b2Vec2(getPointer() + (4), false);
    }

    /**
     * The hit point
     */
    public void point(b2Vec2 toSetPtr) {
        toSetPtr.setPointer(getPointer() + (4), 8, this);
    }

    /**
     * The hit point
     */
    public b2Vec2 getPoint() {
        return new b2Vec2(getBufPtr().duplicate(4, 8), true);
    }

    /**
     * The hit point
     */
    public void getPoint(b2Vec2 toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 4, 8);
    }

    /**
     * The hit point
     */
    public void setPoint(b2Vec2 toCopyFrom) {
        getBufPtr().copyFrom(4, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * The hit normal
     */
    public b2Vec2 normal() {
        return new b2Vec2(getPointer() + (12), false);
    }

    /**
     * The hit normal
     */
    public void normal(b2Vec2 toSetPtr) {
        toSetPtr.setPointer(getPointer() + (12), 8, this);
    }

    /**
     * The hit normal
     */
    public b2Vec2 getNormal() {
        return new b2Vec2(getBufPtr().duplicate(12, 8), true);
    }

    /**
     * The hit normal
     */
    public void getNormal(b2Vec2 toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 12, 8);
    }

    /**
     * The hit normal
     */
    public void setNormal(b2Vec2 toCopyFrom) {
        getBufPtr().copyFrom(12, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * The sweep time of the collision
     */
    public float fraction() {
        return getBufPtr().getFloat(20);
    }

    /**
     * The sweep time of the collision
     */
    public void fraction(float fraction) {
        getBufPtr().setFloat(20, fraction);
    }

    public static final class b2TOIOutputPointer extends StackElementPointer<b2TOIOutput> {

        public b2TOIOutputPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2TOIOutputPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2TOIOutputPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2TOIOutputPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2TOIOutputPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2TOIOutputPointer() {
            this(1, true);
        }

        public b2TOIOutputPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2TOIOutput createStackElement(long ptr, boolean freeOnGC) {
            return new b2TOIOutput(ptr, freeOnGC);
        }
    }
}
