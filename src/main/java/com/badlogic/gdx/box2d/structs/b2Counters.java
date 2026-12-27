// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;
import com.badlogic.gdx.jnigen.runtime.pointer.integer.SIntPointer;

/**
 * Counters that give details of the simulation size.
 * @ingroup world
 */
public final class b2Counters extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(35).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2Counters(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2Counters(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2Counters() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2Counters.b2CountersPointer asPointer() {
        return new b2Counters.b2CountersPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2Counters.b2CountersPointer ptr) {
        ptr.setPointer(this);
    }

    /**
     */
    public long byteCount() {
        return getBufPtr().getLong(0);
    }

    /**
     */
    public void byteCount(long byteCount) {
        getBufPtr().setLong(0, byteCount);
    }

    /**
     */
    public int bodyCount() {
        return getBufPtr().getInt(8);
    }

    /**
     */
    public void bodyCount(int bodyCount) {
        getBufPtr().setInt(8, bodyCount);
    }

    /**
     */
    public int shapeCount() {
        return getBufPtr().getInt(12);
    }

    /**
     */
    public void shapeCount(int shapeCount) {
        getBufPtr().setInt(12, shapeCount);
    }

    /**
     */
    public int contactCount() {
        return getBufPtr().getInt(16);
    }

    /**
     */
    public void contactCount(int contactCount) {
        getBufPtr().setInt(16, contactCount);
    }

    /**
     */
    public int jointCount() {
        return getBufPtr().getInt(20);
    }

    /**
     */
    public void jointCount(int jointCount) {
        getBufPtr().setInt(20, jointCount);
    }

    /**
     */
    public int islandCount() {
        return getBufPtr().getInt(24);
    }

    /**
     */
    public void islandCount(int islandCount) {
        getBufPtr().setInt(24, islandCount);
    }

    /**
     */
    public int stackUsed() {
        return getBufPtr().getInt(28);
    }

    /**
     */
    public void stackUsed(int stackUsed) {
        getBufPtr().setInt(28, stackUsed);
    }

    /**
     */
    public int staticTreeHeight() {
        return getBufPtr().getInt(32);
    }

    /**
     */
    public void staticTreeHeight(int staticTreeHeight) {
        getBufPtr().setInt(32, staticTreeHeight);
    }

    /**
     */
    public int treeHeight() {
        return getBufPtr().getInt(36);
    }

    /**
     */
    public void treeHeight(int treeHeight) {
        getBufPtr().setInt(36, treeHeight);
    }

    /**
     */
    public int taskCount() {
        return getBufPtr().getInt(40);
    }

    /**
     */
    public void taskCount(int taskCount) {
        getBufPtr().setInt(40, taskCount);
    }

    /**
     */
    public SIntPointer colorCounts() {
        return new SIntPointer(getPointer() + (44), false, 24);
    }

    /**
     */
    public void colorCounts(SIntPointer toSetPtr) {
        toSetPtr.setPointer(getPointer() + (44), 96, this);
    }

    /**
     */
    public SIntPointer getColorCounts() {
        return new SIntPointer(getBufPtr().duplicate(44, 96), false, 24);
    }

    /**
     */
    public void getColorCounts(SIntPointer toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 44, 96);
    }

    /**
     */
    public void setColorCounts(SIntPointer toCopyFrom) {
        getBufPtr().copyFrom(44, toCopyFrom.getBufPtr(), 0, 96);
    }

    /**
     * Number of contacts touched by the collide pass (graph contacts + awake-set non-touching).
     */
    public int awakeContactCount() {
        return getBufPtr().getInt(140);
    }

    /**
     * Number of contacts touched by the collide pass (graph contacts + awake-set non-touching).
     */
    public void awakeContactCount(int awakeContactCount) {
        getBufPtr().setInt(140, awakeContactCount);
    }

    /**
     * Number of contacts recycled in the most recent step.
     */
    public int recycledContactCount() {
        return getBufPtr().getInt(144);
    }

    /**
     * Number of contacts recycled in the most recent step.
     */
    public void recycledContactCount(int recycledContactCount) {
        getBufPtr().setInt(144, recycledContactCount);
    }

    public static final class b2CountersPointer extends StackElementPointer<b2Counters> {

        public b2CountersPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2CountersPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2CountersPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2CountersPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2CountersPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2CountersPointer() {
            this(1, true);
        }

        public b2CountersPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2Counters createStackElement(long ptr, boolean freeOnGC) {
            return new b2Counters(ptr, freeOnGC);
        }
    }
}
