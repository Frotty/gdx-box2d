// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;
import com.badlogic.gdx.jnigen.runtime.closure.ClosureObject;
import com.badlogic.gdx.box2d.structs.b2AABB;
import com.badlogic.gdx.jnigen.runtime.closure.Closure;
import com.badlogic.gdx.box2d.Box2d_Internal.b2DebugDraw_Internal.DrawPolygonFcn_Internal;
import com.badlogic.gdx.box2d.structs.b2Transform;
import com.badlogic.gdx.box2d.structs.b2Vec2;
import com.badlogic.gdx.box2d.enums.b2HexColor;
import com.badlogic.gdx.box2d.Box2d_Internal.b2DebugDraw_Internal.DrawSolidPolygonFcn_Internal;
import com.badlogic.gdx.box2d.Box2d_Internal.b2DebugDraw_Internal.DrawCircleFcn_Internal;
import com.badlogic.gdx.box2d.Box2d_Internal.b2DebugDraw_Internal.DrawSolidCircleFcn_Internal;
import com.badlogic.gdx.box2d.Box2d_Internal.b2DebugDraw_Internal.DrawSolidCapsuleFcn_Internal;
import com.badlogic.gdx.box2d.Box2d_Internal.b2DebugDraw_Internal.DrawLineFcn_Internal;
import com.badlogic.gdx.box2d.Box2d_Internal.b2DebugDraw_Internal.DrawTransformFcn_Internal;
import com.badlogic.gdx.box2d.Box2d_Internal.b2DebugDraw_Internal.DrawPointFcn_Internal;
import com.badlogic.gdx.box2d.Box2d_Internal.b2DebugDraw_Internal.DrawStringFcn_Internal;
import com.badlogic.gdx.jnigen.runtime.pointer.integer.BytePointer;
import com.badlogic.gdx.box2d.Box2d_Internal.b2DebugDraw_Internal.DrawBoundsFcn_Internal;

/**
 * This struct holds callbacks you can implement to draw a Box2D world. Callbacks receive world
 * coordinates. In large world mode the translation is double precision so it stays accurate far
 * from the origin. Shift into your own camera frame inside the callbacks. Initialize with
 * b2DefaultDebugDraw.
 * @ingroup debug
 */
