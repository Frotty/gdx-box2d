// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;

public final class b2Replay extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(69).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2Replay(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2Replay(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2Replay() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2Replay.b2ReplayPointer asPointer() {
        return new b2Replay.b2ReplayPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2Replay.b2ReplayPointer ptr) {
        ptr.setPointer(this);
    }

    public static final class b2ReplayPointer extends StackElementPointer<b2Replay> {

        public b2ReplayPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2ReplayPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2ReplayPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2ReplayPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2ReplayPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2ReplayPointer() {
            this(1, true);
        }

        public b2ReplayPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2Replay createStackElement(long ptr, boolean freeOnGC) {
            return new b2Replay(ptr, freeOnGC);
        }
    }
}
