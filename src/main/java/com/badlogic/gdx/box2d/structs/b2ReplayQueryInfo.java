// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;
import com.badlogic.gdx.box2d.enums.b2ReplayQueryType;
import com.badlogic.gdx.box2d.structs.b2QueryFilter;
import com.badlogic.gdx.box2d.structs.b2AABB;
import com.badlogic.gdx.box2d.structs.b2Vec2;

/**
 * A spatial query recorded during a replayed frame, exposed for inspection.
 * @ingroup replay
 */
public final class b2ReplayQueryInfo extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(72).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2ReplayQueryInfo(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2ReplayQueryInfo(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2ReplayQueryInfo() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2ReplayQueryInfo.b2ReplayQueryInfoPointer asPointer() {
        return new b2ReplayQueryInfo.b2ReplayQueryInfoPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2ReplayQueryInfo.b2ReplayQueryInfoPointer ptr) {
        ptr.setPointer(this);
    }

    /**
     * the query type
     */
    public b2ReplayQueryType type() {
        return b2ReplayQueryType.getByIndex((int) getBufPtr().getUInt(0));
    }

    /**
     * the query type
     */
    public void type(b2ReplayQueryType type) {
        getBufPtr().setUInt(0, type.getIndex());
    }

    /**
     * the query filter
     */
    public b2QueryFilter filter() {
        return new b2QueryFilter(getPointer() + (CHandler.IS_COMPILED_ANDROID_X86 ? 4 : 8), false);
    }

    /**
     * the query filter
     */
    public void filter(b2QueryFilter toSetPtr) {
        toSetPtr.setPointer(getPointer() + (CHandler.IS_COMPILED_ANDROID_X86 ? 4 : 8), 16, this);
    }

    /**
     * the query filter
     */
    public b2QueryFilter getFilter() {
        return new b2QueryFilter(getBufPtr().duplicate(CHandler.IS_COMPILED_ANDROID_X86 ? 4 : 8, 16), true);
    }

    /**
     * the query filter
     */
    public void getFilter(b2QueryFilter toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), CHandler.IS_COMPILED_ANDROID_X86 ? 4 : 8, 16);
    }

    /**
     * the query filter
     */
    public void setFilter(b2QueryFilter toCopyFrom) {
        getBufPtr().copyFrom(CHandler.IS_COMPILED_ANDROID_X86 ? 4 : 8, toCopyFrom.getBufPtr(), 0, 16);
    }

    /**
     * overlap AABB, relative to origin
     */
    public b2AABB aabb() {
        return new b2AABB(getPointer() + (CHandler.IS_COMPILED_ANDROID_X86 ? 20 : 24), false);
    }

    /**
     * overlap AABB, relative to origin
     */
    public void aabb(b2AABB toSetPtr) {
        toSetPtr.setPointer(getPointer() + (CHandler.IS_COMPILED_ANDROID_X86 ? 20 : 24), 16, this);
    }

    /**
     * overlap AABB, relative to origin
     */
    public b2AABB getAabb() {
        return new b2AABB(getBufPtr().duplicate(CHandler.IS_COMPILED_ANDROID_X86 ? 20 : 24, 16), true);
    }

    /**
     * overlap AABB, relative to origin
     */
    public void getAabb(b2AABB toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), CHandler.IS_COMPILED_ANDROID_X86 ? 20 : 24, 16);
    }

    /**
     * overlap AABB, relative to origin
     */
    public void setAabb(b2AABB toCopyFrom) {
        getBufPtr().copyFrom(CHandler.IS_COMPILED_ANDROID_X86 ? 20 : 24, toCopyFrom.getBufPtr(), 0, 16);
    }

    /**
     * query origin
     */
    public b2Vec2 origin() {
        return new b2Vec2(getPointer() + (CHandler.IS_COMPILED_ANDROID_X86 ? 36 : 40), false);
    }

    /**
     * query origin
     */
    public void origin(b2Vec2 toSetPtr) {
        toSetPtr.setPointer(getPointer() + (CHandler.IS_COMPILED_ANDROID_X86 ? 36 : 40), 8, this);
    }

    /**
     * query origin
     */
    public b2Vec2 getOrigin() {
        return new b2Vec2(getBufPtr().duplicate(CHandler.IS_COMPILED_ANDROID_X86 ? 36 : 40, 8), true);
    }

    /**
     * query origin
     */
    public void getOrigin(b2Vec2 toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), CHandler.IS_COMPILED_ANDROID_X86 ? 36 : 40, 8);
    }

    /**
     * query origin
     */
    public void setOrigin(b2Vec2 toCopyFrom) {
        getBufPtr().copyFrom(CHandler.IS_COMPILED_ANDROID_X86 ? 36 : 40, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * ray and cast translation
     */
    public b2Vec2 translation() {
        return new b2Vec2(getPointer() + (CHandler.IS_COMPILED_ANDROID_X86 ? 44 : 48), false);
    }

    /**
     * ray and cast translation
     */
    public void translation(b2Vec2 toSetPtr) {
        toSetPtr.setPointer(getPointer() + (CHandler.IS_COMPILED_ANDROID_X86 ? 44 : 48), 8, this);
    }

    /**
     * ray and cast translation
     */
    public b2Vec2 getTranslation() {
        return new b2Vec2(getBufPtr().duplicate(CHandler.IS_COMPILED_ANDROID_X86 ? 44 : 48, 8), true);
    }

    /**
     * ray and cast translation
     */
    public void getTranslation(b2Vec2 toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), CHandler.IS_COMPILED_ANDROID_X86 ? 44 : 48, 8);
    }

    /**
     * ray and cast translation
     */
    public void setTranslation(b2Vec2 toCopyFrom) {
        getBufPtr().copyFrom(CHandler.IS_COMPILED_ANDROID_X86 ? 44 : 48, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * number of recorded results
     */
    public int hitCount() {
        return getBufPtr().getInt(CHandler.IS_COMPILED_ANDROID_X86 ? 52 : 56);
    }

    /**
     * number of recorded results
     */
    public void hitCount(int hitCount) {
        getBufPtr().setInt(CHandler.IS_COMPILED_ANDROID_X86 ? 52 : 56, hitCount);
    }

    public static final class b2ReplayQueryInfoPointer extends StackElementPointer<b2ReplayQueryInfo> {

        public b2ReplayQueryInfoPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2ReplayQueryInfoPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2ReplayQueryInfoPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2ReplayQueryInfoPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2ReplayQueryInfoPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2ReplayQueryInfoPointer() {
            this(1, true);
        }

        public b2ReplayQueryInfoPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2ReplayQueryInfo createStackElement(long ptr, boolean freeOnGC) {
            return new b2ReplayQueryInfo(ptr, freeOnGC);
        }
    }
}
