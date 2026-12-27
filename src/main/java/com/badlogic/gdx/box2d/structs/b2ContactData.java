// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;
import com.badlogic.gdx.box2d.structs.b2ContactId;
import com.badlogic.gdx.box2d.structs.b2ShapeId;
import com.badlogic.gdx.box2d.structs.b2Manifold;

/**
 * The contact data for two shapes. By convention the manifold normal points from shape A to shape
 * B.
 * @see b2Shape_GetContactData() and b2Body_GetContactData()
 * @ingroup contact
 */
public final class b2ContactData extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(29).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2ContactData(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2ContactData(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2ContactData() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2ContactData.b2ContactDataPointer asPointer() {
        return new b2ContactData.b2ContactDataPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2ContactData.b2ContactDataPointer ptr) {
        ptr.setPointer(this);
    }

    /**
     *  The contact id. You may hold onto this to track a contact across time steps. This id may
     * 	 become orphaned. Use b2Contact_IsValid before using it for other functions.
     */
    public b2ContactId contactId() {
        return new b2ContactId(getPointer(), false);
    }

    /**
     *  The contact id. You may hold onto this to track a contact across time steps. This id may
     * 	 become orphaned. Use b2Contact_IsValid before using it for other functions.
     */
    public void contactId(b2ContactId toSetPtr) {
        toSetPtr.setPointer(getPointer(), 12, this);
    }

    /**
     *  The contact id. You may hold onto this to track a contact across time steps. This id may
     * 	 become orphaned. Use b2Contact_IsValid before using it for other functions.
     */
    public b2ContactId getContactId() {
        return new b2ContactId(getBufPtr().duplicate(0, 12), true);
    }

    /**
     *  The contact id. You may hold onto this to track a contact across time steps. This id may
     * 	 become orphaned. Use b2Contact_IsValid before using it for other functions.
     */
    public void getContactId(b2ContactId toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 0, 12);
    }

    /**
     *  The contact id. You may hold onto this to track a contact across time steps. This id may
     * 	 become orphaned. Use b2Contact_IsValid before using it for other functions.
     */
    public void setContactId(b2ContactId toCopyFrom) {
        getBufPtr().copyFrom(0, toCopyFrom.getBufPtr(), 0, 12);
    }

    /**
     * The first shape id.
     */
    public b2ShapeId shapeIdA() {
        return new b2ShapeId(getPointer() + (12), false);
    }

    /**
     * The first shape id.
     */
    public void shapeIdA(b2ShapeId toSetPtr) {
        toSetPtr.setPointer(getPointer() + (12), 8, this);
    }

    /**
     * The first shape id.
     */
    public b2ShapeId getShapeIdA() {
        return new b2ShapeId(getBufPtr().duplicate(12, 8), true);
    }

    /**
     * The first shape id.
     */
    public void getShapeIdA(b2ShapeId toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 12, 8);
    }

    /**
     * The first shape id.
     */
    public void setShapeIdA(b2ShapeId toCopyFrom) {
        getBufPtr().copyFrom(12, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * The second shape id.
     */
    public b2ShapeId shapeIdB() {
        return new b2ShapeId(getPointer() + (20), false);
    }

    /**
     * The second shape id.
     */
    public void shapeIdB(b2ShapeId toSetPtr) {
        toSetPtr.setPointer(getPointer() + (20), 8, this);
    }

    /**
     * The second shape id.
     */
    public b2ShapeId getShapeIdB() {
        return new b2ShapeId(getBufPtr().duplicate(20, 8), true);
    }

    /**
     * The second shape id.
     */
    public void getShapeIdB(b2ShapeId toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 20, 8);
    }

    /**
     * The second shape id.
     */
    public void setShapeIdB(b2ShapeId toCopyFrom) {
        getBufPtr().copyFrom(20, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * The manifold copied from the contact.
     */
    public b2Manifold manifold() {
        return new b2Manifold(getPointer() + (28), false);
    }

    /**
     * The manifold copied from the contact.
     */
    public void manifold(b2Manifold toSetPtr) {
        toSetPtr.setPointer(getPointer() + (28), 104, this);
    }

    /**
     * The manifold copied from the contact.
     */
    public b2Manifold getManifold() {
        return new b2Manifold(getBufPtr().duplicate(28, 104), true);
    }

    /**
     * The manifold copied from the contact.
     */
    public void getManifold(b2Manifold toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 28, 104);
    }

    /**
     * The manifold copied from the contact.
     */
    public void setManifold(b2Manifold toCopyFrom) {
        getBufPtr().copyFrom(28, toCopyFrom.getBufPtr(), 0, 104);
    }

    public static final class b2ContactDataPointer extends StackElementPointer<b2ContactData> {

        public b2ContactDataPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2ContactDataPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2ContactDataPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2ContactDataPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2ContactDataPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2ContactDataPointer() {
            this(1, true);
        }

        public b2ContactDataPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2ContactData createStackElement(long ptr, boolean freeOnGC) {
            return new b2ContactData(ptr, freeOnGC);
        }
    }
}
