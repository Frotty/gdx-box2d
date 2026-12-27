// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;
import com.badlogic.gdx.box2d.structs.b2Vec2;
import com.badlogic.gdx.box2d.structs.b2SurfaceMaterial;
import com.badlogic.gdx.box2d.structs.b2Filter;

/**
 * Used to create a chain of line segments. This is designed to eliminate ghost collisions with
 * some limitations.
 * - chains are one-sided
 * - chains have no mass and should be used on static bodies
 * - chains have a counter-clockwise winding order (normal points right of segment direction)
 * - chains are either a loop or open
 * - the distance between any two points must be greater than B2_LINEAR_SLOP
 * - a chain shape should not self intersect (this is not validated)
 * - an open chain shape needs a leading and trailing ghost point.
 * - you may overlap two open chains using the ghost points to get smooth collision.
 * - a chain shape creates multiple line segment shapes on the body
 * https://en.wikipedia.org/wiki/Polygonal_chain
 * Must be initialized using b2DefaultChainDef().
 * @warning Do not use chain shapes unless you understand the limitations. This is an advanced
 * feature.
 * @ingroup chain
 */
public final class b2ChainDef extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(23).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2ChainDef(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2ChainDef(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2ChainDef() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2ChainDef.b2ChainDefPointer asPointer() {
        return new b2ChainDef.b2ChainDefPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2ChainDef.b2ChainDefPointer ptr) {
        ptr.setPointer(this);
    }

    /**
     * Use this to store application specific shape data.
     */
    public VoidPointer userData() {
        return new VoidPointer(getBufPtr().getNativePointer(0), false);
    }

    /**
     * Use this to store application specific shape data.
     */
    public void userData(VoidPointer userData) {
        getBufPtr().setNativePointer(0, userData.getPointer());
    }

    /**
     *  Array of chain points. Each consecutive pair forms a segment. For a loop the last and first
     * 	 point form a segment. Cloned.
     */
    public b2Vec2.b2Vec2Pointer points() {
        return new b2Vec2.b2Vec2Pointer(getBufPtr().getNativePointer(CHandler.IS_64_BIT ? 8 : 4), false);
    }

    /**
     *  Array of chain points. Each consecutive pair forms a segment. For a loop the last and first
     * 	 point form a segment. Cloned.
     */
    public void points(b2Vec2.b2Vec2Pointer points) {
        getBufPtr().setNativePointer(CHandler.IS_64_BIT ? 8 : 4, points.getPointer());
    }

    /**
     *  The point count. At least 2 for an open chain and at least 3 for a loop.
     * 	 segmentCount = isLoop ? pointCount : pointCount - 1
     */
    public int pointCount() {
        return getBufPtr().getInt(CHandler.IS_64_BIT ? 16 : 8);
    }

    /**
     *  The point count. At least 2 for an open chain and at least 3 for a loop.
     * 	 segmentCount = isLoop ? pointCount : pointCount - 1
     */
    public void pointCount(int pointCount) {
        getBufPtr().setInt(CHandler.IS_64_BIT ? 16 : 8, pointCount);
    }

    /**
     *  Leading ghost point for an open chain. Distance from first point must be greater than
     * 	 B2_LINEAR_SLOP. Ignored for loops.
     */
    public b2Vec2 ghost1() {
        return new b2Vec2(getPointer() + (CHandler.IS_64_BIT ? 20 : 12), false);
    }

    /**
     *  Leading ghost point for an open chain. Distance from first point must be greater than
     * 	 B2_LINEAR_SLOP. Ignored for loops.
     */
    public void ghost1(b2Vec2 toSetPtr) {
        toSetPtr.setPointer(getPointer() + (CHandler.IS_64_BIT ? 20 : 12), 8, this);
    }

    /**
     *  Leading ghost point for an open chain. Distance from first point must be greater than
     * 	 B2_LINEAR_SLOP. Ignored for loops.
     */
    public b2Vec2 getGhost1() {
        return new b2Vec2(getBufPtr().duplicate(CHandler.IS_64_BIT ? 20 : 12, 8), true);
    }

    /**
     *  Leading ghost point for an open chain. Distance from first point must be greater than
     * 	 B2_LINEAR_SLOP. Ignored for loops.
     */
    public void getGhost1(b2Vec2 toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), CHandler.IS_64_BIT ? 20 : 12, 8);
    }

    /**
     *  Leading ghost point for an open chain. Distance from first point must be greater than
     * 	 B2_LINEAR_SLOP. Ignored for loops.
     */
    public void setGhost1(b2Vec2 toCopyFrom) {
        getBufPtr().copyFrom(CHandler.IS_64_BIT ? 20 : 12, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     *  Ending ghost point for an open chain. Distance from last point must be greater than
     * 	 B2_LINEAR_SLOP. Ignored for loops.
     */
    public b2Vec2 ghost2() {
        return new b2Vec2(getPointer() + (CHandler.IS_64_BIT ? 28 : 20), false);
    }

    /**
     *  Ending ghost point for an open chain. Distance from last point must be greater than
     * 	 B2_LINEAR_SLOP. Ignored for loops.
     */
    public void ghost2(b2Vec2 toSetPtr) {
        toSetPtr.setPointer(getPointer() + (CHandler.IS_64_BIT ? 28 : 20), 8, this);
    }

    /**
     *  Ending ghost point for an open chain. Distance from last point must be greater than
     * 	 B2_LINEAR_SLOP. Ignored for loops.
     */
    public b2Vec2 getGhost2() {
        return new b2Vec2(getBufPtr().duplicate(CHandler.IS_64_BIT ? 28 : 20, 8), true);
    }

    /**
     *  Ending ghost point for an open chain. Distance from last point must be greater than
     * 	 B2_LINEAR_SLOP. Ignored for loops.
     */
    public void getGhost2(b2Vec2 toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), CHandler.IS_64_BIT ? 28 : 20, 8);
    }

    /**
     *  Ending ghost point for an open chain. Distance from last point must be greater than
     * 	 B2_LINEAR_SLOP. Ignored for loops.
     */
    public void setGhost2(b2Vec2 toCopyFrom) {
        getBufPtr().copyFrom(CHandler.IS_64_BIT ? 28 : 20, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * One material for the whole chain or one for each segment. Cloned.
     */
    public b2SurfaceMaterial.b2SurfaceMaterialPointer materials() {
        return new b2SurfaceMaterial.b2SurfaceMaterialPointer(getBufPtr().getNativePointer(CHandler.IS_64_BIT ? 40 : 28), false);
    }

    /**
     * One material for the whole chain or one for each segment. Cloned.
     */
    public void materials(b2SurfaceMaterial.b2SurfaceMaterialPointer materials) {
        getBufPtr().setNativePointer(CHandler.IS_64_BIT ? 40 : 28, materials.getPointer());
    }

    /**
     * The material count. Must be 1 or the segment count.
     */
    public int materialCount() {
        return getBufPtr().getInt(CHandler.IS_64_BIT ? 48 : 32);
    }

    /**
     * The material count. Must be 1 or the segment count.
     */
    public void materialCount(int materialCount) {
        getBufPtr().setInt(CHandler.IS_64_BIT ? 48 : 32, materialCount);
    }

    /**
     * Contact filtering data.
     */
    public b2Filter filter() {
        return new b2Filter(getPointer() + ((CHandler.IS_COMPILED_ANDROID_X86) ? 36 : ((CHandler.IS_64_BIT && CHandler.IS_COMPILED_WIN) || (CHandler.IS_64_BIT && CHandler.IS_COMPILED_UNIX)) ? 56 : 40), false);
    }

    /**
     * Contact filtering data.
     */
    public void filter(b2Filter toSetPtr) {
        toSetPtr.setPointer(getPointer() + ((CHandler.IS_COMPILED_ANDROID_X86) ? 36 : ((CHandler.IS_64_BIT && CHandler.IS_COMPILED_WIN) || (CHandler.IS_64_BIT && CHandler.IS_COMPILED_UNIX)) ? 56 : 40), CHandler.IS_COMPILED_ANDROID_X86 ? 20 : 24, this);
    }

    /**
     * Contact filtering data.
     */
    public b2Filter getFilter() {
        return new b2Filter(getBufPtr().duplicate((CHandler.IS_COMPILED_ANDROID_X86) ? 36 : ((CHandler.IS_64_BIT && CHandler.IS_COMPILED_WIN) || (CHandler.IS_64_BIT && CHandler.IS_COMPILED_UNIX)) ? 56 : 40, CHandler.IS_COMPILED_ANDROID_X86 ? 20 : 24), true);
    }

    /**
     * Contact filtering data.
     */
    public void getFilter(b2Filter toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), (CHandler.IS_COMPILED_ANDROID_X86) ? 36 : ((CHandler.IS_64_BIT && CHandler.IS_COMPILED_WIN) || (CHandler.IS_64_BIT && CHandler.IS_COMPILED_UNIX)) ? 56 : 40, CHandler.IS_COMPILED_ANDROID_X86 ? 20 : 24);
    }

    /**
     * Contact filtering data.
     */
    public void setFilter(b2Filter toCopyFrom) {
        getBufPtr().copyFrom((CHandler.IS_COMPILED_ANDROID_X86) ? 36 : ((CHandler.IS_64_BIT && CHandler.IS_COMPILED_WIN) || (CHandler.IS_64_BIT && CHandler.IS_COMPILED_UNIX)) ? 56 : 40, toCopyFrom.getBufPtr(), 0, CHandler.IS_COMPILED_ANDROID_X86 ? 20 : 24);
    }

    /**
     * Indicates a closed chain formed by connecting the first and last point.
     */
    public boolean isLoop() {
        return getBufPtr().getBoolean((CHandler.IS_COMPILED_ANDROID_X86) ? 56 : ((CHandler.IS_64_BIT && CHandler.IS_COMPILED_WIN) || (CHandler.IS_64_BIT && CHandler.IS_COMPILED_UNIX)) ? 80 : 64);
    }

    /**
     * Indicates a closed chain formed by connecting the first and last point.
     */
    public void isLoop(boolean isLoop) {
        getBufPtr().setBoolean((CHandler.IS_COMPILED_ANDROID_X86) ? 56 : ((CHandler.IS_64_BIT && CHandler.IS_COMPILED_WIN) || (CHandler.IS_64_BIT && CHandler.IS_COMPILED_UNIX)) ? 80 : 64, isLoop);
    }

    /**
     * Enable sensors to detect this chain. False by default.
     */
    public boolean enableSensorEvents() {
        return getBufPtr().getBoolean((CHandler.IS_COMPILED_ANDROID_X86) ? 57 : ((CHandler.IS_64_BIT && CHandler.IS_COMPILED_WIN) || (CHandler.IS_64_BIT && CHandler.IS_COMPILED_UNIX)) ? 81 : 65);
    }

    /**
     * Enable sensors to detect this chain. False by default.
     */
    public void enableSensorEvents(boolean enableSensorEvents) {
        getBufPtr().setBoolean((CHandler.IS_COMPILED_ANDROID_X86) ? 57 : ((CHandler.IS_64_BIT && CHandler.IS_COMPILED_WIN) || (CHandler.IS_64_BIT && CHandler.IS_COMPILED_UNIX)) ? 81 : 65, enableSensorEvents);
    }

    /**
     * Used internally to detect a valid definition. DO NOT SET.
     */
    public int internalValue() {
        return getBufPtr().getInt((CHandler.IS_COMPILED_ANDROID_X86) ? 60 : ((CHandler.IS_64_BIT && CHandler.IS_COMPILED_WIN) || (CHandler.IS_64_BIT && CHandler.IS_COMPILED_UNIX)) ? 84 : 68);
    }

    /**
     * Used internally to detect a valid definition. DO NOT SET.
     */
    public void internalValue(int internalValue) {
        getBufPtr().setInt((CHandler.IS_COMPILED_ANDROID_X86) ? 60 : ((CHandler.IS_64_BIT && CHandler.IS_COMPILED_WIN) || (CHandler.IS_64_BIT && CHandler.IS_COMPILED_UNIX)) ? 84 : 68, internalValue);
    }

    public static final class b2ChainDefPointer extends StackElementPointer<b2ChainDef> {

        public b2ChainDefPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2ChainDefPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2ChainDefPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2ChainDefPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2ChainDefPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2ChainDefPointer() {
            this(1, true);
        }

        public b2ChainDefPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2ChainDef createStackElement(long ptr, boolean freeOnGC) {
            return new b2ChainDef(ptr, freeOnGC);
        }
    }
}
