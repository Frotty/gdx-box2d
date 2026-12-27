// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;
import com.badlogic.gdx.box2d.structs.b2JointEvent;

/**
 * Joint events are buffered in the world and are available as event arrays after the time step is
 * complete. Note: this data becomes invalid if joints are destroyed
 */
public final class b2JointEvents extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(47).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2JointEvents(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2JointEvents(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2JointEvents() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2JointEvents.b2JointEventsPointer asPointer() {
        return new b2JointEvents.b2JointEventsPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2JointEvents.b2JointEventsPointer ptr) {
        ptr.setPointer(this);
    }

    /**
     * Array of events
     */
    public b2JointEvent.b2JointEventPointer jointEvents() {
        return new b2JointEvent.b2JointEventPointer(getBufPtr().getNativePointer(0), false);
    }

    /**
     * Array of events
     */
    public void jointEvents(b2JointEvent.b2JointEventPointer jointEvents) {
        getBufPtr().setNativePointer(0, jointEvents.getPointer());
    }

    /**
     * Number of events
     */
    public int count() {
        return getBufPtr().getInt(CHandler.IS_64_BIT ? 8 : 4);
    }

    /**
     * Number of events
     */
    public void count(int count) {
        getBufPtr().setInt(CHandler.IS_64_BIT ? 8 : 4, count);
    }

    public static final class b2JointEventsPointer extends StackElementPointer<b2JointEvents> {

        public b2JointEventsPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2JointEventsPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2JointEventsPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2JointEventsPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2JointEventsPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2JointEventsPointer() {
            this(1, true);
        }

        public b2JointEventsPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2JointEvents createStackElement(long ptr, boolean freeOnGC) {
            return new b2JointEvents(ptr, freeOnGC);
        }
    }
}