public final class b2DebugDraw extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(36).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2DebugDraw(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2DebugDraw(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2DebugDraw() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2DebugDraw.b2DebugDrawPointer asPointer() {
        return new b2DebugDraw.b2DebugDrawPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2DebugDraw.b2DebugDrawPointer ptr) {
        ptr.setPointer(this);
    }

    /**
     * Draw a closed polygon provided in CCW order.
     */
    public ClosureObject<DrawPolygonFcn> DrawPolygonFcn() {
        return CHandler.getClosureObject(getBufPtr().getNativePointer(0), DrawPolygonFcn_Internal::DrawPolygonFcn_downcall);
    }

    /**
     * Draw a closed polygon provided in CCW order.
     */
    public void DrawPolygonFcn(ClosureObject<DrawPolygonFcn> DrawPolygonFcn) {
        getBufPtr().setNativePointer(0, DrawPolygonFcn.getPointer());
    }

    /**
     * Draw a solid closed polygon provided in CCW order.
     */
    public ClosureObject<DrawSolidPolygonFcn> DrawSolidPolygonFcn() {
        return CHandler.getClosureObject(getBufPtr().getNativePointer(CHandler.IS_64_BIT ? 8 : 4), DrawSolidPolygonFcn_Internal::DrawSolidPolygonFcn_downcall);
    }

    /**
     * Draw a solid closed polygon provided in CCW order.
     */
    public void DrawSolidPolygonFcn(ClosureObject<DrawSolidPolygonFcn> DrawSolidPolygonFcn) {
        getBufPtr().setNativePointer(CHandler.IS_64_BIT ? 8 : 4, DrawSolidPolygonFcn.getPointer());
    }

    /**
     * Draw a circle.
     */
    public ClosureObject<DrawCircleFcn> DrawCircleFcn() {
        return CHandler.getClosureObject(getBufPtr().getNativePointer(CHandler.IS_64_BIT ? 16 : 8), DrawCircleFcn_Internal::DrawCircleFcn_downcall);
    }

    /**
     * Draw a circle.
     */
    public void DrawCircleFcn(ClosureObject<DrawCircleFcn> DrawCircleFcn) {
        getBufPtr().setNativePointer(CHandler.IS_64_BIT ? 16 : 8, DrawCircleFcn.getPointer());
    }

    /**
     * Draw a solid circle.
     */
    public ClosureObject<DrawSolidCircleFcn> DrawSolidCircleFcn() {
        return CHandler.getClosureObject(getBufPtr().getNativePointer(CHandler.IS_64_BIT ? 24 : 12), DrawSolidCircleFcn_Internal::DrawSolidCircleFcn_downcall);
    }

    /**
     * Draw a solid circle.
     */
    public void DrawSolidCircleFcn(ClosureObject<DrawSolidCircleFcn> DrawSolidCircleFcn) {
        getBufPtr().setNativePointer(CHandler.IS_64_BIT ? 24 : 12, DrawSolidCircleFcn.getPointer());
    }

    /**
     * Draw a solid capsule.
     */
    public ClosureObject<DrawSolidCapsuleFcn> DrawSolidCapsuleFcn() {
        return CHandler.getClosureObject(getBufPtr().getNativePointer(CHandler.IS_64_BIT ? 32 : 16), DrawSolidCapsuleFcn_Internal::DrawSolidCapsuleFcn_downcall);
    }

    /**
     * Draw a solid capsule.
     */
    public void DrawSolidCapsuleFcn(ClosureObject<DrawSolidCapsuleFcn> DrawSolidCapsuleFcn) {
        getBufPtr().setNativePointer(CHandler.IS_64_BIT ? 32 : 16, DrawSolidCapsuleFcn.getPointer());
    }

    /**
     * Draw a line segment.
     */
    public ClosureObject<DrawLineFcn> DrawLineFcn() {
        return CHandler.getClosureObject(getBufPtr().getNativePointer(CHandler.IS_64_BIT ? 40 : 20), DrawLineFcn_Internal::DrawLineFcn_downcall);
    }

    /**
     * Draw a line segment.
     */
    public void DrawLineFcn(ClosureObject<DrawLineFcn> DrawLineFcn) {
        getBufPtr().setNativePointer(CHandler.IS_64_BIT ? 40 : 20, DrawLineFcn.getPointer());
    }

    /**
     * Draw a transform. Choose your own length scale.
     */
    public ClosureObject<DrawTransformFcn> DrawTransformFcn() {
        return CHandler.getClosureObject(getBufPtr().getNativePointer(CHandler.IS_64_BIT ? 48 : 24), DrawTransformFcn_Internal::DrawTransformFcn_downcall);
    }

    /**
     * Draw a transform. Choose your own length scale.
     */
    public void DrawTransformFcn(ClosureObject<DrawTransformFcn> DrawTransformFcn) {
        getBufPtr().setNativePointer(CHandler.IS_64_BIT ? 48 : 24, DrawTransformFcn.getPointer());
    }

    /**
     * Draw a point.
     */
    public ClosureObject<DrawPointFcn> DrawPointFcn() {
        return CHandler.getClosureObject(getBufPtr().getNativePointer(CHandler.IS_64_BIT ? 56 : 28), DrawPointFcn_Internal::DrawPointFcn_downcall);
    }

    /**
     * Draw a point.
     */
    public void DrawPointFcn(ClosureObject<DrawPointFcn> DrawPointFcn) {
        getBufPtr().setNativePointer(CHandler.IS_64_BIT ? 56 : 28, DrawPointFcn.getPointer());
    }

    /**
     * Draw a string in world space
     */
    public ClosureObject<DrawStringFcn> DrawStringFcn() {
        return CHandler.getClosureObject(getBufPtr().getNativePointer(CHandler.IS_64_BIT ? 64 : 32), DrawStringFcn_Internal::DrawStringFcn_downcall);
    }

    /**
     * Draw a string in world space
     */
    public void DrawStringFcn(ClosureObject<DrawStringFcn> DrawStringFcn) {
        getBufPtr().setNativePointer(CHandler.IS_64_BIT ? 64 : 32, DrawStringFcn.getPointer());
    }

    /**
     *  Draw a bounding box. With double precision enabled, the single precision bounding box gets
     * 	 increasing padding when moving far from the origin.
     */
    public ClosureObject<DrawBoundsFcn> DrawBoundsFcn() {
        return CHandler.getClosureObject(getBufPtr().getNativePointer(CHandler.IS_64_BIT ? 72 : 36), DrawBoundsFcn_Internal::DrawBoundsFcn_downcall);
    }

    /**
     *  Draw a bounding box. With double precision enabled, the single precision bounding box gets
     * 	 increasing padding when moving far from the origin.
     */
    public void DrawBoundsFcn(ClosureObject<DrawBoundsFcn> DrawBoundsFcn) {
        getBufPtr().setNativePointer(CHandler.IS_64_BIT ? 72 : 36, DrawBoundsFcn.getPointer());
    }

    /**
     * World bounds used for debug draw. An empty box draws nothing.
     */
    public b2AABB drawingBounds() {
        return new b2AABB(getPointer() + (CHandler.IS_64_BIT ? 80 : 40), false);
    }

    /**
     * World bounds used for debug draw. An empty box draws nothing.
     */
    public void drawingBounds(b2AABB toSetPtr) {
        toSetPtr.setPointer(getPointer() + (CHandler.IS_64_BIT ? 80 : 40), 16, this);
    }

    /**
     * World bounds used for debug draw. An empty box draws nothing.
     */
    public b2AABB getDrawingBounds() {
        return new b2AABB(getBufPtr().duplicate(CHandler.IS_64_BIT ? 80 : 40, 16), true);
    }

    /**
     * World bounds used for debug draw. An empty box draws nothing.
     */
    public void getDrawingBounds(b2AABB toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), CHandler.IS_64_BIT ? 80 : 40, 16);
    }

    /**
     * World bounds used for debug draw. An empty box draws nothing.
     */
    public void setDrawingBounds(b2AABB toCopyFrom) {
        getBufPtr().copyFrom(CHandler.IS_64_BIT ? 80 : 40, toCopyFrom.getBufPtr(), 0, 16);
    }

    /**
     * Scale to use when drawing forces
     */
    public float forceScale() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 96 : 56);
    }

    /**
     * Scale to use when drawing forces
     */
    public void forceScale(float forceScale) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 96 : 56, forceScale);
    }

    /**
     * Global scaling for joint drawing
     */
    public float jointScale() {
        return getBufPtr().getFloat(CHandler.IS_64_BIT ? 100 : 60);
    }

    /**
     * Global scaling for joint drawing
     */
    public void jointScale(float jointScale) {
        getBufPtr().setFloat(CHandler.IS_64_BIT ? 100 : 60, jointScale);
    }

    /**
     * Option to draw contact points
     */
    public boolean drawContacts() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 104 : 64);
    }

    /**
     * Option to draw contact points
     */
    public void drawContacts(boolean drawContacts) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 104 : 64, drawContacts);
    }

    /**
     * Draw anchor A for contact points (instead of anchorB)
     */
    public boolean drawAnchorA() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 105 : 65);
    }

    /**
     * Draw anchor A for contact points (instead of anchorB)
     */
    public void drawAnchorA(boolean drawAnchorA) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 105 : 65, drawAnchorA);
    }

    /**
     * Option to draw shapes
     */
    public boolean drawShapes() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 106 : 66);
    }

    /**
     * Option to draw shapes
     */
    public void drawShapes(boolean drawShapes) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 106 : 66, drawShapes);
    }

    /**
     * Option to draw chain shape normals
     */
    public boolean drawChainNormals() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 107 : 67);
    }

    /**
     * Option to draw chain shape normals
     */
    public void drawChainNormals(boolean drawChainNormals) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 107 : 67, drawChainNormals);
    }

    /**
     * Option to draw joints
     */
    public boolean drawJoints() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 108 : 68);
    }

    /**
     * Option to draw joints
     */
    public void drawJoints(boolean drawJoints) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 108 : 68, drawJoints);
    }

    /**
     * Option to draw additional information for joints
     */
    public boolean drawJointExtras() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 109 : 69);
    }

    /**
     * Option to draw additional information for joints
     */
    public void drawJointExtras(boolean drawJointExtras) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 109 : 69, drawJointExtras);
    }

    /**
     * Option to draw the bounding boxes for shapes
     */
    public boolean drawBounds() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 110 : 70);
    }

    /**
     * Option to draw the bounding boxes for shapes
     */
    public void drawBounds(boolean drawBounds) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 110 : 70, drawBounds);
    }

    /**
     * Option to draw the mass and center of mass of dynamic bodies
     */
    public boolean drawMass() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 111 : 71);
    }

    /**
     * Option to draw the mass and center of mass of dynamic bodies
     */
    public void drawMass(boolean drawMass) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 111 : 71, drawMass);
    }

    /**
     * Option to draw body names
     */
    public boolean drawBodyNames() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 112 : 72);
    }

    /**
     * Option to draw body names
     */
    public void drawBodyNames(boolean drawBodyNames) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 112 : 72, drawBodyNames);
    }

    /**
     * Option to visualize the graph coloring used for contacts and joints
     */
    public boolean drawGraphColors() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 113 : 73);
    }

    /**
     * Option to visualize the graph coloring used for contacts and joints
     */
    public void drawGraphColors(boolean drawGraphColors) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 113 : 73, drawGraphColors);
    }

    /**
     * Option to draw contact feature ids
     */
    public boolean drawContactFeatures() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 114 : 74);
    }

    /**
     * Option to draw contact feature ids
     */
    public void drawContactFeatures(boolean drawContactFeatures) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 114 : 74, drawContactFeatures);
    }

    /**
     * Option to draw contact normals
     */
    public boolean drawContactNormals() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 115 : 75);
    }

    /**
     * Option to draw contact normals
     */
    public void drawContactNormals(boolean drawContactNormals) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 115 : 75, drawContactNormals);
    }

    /**
     * Option to draw contact normal forces
     */
    public boolean drawContactForces() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 116 : 76);
    }

    /**
     * Option to draw contact normal forces
     */
    public void drawContactForces(boolean drawContactForces) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 116 : 76, drawContactForces);
    }

    /**
     * Option to draw contact friction forces
     */
    public boolean drawFrictionForces() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 117 : 77);
    }

    /**
     * Option to draw contact friction forces
     */
    public void drawFrictionForces(boolean drawFrictionForces) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 117 : 77, drawFrictionForces);
    }

    /**
     * Option to draw islands as bounding boxes
     */
    public boolean drawIslands() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 118 : 78);
    }

    /**
     * Option to draw islands as bounding boxes
     */
    public void drawIslands(boolean drawIslands) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 118 : 78, drawIslands);
    }

    /**
     * User context that is passed as an argument to drawing callback functions
     */
    public VoidPointer context() {
        return new VoidPointer(getBufPtr().getNativePointer(CHandler.IS_64_BIT ? 120 : 80), false);
    }

    /**
     * User context that is passed as an argument to drawing callback functions
     */
    public void context(VoidPointer context) {
        getBufPtr().setNativePointer(CHandler.IS_64_BIT ? 120 : 80, context.getPointer());
    }

    public static final class b2DebugDrawPointer extends StackElementPointer<b2DebugDraw> {

        public b2DebugDrawPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2DebugDrawPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2DebugDrawPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2DebugDrawPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2DebugDrawPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2DebugDrawPointer() {
            this(1, true);
        }

        public b2DebugDrawPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2DebugDraw createStackElement(long ptr, boolean freeOnGC) {
            return new b2DebugDraw(ptr, freeOnGC);
        }
    }

    public interface DrawPolygonFcn extends Closure, DrawPolygonFcn_Internal {

        /**
         * Draw a closed polygon provided in CCW order.
         */
        void DrawPolygonFcn_call(b2Transform transform, b2Vec2.b2Vec2Pointer vertices, int vertexCount, b2HexColor color, VoidPointer context);
    }

    public interface DrawSolidPolygonFcn extends Closure, DrawSolidPolygonFcn_Internal {

        /**
         * Draw a solid closed polygon provided in CCW order.
         */
        void DrawSolidPolygonFcn_call(b2Transform transform, b2Vec2.b2Vec2Pointer vertices, int vertexCount, float radius, b2HexColor color, VoidPointer context);
    }

    public interface DrawCircleFcn extends Closure, DrawCircleFcn_Internal {

        /**
         * Draw a circle.
         */
        void DrawCircleFcn_call(b2Vec2 center, float radius, b2HexColor color, VoidPointer context);
    }

    public interface DrawSolidCircleFcn extends Closure, DrawSolidCircleFcn_Internal {

        /**
         * Draw a solid circle.
         */
        void DrawSolidCircleFcn_call(b2Transform transform, b2Vec2 center, float radius, b2HexColor color, VoidPointer context);
    }

    public interface DrawSolidCapsuleFcn extends Closure, DrawSolidCapsuleFcn_Internal {

        /**
         * Draw a solid capsule.
         */
        void DrawSolidCapsuleFcn_call(b2Vec2 p1, b2Vec2 p2, float radius, b2HexColor color, VoidPointer context);
    }

    public interface DrawLineFcn extends Closure, DrawLineFcn_Internal {

        /**
         * Draw a line segment.
         */
        void DrawLineFcn_call(b2Vec2 p1, b2Vec2 p2, b2HexColor color, VoidPointer context);
    }

    public interface DrawTransformFcn extends Closure, DrawTransformFcn_Internal {

        /**
         * Draw a transform. Choose your own length scale.
         */
        void DrawTransformFcn_call(b2Transform transform, VoidPointer context);
    }

    public interface DrawPointFcn extends Closure, DrawPointFcn_Internal {

        /**
         * Draw a point.
         */
        void DrawPointFcn_call(b2Vec2 p, float size, b2HexColor color, VoidPointer context);
    }

    public interface DrawStringFcn extends Closure, DrawStringFcn_Internal {

        /**
         * Draw a string in world space
         */
        void DrawStringFcn_call(b2Vec2 p, BytePointer s, b2HexColor color, VoidPointer context);
    }

    public interface DrawBoundsFcn extends Closure, DrawBoundsFcn_Internal {

        /**
         *  Draw a bounding box. With double precision enabled, the single precision bounding box gets
         * 	 increasing padding when moving far from the origin.
         */
        void DrawBoundsFcn_call(b2AABB aabb, b2HexColor color, VoidPointer context);
    }
}
