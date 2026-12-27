// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.enums;

import com.badlogic.gdx.jnigen.runtime.pointer.EnumPointer;
import com.badlogic.gdx.jnigen.runtime.c.CEnum;
import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;

/**
 * The kind of a recorded spatial query, matching the public query and cast functions.
 * @ingroup replay
 */
public enum b2ReplayQueryType implements CEnum {

    b2_replayQueryOverlapAABB(0),
    b2_replayQueryOverlapShape(1),
    b2_replayQueryCastRay(2),
    b2_replayQueryCastShape(3),
    b2_replayQueryCollideMover(4),
    b2_replayQueryCastRayClosest(5),
    b2_replayQueryCastMover(6);

    private static final int __size = 4;

    private final int index;

    b2ReplayQueryType(int index) {
        this.index = index;
    }

    public int getIndex() {
        return index;
    }

    public int getSize() {
        return __size;
    }

    public static b2ReplayQueryType getByIndex(int index) {
        switch(index) {
            case 0:
                return b2_replayQueryOverlapAABB;
            case 1:
                return b2_replayQueryOverlapShape;
            case 2:
                return b2_replayQueryCastRay;
            case 3:
                return b2_replayQueryCastShape;
            case 4:
                return b2_replayQueryCollideMover;
            case 5:
                return b2_replayQueryCastRayClosest;
            case 6:
                return b2_replayQueryCastMover;
            default:
                throw new IllegalArgumentException("Index " + index + " does not exist.");
        }
    }

    public static final class b2ReplayQueryTypePointer extends EnumPointer<b2ReplayQueryType> {

        public b2ReplayQueryTypePointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2ReplayQueryTypePointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2ReplayQueryTypePointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2ReplayQueryTypePointer() {
            this(1, true);
        }

        public b2ReplayQueryTypePointer(int count, boolean freeOnGC) {
            super(count * __size, freeOnGC);
        }

        public b2ReplayQueryType getEnumValue(int index) {
            return getByIndex((int) getBufPtr().getUInt(index * __size));
        }

        public void setEnumValue(b2ReplayQueryType value, int index) {
            getBufPtr().setUInt(index * __size, value.getIndex());
        }
    }
}
