// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;

/**
 * Contact id references a contact instance. This should be treated as an opaque handle.
 */
public final class b2ContactId extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(33).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2ContactId(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2ContactId(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2ContactId() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2ContactId.b2ContactIdPointer asPointer() {
        return new b2ContactId.b2ContactIdPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2ContactId.b2ContactIdPointer ptr) {
        ptr.setPointer(this);
    }

    public int index1() {
        return getBufPtr().getInt(0);
    }

    public void index1(int index1) {
        getBufPtr().setInt(0, index1);
    }

    public char world0() {
        return getBufPtr().getChar(4);
    }

    public void world0(char world0) {
        getBufPtr().setChar(4, world0);
    }

    public short padding() {
        return getBufPtr().getShort(6);
    }

    public void padding(short padding) {
        getBufPtr().setShort(6, padding);
    }

    public long generation() {
        return getBufPtr().getUInt(8);
    }

    public void generation(long generation) {
        getBufPtr().setUInt(8, generation);
    }

    public static final class b2ContactIdPointer extends StackElementPointer<b2ContactId> {

        public b2ContactIdPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2ContactIdPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2ContactIdPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2ContactIdPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2ContactIdPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2ContactIdPointer() {
            this(1, true);
        }

        public b2ContactIdPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2ContactId createStackElement(long ptr, boolean freeOnGC) {
            return new b2ContactId(ptr, freeOnGC);
        }
    }
}
