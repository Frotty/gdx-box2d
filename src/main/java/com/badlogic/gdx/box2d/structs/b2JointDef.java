// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;
import com.badlogic.gdx.box2d.structs.b2BodyId;
import com.badlogic.gdx.box2d.structs.b2Transform;

/**
 * Base joint definition used by all joint types. The local frames are measured from the body's
 * origin rather than the center of mass because:
 * 1. you might not know where the center of mass will be.
 * 2. if you add/remove shapes from a body and recompute the mass, the joints will be broken.
 * @ingroup joint
 */
public final class b2JointDef extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(45).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2JointDef(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2JointDef(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2JointDef() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2JointDef.b2JointDefPointer asPointer() {
        return new b2JointDef.b2JointDefPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2JointDef.b2JointDefPointer ptr) {
        ptr.setPointer(this);
    }

    /**
     * User data pointer
     */
    public VoidPointer userData() {
        return new VoidPointer(getBufPtr().getNativePointer(0), false);
    }

    /**
     * User data pointer
     */
    public void userData(VoidPointer userData) {
        getBufPtr().setNativePointer(0, userData.getPointer());
    }

    /**
     * The first attached body
     */
    public b2BodyId bodyIdA() {
        return new b2BodyId(getPointer() + (CHandler.IS_64_BIT ? 8 : 4), false);
    }

    /**
     * The first attached body
     */
    public void bodyIdA(b2BodyId toSetPtr) {
        toSetPtr.setPointer(getPointer() + (CHandler.IS_64_BIT ? 8 : 4), 8, this);
    }

    /**
     * The first attached body
     */
    public b2BodyId getBodyIdA() {
        return new b2BodyId(getBufPtr().duplicate(CHandler.IS_64_BIT ? 8 : 4, 8), true);
    }

    /**
     * The first attached body
     */
    public void getBodyIdA(b2BodyId toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), CHandler.IS_64_BIT ? 8 : 4, 8);
    }

    /**
     * The first attached body
     */
    public void setBodyIdA(b2BodyId toCopyFrom) {
        getBufPtr().copyFrom(CHandler.IS_64_BIT ? 8 : 4, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * The second attached body
     */
    public b2BodyId bodyIdB() {
        return new b2BodyId(getPointer() + (CHandler.IS_64_BIT ? 16 : 12), false);
    }

    /**
     * The second attached body
     */
    public void bodyIdB(b2BodyId toSetPtr) {
        toSetPtr.setPointer(getPointer() + (CHandler.IS_64_BIT ? 16 : 12), 8, this);
    }

    /**
     * The second attached body
     */
    public b2BodyId getBodyIdB() {
        return new b2BodyId(getBufPtr().duplicate(CHandler.IS_64_BIT ? 16 : 12, 8), true);
    }

    /**
     * The second attached body
     */
    public void getBodyIdB(b2BodyId toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), CHandler.IS_64_BIT ? 16 : 12, 8);
    }

    /**
     * The second attached body
     */
    public void setBodyIdB(b2BodyId toCopyFrom) {
        getBufPtr().copyFrom(CHandler.IS_64_BIT ? 16 : 12, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * The first local joint frame
     */
    public b2Transform localFrameA() {
        return new b2Transform(getPointer() + (CHandler.IS_64_BIT ? 24 : 20), false);
    }

    /**
     * The first local joint frame
     */
    public void localFrameA(b2Transform toSetPtr) {
        toSetPtr.setPointer(getPointer() + (CHandler.IS_64_BIT ? 24 : 20), 16, this);
    }

    /**
     * The first local joint frame
     */
    public b2Transform getLocalFrameA() {
        return new b2Transform(getBufPtr().duplicate(CHandler.IS_64_BIT ? 24 : 20, 16), true);
    }

    /**
     * The first local joint frame
     */
    public void getLocalFrameA(b2Transform toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), CHandler.IS_64_BIT ? 24 : 20, 16);
    }

    /**
     * The first local joint frame
     */
    public void setLocalFrameA(b2Transform toCopyFrom) {
        getBufPtr().copyFrom(CHandler.IS_64_BIT ? 24 : 20, toCopyFrom.getBufPtr(), 0, 16);
    }

    /**
     * The second local joint frame
     */
    public b2Transform localFrameB() {
        return new b2Transform(getPointer() + (CHandler.IS_64_BIT ? 40 : 36), false);
    }

    /**
     * The second local joint frame
     */
    public void localFrameB(b2Transform toSetPtr) {
        toSetPtr.setPointer(getPointer() + (CHandler.IS_64_BIT ? 40 : 36), 16, this);
    }

    /**
     * The second local joint frame
     */
    public b2Transform getLocalFrameB() {
        return new b2Transform(getBufPtr().duplicate(CHandler.IS_64_BIT ? 40 : 36, 16), true);
    }

    /**
     * The second local joint frame
     */
    public void getLocalFrameB(b2Transform toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), CHandler.IS_64_BIT ? 40 : 36, 16);
    }

    /**
     * The second local joint frame
     */
    public void setLocalFrameB(b2Transform toCopyFrom) {
        getBufPtr().copyFrom(CHandler.IS_64_BIT ? 40 : 36, toCopyFrom.getBufPtr(), 0, 16);
    }

    /**
     * Force threshold for joint events
     */
    public float forceThreshold() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 56 : 52);
    }

    /**
     * Force threshold for joint events
     */
    public void forceThreshold(float forceThreshold) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 56 : 52, forceThreshold);
    }

    /**
     * Torque threshold for joint events
     */
    public float torqueThreshold() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 60 : 56);
    }

    /**
     * Torque threshold for joint events
     */
    public void torqueThreshold(float torqueThreshold) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 60 : 56, torqueThreshold);
    }

    /**
     * Constraint hertz (advanced feature)
     */
    public float constraintHertz() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 64 : 60);
    }

    /**
     * Constraint hertz (advanced feature)
     */
    public void constraintHertz(float constraintHertz) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 64 : 60, constraintHertz);
    }

    /**
     * Constraint damping ratio (advanced feature)
     */
    public float constraintDampingRatio() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 68 : 64);
    }

    /**
     * Constraint damping ratio (advanced feature)
     */
    public void constraintDampingRatio(float constraintDampingRatio) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 68 : 64, constraintDampingRatio);
    }

    /**
     * Debug draw scale
     */
    public float drawScale() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 72 : 68);
    }

    /**
     * Debug draw scale
     */
    public void drawScale(float drawScale) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 72 : 68, drawScale);
    }

    /**
     * Set this flag to true if the attached bodies should collide
     */
    public boolean collideConnected() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 76 : 72);
    }

    /**
     * Set this flag to true if the attached bodies should collide
     */
    public void collideConnected(boolean collideConnected) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 76 : 72, collideConnected);
    }

    public static final class b2JointDefPointer extends StackElementPointer<b2JointDef> {

        public b2JointDefPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2JointDefPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2JointDefPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2JointDefPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2JointDefPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2JointDefPointer() {
            this(1, true);
        }

        public b2JointDefPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2JointDef createStackElement(long ptr, boolean freeOnGC) {
            return new b2JointDef(ptr, freeOnGC);
        }
    }
}
