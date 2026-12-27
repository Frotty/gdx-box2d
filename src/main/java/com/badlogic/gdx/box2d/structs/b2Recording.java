// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;

public final class b2Recording extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(68).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2Recording(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2Recording(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2Recording() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2Recording.b2RecordingPointer asPointer() {
        return new b2Recording.b2RecordingPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2Recording.b2RecordingPointer ptr) {
        ptr.setPointer(this);
    }

    public static final class b2RecordingPointer extends StackElementPointer<b2Recording> {

        public b2RecordingPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2RecordingPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2RecordingPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2RecordingPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2RecordingPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2RecordingPointer() {
            this(1, true);
        }

        public b2RecordingPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2Recording createStackElement(long ptr, boolean freeOnGC) {
            return new b2Recording(ptr, freeOnGC);
        }
    }
}
