// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d;

import com.badlogic.gdx.jnigen.runtime.c.CTypeInfo;
import com.badlogic.gdx.jnigen.runtime.closure.Closure;
import com.badlogic.gdx.jnigen.runtime.mem.BufferPtr;
import com.badlogic.gdx.jnigen.runtime.closure.PointingPoolManager;
import com.badlogic.gdx.box2d.structs.b2DebugDraw.DrawPolygonFcn;
import com.badlogic.gdx.jnigen.runtime.closure.ClosureEncoder;
import com.badlogic.gdx.jnigen.runtime.closure.CClosureObject;
import com.badlogic.gdx.box2d.structs.b2Transform;
import com.badlogic.gdx.box2d.structs.b2Vec2;
import com.badlogic.gdx.box2d.enums.b2HexColor;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.structs.b2DebugDraw.DrawSolidPolygonFcn;
import com.badlogic.gdx.box2d.structs.b2DebugDraw.DrawCircleFcn;
import com.badlogic.gdx.box2d.structs.b2DebugDraw.DrawSolidCircleFcn;
import com.badlogic.gdx.box2d.structs.b2DebugDraw.DrawSolidCapsuleFcn;
import com.badlogic.gdx.box2d.structs.b2DebugDraw.DrawLineFcn;
import com.badlogic.gdx.box2d.structs.b2DebugDraw.DrawTransformFcn;
import com.badlogic.gdx.box2d.structs.b2DebugDraw.DrawPointFcn;
import com.badlogic.gdx.box2d.structs.b2DebugDraw.DrawStringFcn;
import com.badlogic.gdx.jnigen.runtime.pointer.integer.BytePointer;
import com.badlogic.gdx.box2d.structs.b2DebugDraw.DrawBoundsFcn;
import com.badlogic.gdx.box2d.structs.b2AABB;
import com.badlogic.gdx.box2d.Box2d.b2TreeQueryCallbackFcn;
import com.badlogic.gdx.box2d.Box2d.b2PreContinuousCallbackFcn;
import com.badlogic.gdx.box2d.structs.b2ShapeId;
import com.badlogic.gdx.box2d.Box2d.b2RestitutionCallbackFcn;
import com.badlogic.gdx.box2d.Box2d.b2AllocCallbackFcn;
import com.badlogic.gdx.box2d.Box2d.b2FrictionCallbackFcn;
import com.badlogic.gdx.box2d.Box2d.b2FinishTaskCallbackFcn;
import com.badlogic.gdx.box2d.Box2d.b2AssertCallbackFcn;
import com.badlogic.gdx.box2d.Box2d.b2LogCallbackFcn;
import com.badlogic.gdx.box2d.Box2d.b2TaskCallbackFcn;
import com.badlogic.gdx.box2d.Box2d.b2TreeBoxCastCallbackFcn;
import com.badlogic.gdx.box2d.structs.b2BoxCastInput;
import com.badlogic.gdx.box2d.Box2d.b2PlaneResultCallbackFcn;
import com.badlogic.gdx.box2d.structs.b2PlaneResult;
import com.badlogic.gdx.box2d.Box2d.b2PreSolveCallbackFcn;
import com.badlogic.gdx.box2d.structs.b2Manifold;
import com.badlogic.gdx.box2d.Box2d.b2FreeCallbackFcn;
import com.badlogic.gdx.box2d.Box2d.b2EnqueueTaskCallbackFcn;
import com.badlogic.gdx.jnigen.runtime.closure.ClosureObject;
import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.box2d.Box2d_Internal.b2TaskCallbackFcn_Internal;
import com.badlogic.gdx.box2d.Box2d.b2CustomFilterCallbackFcn;
import com.badlogic.gdx.box2d.Box2d.b2TreeRayCastCallbackFcn;
import com.badlogic.gdx.box2d.structs.b2RayCastInput;
import com.badlogic.gdx.box2d.Box2d.b2OverlapResultCallbackFcn;
import com.badlogic.gdx.box2d.Box2d.b2CastResultCallbackFcn;

public final class Box2d_Internal {

    public final static class b2Sweep_Internal {
    }

    public final static class b2SensorEndTouchEvent_Internal {
    }

    public final static class b2ContactEndTouchEvent_Internal {
    }

    public final static class b2Segment_Internal {
    }

    public final static class b2JointId_Internal {
    }

    public final static class b2ChainSegment_Internal {
    }

    public final static class b2PlaneSolverResult_Internal {
    }

    public final static class b2MotorJointDef_Internal {
    }

    public final static class b2Profile_Internal {
    }

    public final static class b2Counters_Internal {
    }

    public final static class b2SensorEvents_Internal {
    }

    public final static class b2RayResult_Internal {
    }

    public final static class b2CastOutput_Internal {
    }

    public final static class b2ContactBeginTouchEvent_Internal {
    }

    public final static class b2DynamicTree_Internal {
    }

    public final static class b2ReplayQueryInfo_Internal {
    }

    public final static class b2LocalManifoldPoint_Internal {
    }

    public final static class b2FilterJointDef_Internal {
    }

    public final static class b2WheelJointDef_Internal {
    }

    public final static class b2ContactData_Internal {
    }

    public final static class b2SegmentDistanceResult_Internal {
    }

    public final static class b2BodyId_Internal {
    }

    public final static class b2WeldJointDef_Internal {
    }

    public final static class b2JointDef_Internal {
    }

    public final static class b2Manifold_Internal {
    }

    public final static class b2Capacity_Internal {
    }

    public final static class b2Plane_Internal {
    }

    public final static class b2ShapeCastInput_Internal {
    }

    public final static class b2MotionLocks_Internal {
    }

    public final static class b2SurfaceMaterial_Internal {
    }

    public final static class b2RevoluteJointDef_Internal {
    }

    public final static class b2Capsule_Internal {
    }

    public final static class b2Transform_Internal {
    }

    public final static class b2PogoJointDef_Internal {
    }

    public final static class b2LocalManifold_Internal {
    }

    public final static class b2CollisionPlane_Internal {
    }

    public final static class b2Mat22_Internal {
    }

    public final static class b2Filter_Internal {
    }

    public final static class b2JointEvent_Internal {
    }

    public final static class b2MoverJointDef_Internal {
    }

    public final static class b2ShapeProxy_Internal {
    }

    public final static class b2ShapeDef_Internal {
    }

    public final static class b2ShapeId_Internal {
    }

    public final static class b2Polygon_Internal {
    }

    public final static class b2WorldDef_Internal {
    }

    public final static class b2BoxCastInput_Internal {
    }

    public final static class b2ManifoldPoint_Internal {
    }

    public final static class b2ChainDef_Internal {
    }

    public final static class b2ContactEvents_Internal {
    }

    public final static class b2BodyMoveEvent_Internal {
    }

    public final static class b2MassData_Internal {
    }

    public final static class b2SimplexVertex_Internal {
    }

    public final static class b2Replay_Internal {
    }

    public final static class b2TOIOutput_Internal {
    }

    public final static class b2ReplayInfo_Internal {
    }

    public final static class b2Recording_Internal {
    }

    public final static class b2CosSin_Internal {
    }

    public final static class b2WorldId_Internal {
    }

    public final static class b2PrismaticJointDef_Internal {
    }

    public final static class b2Rot_Internal {
    }

    public final static class b2SimplexCache_Internal {
    }

    public final static class b2SensorBeginTouchEvent_Internal {
    }

    public final static class b2Hull_Internal {
    }

    public final static class b2ChainId_Internal {
    }

    public final static class b2RayCastInput_Internal {
    }

    public final static class b2DistanceOutput_Internal {
    }

    public final static class b2TreeStats_Internal {
    }

    public final static class b2Simplex_Internal {
    }

    public final static class b2ContactHitEvent_Internal {
    }

    public final static class b2Vec2_Internal {
    }

    public final static class b2AABB_Internal {
    }

    public final static class b2PlaneResult_Internal {
    }

    public final static class b2DistanceInput_Internal {
    }

    public final static class b2ShapeCastPairInput_Internal {
    }

    public final static class b2BodyEvents_Internal {
    }

    public final static class b2Version_Internal {
    }

    public final static class b2JointEvents_Internal {
    }

    public final static class b2TOIInput_Internal {
    }

    public final static class b2BodyDef_Internal {
    }

    public final static class b2DebugDraw_Internal {

        public interface DrawPolygonFcn_Internal extends Closure {

            CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(-2), FFITypes.getCTypeInfo(92), FFITypes.getCTypeInfo(-1), FFITypes.getCTypeInfo(5), FFITypes.getCTypeInfo(13), FFITypes.getCTypeInfo(-1) };

            void DrawPolygonFcn_call(b2Transform transform, b2Vec2.b2Vec2Pointer vertices, int vertexCount, b2HexColor color, VoidPointer context);

            default CTypeInfo[] functionSignature() {
                return __ffi_cache;
            }

            default void invoke(BufferPtr buf) {
                DrawPolygonFcn_call(new b2Transform(buf.getNativePointer(0), true), new b2Vec2.b2Vec2Pointer(buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4), false), buf.getInt(CHandler.IS_64_BIT ? 16 : 8), b2HexColor.getByIndex((int) buf.getUInt(CHandler.IS_64_BIT ? 20 : 12)), new VoidPointer(buf.getNativePointer(CHandler.IS_64_BIT ? 24 : 16), false));
            }

            default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
                DrawPolygonFcn_call(manager.getPointing(b2Transform.class, buf.getNativePointer(0)), manager.getPointing(b2Vec2.b2Vec2Pointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4)), buf.getInt(CHandler.IS_64_BIT ? 16 : 8), b2HexColor.getByIndex((int) buf.getUInt(CHandler.IS_64_BIT ? 20 : 12)), manager.getPointing(VoidPointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 24 : 16)));
            }

            public static CClosureObject<DrawPolygonFcn> DrawPolygonFcn_downcall(long fnPtr) {
                ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
                return new CClosureObject<>((transform, vertices, vertexCount, color, context) -> {
                    BufferPtr bufPtr = encoder.lockOrDuplicate();
                    bufPtr.setNativePointer(0, transform.getPointer());
                    bufPtr.setNativePointer(CHandler.IS_64_BIT ? 8 : 4, vertices.getPointer());
                    bufPtr.setInt(CHandler.IS_64_BIT ? 16 : 8, vertexCount);
                    bufPtr.setUInt(CHandler.IS_64_BIT ? 20 : 12, color.getIndex());
                    bufPtr.setNativePointer(CHandler.IS_64_BIT ? 24 : 16, context.getPointer());
                    encoder.invoke(bufPtr);
                }, fnPtr, encoder);
            }
        }

        public interface DrawSolidPolygonFcn_Internal extends Closure {

            CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(-2), FFITypes.getCTypeInfo(92), FFITypes.getCTypeInfo(-1), FFITypes.getCTypeInfo(5), FFITypes.getCTypeInfo(4), FFITypes.getCTypeInfo(13), FFITypes.getCTypeInfo(-1) };

            void DrawSolidPolygonFcn_call(b2Transform transform, b2Vec2.b2Vec2Pointer vertices, int vertexCount, float radius, b2HexColor color, VoidPointer context);

            default CTypeInfo[] functionSignature() {
                return __ffi_cache;
            }

            default void invoke(BufferPtr buf) {
                DrawSolidPolygonFcn_call(new b2Transform(buf.getNativePointer(0), true), new b2Vec2.b2Vec2Pointer(buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4), false), buf.getInt(CHandler.IS_64_BIT ? 16 : 8), buf.getFloat(CHandler.IS_64_BIT ? 20 : 12), b2HexColor.getByIndex((int) buf.getUInt(CHandler.IS_64_BIT ? 24 : 16)), new VoidPointer(buf.getNativePointer(CHandler.IS_64_BIT ? 28 : 20), false));
            }

            default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
                DrawSolidPolygonFcn_call(manager.getPointing(b2Transform.class, buf.getNativePointer(0)), manager.getPointing(b2Vec2.b2Vec2Pointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4)), buf.getInt(CHandler.IS_64_BIT ? 16 : 8), buf.getFloat(CHandler.IS_64_BIT ? 20 : 12), b2HexColor.getByIndex((int) buf.getUInt(CHandler.IS_64_BIT ? 24 : 16)), manager.getPointing(VoidPointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 28 : 20)));
            }

            public static CClosureObject<DrawSolidPolygonFcn> DrawSolidPolygonFcn_downcall(long fnPtr) {
                ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
                return new CClosureObject<>((transform, vertices, vertexCount, radius, color, context) -> {
                    BufferPtr bufPtr = encoder.lockOrDuplicate();
                    bufPtr.setNativePointer(0, transform.getPointer());
                    bufPtr.setNativePointer(CHandler.IS_64_BIT ? 8 : 4, vertices.getPointer());
                    bufPtr.setInt(CHandler.IS_64_BIT ? 16 : 8, vertexCount);
                    bufPtr.setFloat(CHandler.IS_64_BIT ? 20 : 12, radius);
                    bufPtr.setUInt(CHandler.IS_64_BIT ? 24 : 16, color.getIndex());
                    bufPtr.setNativePointer(CHandler.IS_64_BIT ? 28 : 20, context.getPointer());
                    encoder.invoke(bufPtr);
                }, fnPtr, encoder);
            }
        }

        public interface DrawCircleFcn_Internal extends Closure {

            CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(-2), FFITypes.getCTypeInfo(94), FFITypes.getCTypeInfo(4), FFITypes.getCTypeInfo(13), FFITypes.getCTypeInfo(-1) };

            void DrawCircleFcn_call(b2Vec2 center, float radius, b2HexColor color, VoidPointer context);

            default CTypeInfo[] functionSignature() {
                return __ffi_cache;
            }

            default void invoke(BufferPtr buf) {
                DrawCircleFcn_call(new b2Vec2(buf.getNativePointer(0), true), buf.getFloat(CHandler.IS_64_BIT ? 8 : 4), b2HexColor.getByIndex((int) buf.getUInt(CHandler.IS_64_BIT ? 12 : 8)), new VoidPointer(buf.getNativePointer(CHandler.IS_64_BIT ? 16 : 12), false));
            }

            default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
                DrawCircleFcn_call(manager.getPointing(b2Vec2.class, buf.getNativePointer(0)), buf.getFloat(CHandler.IS_64_BIT ? 8 : 4), b2HexColor.getByIndex((int) buf.getUInt(CHandler.IS_64_BIT ? 12 : 8)), manager.getPointing(VoidPointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 16 : 12)));
            }

            public static CClosureObject<DrawCircleFcn> DrawCircleFcn_downcall(long fnPtr) {
                ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
                return new CClosureObject<>((center, radius, color, context) -> {
                    BufferPtr bufPtr = encoder.lockOrDuplicate();
                    bufPtr.setNativePointer(0, center.getPointer());
                    bufPtr.setFloat(CHandler.IS_64_BIT ? 8 : 4, radius);
                    bufPtr.setUInt(CHandler.IS_64_BIT ? 12 : 8, color.getIndex());
                    bufPtr.setNativePointer(CHandler.IS_64_BIT ? 16 : 12, context.getPointer());
                    encoder.invoke(bufPtr);
                }, fnPtr, encoder);
            }
        }

        public interface DrawSolidCircleFcn_Internal extends Closure {

            CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(-2), FFITypes.getCTypeInfo(92), FFITypes.getCTypeInfo(94), FFITypes.getCTypeInfo(4), FFITypes.getCTypeInfo(13), FFITypes.getCTypeInfo(-1) };

            void DrawSolidCircleFcn_call(b2Transform transform, b2Vec2 center, float radius, b2HexColor color, VoidPointer context);

            default CTypeInfo[] functionSignature() {
                return __ffi_cache;
            }

            default void invoke(BufferPtr buf) {
                DrawSolidCircleFcn_call(new b2Transform(buf.getNativePointer(0), true), new b2Vec2(buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4), true), buf.getFloat(CHandler.IS_64_BIT ? 16 : 8), b2HexColor.getByIndex((int) buf.getUInt(CHandler.IS_64_BIT ? 20 : 12)), new VoidPointer(buf.getNativePointer(CHandler.IS_64_BIT ? 24 : 16), false));
            }

            default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
                DrawSolidCircleFcn_call(manager.getPointing(b2Transform.class, buf.getNativePointer(0)), manager.getPointing(b2Vec2.class, buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4)), buf.getFloat(CHandler.IS_64_BIT ? 16 : 8), b2HexColor.getByIndex((int) buf.getUInt(CHandler.IS_64_BIT ? 20 : 12)), manager.getPointing(VoidPointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 24 : 16)));
            }

            public static CClosureObject<DrawSolidCircleFcn> DrawSolidCircleFcn_downcall(long fnPtr) {
                ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
                return new CClosureObject<>((transform, center, radius, color, context) -> {
                    BufferPtr bufPtr = encoder.lockOrDuplicate();
                    bufPtr.setNativePointer(0, transform.getPointer());
                    bufPtr.setNativePointer(CHandler.IS_64_BIT ? 8 : 4, center.getPointer());
                    bufPtr.setFloat(CHandler.IS_64_BIT ? 16 : 8, radius);
                    bufPtr.setUInt(CHandler.IS_64_BIT ? 20 : 12, color.getIndex());
                    bufPtr.setNativePointer(CHandler.IS_64_BIT ? 24 : 16, context.getPointer());
                    encoder.invoke(bufPtr);
                }, fnPtr, encoder);
            }
        }

        public interface DrawSolidCapsuleFcn_Internal extends Closure {

            CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(-2), FFITypes.getCTypeInfo(94), FFITypes.getCTypeInfo(94), FFITypes.getCTypeInfo(4), FFITypes.getCTypeInfo(13), FFITypes.getCTypeInfo(-1) };

            void DrawSolidCapsuleFcn_call(b2Vec2 p1, b2Vec2 p2, float radius, b2HexColor color, VoidPointer context);

            default CTypeInfo[] functionSignature() {
                return __ffi_cache;
            }

            default void invoke(BufferPtr buf) {
                DrawSolidCapsuleFcn_call(new b2Vec2(buf.getNativePointer(0), true), new b2Vec2(buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4), true), buf.getFloat(CHandler.IS_64_BIT ? 16 : 8), b2HexColor.getByIndex((int) buf.getUInt(CHandler.IS_64_BIT ? 20 : 12)), new VoidPointer(buf.getNativePointer(CHandler.IS_64_BIT ? 24 : 16), false));
            }

            default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
                DrawSolidCapsuleFcn_call(manager.getPointing(b2Vec2.class, buf.getNativePointer(0)), manager.getPointing(b2Vec2.class, buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4)), buf.getFloat(CHandler.IS_64_BIT ? 16 : 8), b2HexColor.getByIndex((int) buf.getUInt(CHandler.IS_64_BIT ? 20 : 12)), manager.getPointing(VoidPointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 24 : 16)));
            }

            public static CClosureObject<DrawSolidCapsuleFcn> DrawSolidCapsuleFcn_downcall(long fnPtr) {
                ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
                return new CClosureObject<>((p1, p2, radius, color, context) -> {
                    BufferPtr bufPtr = encoder.lockOrDuplicate();
                    bufPtr.setNativePointer(0, p1.getPointer());
                    bufPtr.setNativePointer(CHandler.IS_64_BIT ? 8 : 4, p2.getPointer());
                    bufPtr.setFloat(CHandler.IS_64_BIT ? 16 : 8, radius);
                    bufPtr.setUInt(CHandler.IS_64_BIT ? 20 : 12, color.getIndex());
                    bufPtr.setNativePointer(CHandler.IS_64_BIT ? 24 : 16, context.getPointer());
                    encoder.invoke(bufPtr);
                }, fnPtr, encoder);
            }
        }

        public interface DrawLineFcn_Internal extends Closure {

            CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(-2), FFITypes.getCTypeInfo(94), FFITypes.getCTypeInfo(94), FFITypes.getCTypeInfo(13), FFITypes.getCTypeInfo(-1) };

            void DrawLineFcn_call(b2Vec2 p1, b2Vec2 p2, b2HexColor color, VoidPointer context);

            default CTypeInfo[] functionSignature() {
                return __ffi_cache;
            }

            default void invoke(BufferPtr buf) {
                DrawLineFcn_call(new b2Vec2(buf.getNativePointer(0), true), new b2Vec2(buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4), true), b2HexColor.getByIndex((int) buf.getUInt(CHandler.IS_64_BIT ? 16 : 8)), new VoidPointer(buf.getNativePointer(CHandler.IS_64_BIT ? 20 : 12), false));
            }

            default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
                DrawLineFcn_call(manager.getPointing(b2Vec2.class, buf.getNativePointer(0)), manager.getPointing(b2Vec2.class, buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4)), b2HexColor.getByIndex((int) buf.getUInt(CHandler.IS_64_BIT ? 16 : 8)), manager.getPointing(VoidPointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 20 : 12)));
            }

            public static CClosureObject<DrawLineFcn> DrawLineFcn_downcall(long fnPtr) {
                ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
                return new CClosureObject<>((p1, p2, color, context) -> {
                    BufferPtr bufPtr = encoder.lockOrDuplicate();
                    bufPtr.setNativePointer(0, p1.getPointer());
                    bufPtr.setNativePointer(CHandler.IS_64_BIT ? 8 : 4, p2.getPointer());
                    bufPtr.setUInt(CHandler.IS_64_BIT ? 16 : 8, color.getIndex());
                    bufPtr.setNativePointer(CHandler.IS_64_BIT ? 20 : 12, context.getPointer());
                    encoder.invoke(bufPtr);
                }, fnPtr, encoder);
            }
        }

        public interface DrawTransformFcn_Internal extends Closure {

            CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(-2), FFITypes.getCTypeInfo(92), FFITypes.getCTypeInfo(-1) };

            void DrawTransformFcn_call(b2Transform transform, VoidPointer context);

            default CTypeInfo[] functionSignature() {
                return __ffi_cache;
            }

            default void invoke(BufferPtr buf) {
                DrawTransformFcn_call(new b2Transform(buf.getNativePointer(0), true), new VoidPointer(buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4), false));
            }

            default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
                DrawTransformFcn_call(manager.getPointing(b2Transform.class, buf.getNativePointer(0)), manager.getPointing(VoidPointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4)));
            }

            public static CClosureObject<DrawTransformFcn> DrawTransformFcn_downcall(long fnPtr) {
                ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
                return new CClosureObject<>((transform, context) -> {
                    BufferPtr bufPtr = encoder.lockOrDuplicate();
                    bufPtr.setNativePointer(0, transform.getPointer());
                    bufPtr.setNativePointer(CHandler.IS_64_BIT ? 8 : 4, context.getPointer());
                    encoder.invoke(bufPtr);
                }, fnPtr, encoder);
            }
        }

        public interface DrawPointFcn_Internal extends Closure {

            CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(-2), FFITypes.getCTypeInfo(94), FFITypes.getCTypeInfo(4), FFITypes.getCTypeInfo(13), FFITypes.getCTypeInfo(-1) };

            void DrawPointFcn_call(b2Vec2 p, float size, b2HexColor color, VoidPointer context);

            default CTypeInfo[] functionSignature() {
                return __ffi_cache;
            }

            default void invoke(BufferPtr buf) {
                DrawPointFcn_call(new b2Vec2(buf.getNativePointer(0), true), buf.getFloat(CHandler.IS_64_BIT ? 8 : 4), b2HexColor.getByIndex((int) buf.getUInt(CHandler.IS_64_BIT ? 12 : 8)), new VoidPointer(buf.getNativePointer(CHandler.IS_64_BIT ? 16 : 12), false));
            }

            default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
                DrawPointFcn_call(manager.getPointing(b2Vec2.class, buf.getNativePointer(0)), buf.getFloat(CHandler.IS_64_BIT ? 8 : 4), b2HexColor.getByIndex((int) buf.getUInt(CHandler.IS_64_BIT ? 12 : 8)), manager.getPointing(VoidPointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 16 : 12)));
            }

            public static CClosureObject<DrawPointFcn> DrawPointFcn_downcall(long fnPtr) {
                ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
                return new CClosureObject<>((p, size, color, context) -> {
                    BufferPtr bufPtr = encoder.lockOrDuplicate();
                    bufPtr.setNativePointer(0, p.getPointer());
                    bufPtr.setFloat(CHandler.IS_64_BIT ? 8 : 4, size);
                    bufPtr.setUInt(CHandler.IS_64_BIT ? 12 : 8, color.getIndex());
                    bufPtr.setNativePointer(CHandler.IS_64_BIT ? 16 : 12, context.getPointer());
                    encoder.invoke(bufPtr);
                }, fnPtr, encoder);
            }
        }

        public interface DrawStringFcn_Internal extends Closure {

            CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(-2), FFITypes.getCTypeInfo(94), FFITypes.getCTypeInfo(-1), FFITypes.getCTypeInfo(13), FFITypes.getCTypeInfo(-1) };

            void DrawStringFcn_call(b2Vec2 p, BytePointer s, b2HexColor color, VoidPointer context);

            default CTypeInfo[] functionSignature() {
                return __ffi_cache;
            }

            default void invoke(BufferPtr buf) {
                DrawStringFcn_call(new b2Vec2(buf.getNativePointer(0), true), new BytePointer(buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4), false), b2HexColor.getByIndex((int) buf.getUInt(CHandler.IS_64_BIT ? 16 : 8)), new VoidPointer(buf.getNativePointer(CHandler.IS_64_BIT ? 20 : 12), false));
            }

            default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
                DrawStringFcn_call(manager.getPointing(b2Vec2.class, buf.getNativePointer(0)), manager.getPointing(BytePointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4)), b2HexColor.getByIndex((int) buf.getUInt(CHandler.IS_64_BIT ? 16 : 8)), manager.getPointing(VoidPointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 20 : 12)));
            }

            public static CClosureObject<DrawStringFcn> DrawStringFcn_downcall(long fnPtr) {
                ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
                return new CClosureObject<>((p, s, color, context) -> {
                    BufferPtr bufPtr = encoder.lockOrDuplicate();
                    bufPtr.setNativePointer(0, p.getPointer());
                    bufPtr.setNativePointer(CHandler.IS_64_BIT ? 8 : 4, s.getPointer());
                    bufPtr.setUInt(CHandler.IS_64_BIT ? 16 : 8, color.getIndex());
                    bufPtr.setNativePointer(CHandler.IS_64_BIT ? 20 : 12, context.getPointer());
                    encoder.invoke(bufPtr);
                }, fnPtr, encoder);
            }
        }

        public interface DrawBoundsFcn_Internal extends Closure {

            CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(-2), FFITypes.getCTypeInfo(14), FFITypes.getCTypeInfo(13), FFITypes.getCTypeInfo(-1) };

            void DrawBoundsFcn_call(b2AABB aabb, b2HexColor color, VoidPointer context);

            default CTypeInfo[] functionSignature() {
                return __ffi_cache;
            }

            default void invoke(BufferPtr buf) {
                DrawBoundsFcn_call(new b2AABB(buf.getNativePointer(0), true), b2HexColor.getByIndex((int) buf.getUInt(CHandler.IS_64_BIT ? 8 : 4)), new VoidPointer(buf.getNativePointer(CHandler.IS_64_BIT ? 12 : 8), false));
            }

            default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
                DrawBoundsFcn_call(manager.getPointing(b2AABB.class, buf.getNativePointer(0)), b2HexColor.getByIndex((int) buf.getUInt(CHandler.IS_64_BIT ? 8 : 4)), manager.getPointing(VoidPointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 12 : 8)));
            }

            public static CClosureObject<DrawBoundsFcn> DrawBoundsFcn_downcall(long fnPtr) {
                ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
                return new CClosureObject<>((aabb, color, context) -> {
                    BufferPtr bufPtr = encoder.lockOrDuplicate();
                    bufPtr.setNativePointer(0, aabb.getPointer());
                    bufPtr.setUInt(CHandler.IS_64_BIT ? 8 : 4, color.getIndex());
                    bufPtr.setNativePointer(CHandler.IS_64_BIT ? 12 : 8, context.getPointer());
                    encoder.invoke(bufPtr);
                }, fnPtr, encoder);
            }
        }
    }

    public final static class b2DistanceJointDef_Internal {
    }

    public final static class b2Circle_Internal {
    }

    public final static class b2ReplayQueryHit_Internal {
    }

    public final static class b2QueryFilter_Internal {
    }

    public final static class b2ContactId_Internal {
    }

    public final static class b2ExplosionDef_Internal {
    }

    public interface b2TreeQueryCallbackFcn_Internal extends Closure {

        CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(0), FFITypes.getCTypeInfo(5), FFITypes.getCTypeInfo(11), FFITypes.getCTypeInfo(-1) };

        boolean b2TreeQueryCallbackFcn_call(int proxyId, long userData, VoidPointer context);

        default CTypeInfo[] functionSignature() {
            return __ffi_cache;
        }

        default void invoke(BufferPtr buf) {
            buf.setBoolean(0, b2TreeQueryCallbackFcn_call(buf.getInt(0), buf.getLong(4), new VoidPointer(buf.getNativePointer(12), false)));
        }

        default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
            buf.setBoolean(0, b2TreeQueryCallbackFcn_call(buf.getInt(0), buf.getLong(4), manager.getPointing(VoidPointer.class, buf.getNativePointer(12))));
        }

        public static CClosureObject<b2TreeQueryCallbackFcn> b2TreeQueryCallbackFcn_downcall(long fnPtr) {
            ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
            return new CClosureObject<>((proxyId, userData, context) -> {
                BufferPtr bufPtr = encoder.lockOrDuplicate();
                bufPtr.setInt(0, proxyId);
                bufPtr.setLong(4, userData);
                bufPtr.setNativePointer(12, context.getPointer());
                encoder.invoke(bufPtr);
                boolean _retPar = bufPtr.getBoolean(CHandler.IS_64_BIT ? 20 : 16);
                encoder.finish(bufPtr);
                return _retPar;
            }, fnPtr, encoder);
        }
    }

    public interface b2PreContinuousCallbackFcn_Internal extends Closure {

        CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(0), FFITypes.getCTypeInfo(83), FFITypes.getCTypeInfo(83), FFITypes.getCTypeInfo(94), FFITypes.getCTypeInfo(94), FFITypes.getCTypeInfo(-1) };

        boolean b2PreContinuousCallbackFcn_call(b2ShapeId shapeIdA, b2ShapeId shapeIdB, b2Vec2 point, b2Vec2 normal, VoidPointer context);

        default CTypeInfo[] functionSignature() {
            return __ffi_cache;
        }

        default void invoke(BufferPtr buf) {
            buf.setBoolean(0, b2PreContinuousCallbackFcn_call(new b2ShapeId(buf.getNativePointer(0), true), new b2ShapeId(buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4), true), new b2Vec2(buf.getNativePointer(CHandler.IS_64_BIT ? 16 : 8), true), new b2Vec2(buf.getNativePointer(CHandler.IS_64_BIT ? 24 : 12), true), new VoidPointer(buf.getNativePointer(CHandler.IS_64_BIT ? 32 : 16), false)));
        }

        default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
            buf.setBoolean(0, b2PreContinuousCallbackFcn_call(manager.getPointing(b2ShapeId.class, buf.getNativePointer(0)), manager.getPointing(b2ShapeId.class, buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4)), manager.getPointing(b2Vec2.class, buf.getNativePointer(CHandler.IS_64_BIT ? 16 : 8)), manager.getPointing(b2Vec2.class, buf.getNativePointer(CHandler.IS_64_BIT ? 24 : 12)), manager.getPointing(VoidPointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 32 : 16))));
        }

        public static CClosureObject<b2PreContinuousCallbackFcn> b2PreContinuousCallbackFcn_downcall(long fnPtr) {
            ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
            return new CClosureObject<>((shapeIdA, shapeIdB, point, normal, context) -> {
                BufferPtr bufPtr = encoder.lockOrDuplicate();
                bufPtr.setNativePointer(0, shapeIdA.getPointer());
                bufPtr.setNativePointer(CHandler.IS_64_BIT ? 8 : 4, shapeIdB.getPointer());
                bufPtr.setNativePointer(CHandler.IS_64_BIT ? 16 : 8, point.getPointer());
                bufPtr.setNativePointer(CHandler.IS_64_BIT ? 24 : 12, normal.getPointer());
                bufPtr.setNativePointer(CHandler.IS_64_BIT ? 32 : 16, context.getPointer());
                encoder.invoke(bufPtr);
                boolean _retPar = bufPtr.getBoolean(CHandler.IS_64_BIT ? 40 : 20);
                encoder.finish(bufPtr);
                return _retPar;
            }, fnPtr, encoder);
        }
    }

    public interface b2RestitutionCallbackFcn_Internal extends Closure {

        CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(4), FFITypes.getCTypeInfo(4), FFITypes.getCTypeInfo(11), FFITypes.getCTypeInfo(4), FFITypes.getCTypeInfo(11) };

        float b2RestitutionCallbackFcn_call(float restitutionA, long userMaterialIdA, float restitutionB, long userMaterialIdB);

        default CTypeInfo[] functionSignature() {
            return __ffi_cache;
        }

        default void invoke(BufferPtr buf) {
            buf.setFloat(0, b2RestitutionCallbackFcn_call(buf.getFloat(0), buf.getLong(4), buf.getFloat(12), buf.getLong(16)));
        }

        default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
            buf.setFloat(0, b2RestitutionCallbackFcn_call(buf.getFloat(0), buf.getLong(4), buf.getFloat(12), buf.getLong(16)));
        }

        public static CClosureObject<b2RestitutionCallbackFcn> b2RestitutionCallbackFcn_downcall(long fnPtr) {
            ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
            return new CClosureObject<>((restitutionA, userMaterialIdA, restitutionB, userMaterialIdB) -> {
                BufferPtr bufPtr = encoder.lockOrDuplicate();
                bufPtr.setFloat(0, restitutionA);
                bufPtr.setLong(4, userMaterialIdA);
                bufPtr.setFloat(12, restitutionB);
                bufPtr.setLong(16, userMaterialIdB);
                encoder.invoke(bufPtr);
                float _retPar = bufPtr.getFloat(24);
                encoder.finish(bufPtr);
                return _retPar;
            }, fnPtr, encoder);
        }
    }

    public interface b2AllocCallbackFcn_Internal extends Closure {

        CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(-1), FFITypes.getCTypeInfo(8), FFITypes.getCTypeInfo(5) };

        VoidPointer b2AllocCallbackFcn_call(long size, int alignment);

        default CTypeInfo[] functionSignature() {
            return __ffi_cache;
        }

        default void invoke(BufferPtr buf) {
            buf.setNativePointer(0, b2AllocCallbackFcn_call(buf.getLong(0), buf.getInt(8)).getPointer());
        }

        default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
            buf.setNativePointer(0, b2AllocCallbackFcn_call(buf.getLong(0), buf.getInt(8)).getPointer());
        }

        public static CClosureObject<b2AllocCallbackFcn> b2AllocCallbackFcn_downcall(long fnPtr) {
            ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
            return new CClosureObject<>((size, alignment) -> {
                BufferPtr bufPtr = encoder.lockOrDuplicate();
                bufPtr.setLong(0, size);
                bufPtr.setInt(8, alignment);
                encoder.invoke(bufPtr);
                VoidPointer _retPar = new VoidPointer(bufPtr.getNativePointer(12), false);
                encoder.finish(bufPtr);
                return _retPar;
            }, fnPtr, encoder);
        }
    }

    public interface b2FrictionCallbackFcn_Internal extends Closure {

        CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(4), FFITypes.getCTypeInfo(4), FFITypes.getCTypeInfo(11), FFITypes.getCTypeInfo(4), FFITypes.getCTypeInfo(11) };

        float b2FrictionCallbackFcn_call(float frictionA, long userMaterialIdA, float frictionB, long userMaterialIdB);

        default CTypeInfo[] functionSignature() {
            return __ffi_cache;
        }

        default void invoke(BufferPtr buf) {
            buf.setFloat(0, b2FrictionCallbackFcn_call(buf.getFloat(0), buf.getLong(4), buf.getFloat(12), buf.getLong(16)));
        }

        default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
            buf.setFloat(0, b2FrictionCallbackFcn_call(buf.getFloat(0), buf.getLong(4), buf.getFloat(12), buf.getLong(16)));
        }

        public static CClosureObject<b2FrictionCallbackFcn> b2FrictionCallbackFcn_downcall(long fnPtr) {
            ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
            return new CClosureObject<>((frictionA, userMaterialIdA, frictionB, userMaterialIdB) -> {
                BufferPtr bufPtr = encoder.lockOrDuplicate();
                bufPtr.setFloat(0, frictionA);
                bufPtr.setLong(4, userMaterialIdA);
                bufPtr.setFloat(12, frictionB);
                bufPtr.setLong(16, userMaterialIdB);
                encoder.invoke(bufPtr);
                float _retPar = bufPtr.getFloat(24);
                encoder.finish(bufPtr);
                return _retPar;
            }, fnPtr, encoder);
        }
    }

    public interface b2FinishTaskCallbackFcn_Internal extends Closure {

        CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(-2), FFITypes.getCTypeInfo(-1), FFITypes.getCTypeInfo(-1) };

        void b2FinishTaskCallbackFcn_call(VoidPointer userTask, VoidPointer userContext);

        default CTypeInfo[] functionSignature() {
            return __ffi_cache;
        }

        default void invoke(BufferPtr buf) {
            b2FinishTaskCallbackFcn_call(new VoidPointer(buf.getNativePointer(0), false), new VoidPointer(buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4), false));
        }

        default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
            b2FinishTaskCallbackFcn_call(manager.getPointing(VoidPointer.class, buf.getNativePointer(0)), manager.getPointing(VoidPointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4)));
        }

        public static CClosureObject<b2FinishTaskCallbackFcn> b2FinishTaskCallbackFcn_downcall(long fnPtr) {
            ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
            return new CClosureObject<>((userTask, userContext) -> {
                BufferPtr bufPtr = encoder.lockOrDuplicate();
                bufPtr.setNativePointer(0, userTask.getPointer());
                bufPtr.setNativePointer(CHandler.IS_64_BIT ? 8 : 4, userContext.getPointer());
                encoder.invoke(bufPtr);
            }, fnPtr, encoder);
        }
    }

    public interface b2AssertCallbackFcn_Internal extends Closure {

        CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(5), FFITypes.getCTypeInfo(-1), FFITypes.getCTypeInfo(-1), FFITypes.getCTypeInfo(5) };

        int b2AssertCallbackFcn_call(BytePointer condition, BytePointer fileName, int lineNumber);

        default CTypeInfo[] functionSignature() {
            return __ffi_cache;
        }

        default void invoke(BufferPtr buf) {
            buf.setInt(0, b2AssertCallbackFcn_call(new BytePointer(buf.getNativePointer(0), false), new BytePointer(buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4), false), buf.getInt(CHandler.IS_64_BIT ? 16 : 8)));
        }

        default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
            buf.setInt(0, b2AssertCallbackFcn_call(manager.getPointing(BytePointer.class, buf.getNativePointer(0)), manager.getPointing(BytePointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4)), buf.getInt(CHandler.IS_64_BIT ? 16 : 8)));
        }

        public static CClosureObject<b2AssertCallbackFcn> b2AssertCallbackFcn_downcall(long fnPtr) {
            ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
            return new CClosureObject<>((condition, fileName, lineNumber) -> {
                BufferPtr bufPtr = encoder.lockOrDuplicate();
                bufPtr.setNativePointer(0, condition.getPointer());
                bufPtr.setNativePointer(CHandler.IS_64_BIT ? 8 : 4, fileName.getPointer());
                bufPtr.setInt(CHandler.IS_64_BIT ? 16 : 8, lineNumber);
                encoder.invoke(bufPtr);
                int _retPar = bufPtr.getInt(CHandler.IS_64_BIT ? 20 : 12);
                encoder.finish(bufPtr);
                return _retPar;
            }, fnPtr, encoder);
        }
    }

    public interface b2LogCallbackFcn_Internal extends Closure {

        CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(-2), FFITypes.getCTypeInfo(-1) };

        void b2LogCallbackFcn_call(BytePointer message);

        default CTypeInfo[] functionSignature() {
            return __ffi_cache;
        }

        default void invoke(BufferPtr buf) {
            b2LogCallbackFcn_call(new BytePointer(buf.getNativePointer(0), false));
        }

        default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
            b2LogCallbackFcn_call(manager.getPointing(BytePointer.class, buf.getNativePointer(0)));
        }

        public static CClosureObject<b2LogCallbackFcn> b2LogCallbackFcn_downcall(long fnPtr) {
            ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
            return new CClosureObject<>((message) -> {
                BufferPtr bufPtr = encoder.lockOrDuplicate();
                bufPtr.setNativePointer(0, message.getPointer());
                encoder.invoke(bufPtr);
            }, fnPtr, encoder);
        }
    }

    public interface b2TaskCallbackFcn_Internal extends Closure {

        CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(-2), FFITypes.getCTypeInfo(-1) };

        void b2TaskCallbackFcn_call(VoidPointer taskContext);

        default CTypeInfo[] functionSignature() {
            return __ffi_cache;
        }

        default void invoke(BufferPtr buf) {
            b2TaskCallbackFcn_call(new VoidPointer(buf.getNativePointer(0), false));
        }

        default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
            b2TaskCallbackFcn_call(manager.getPointing(VoidPointer.class, buf.getNativePointer(0)));
        }

        public static CClosureObject<b2TaskCallbackFcn> b2TaskCallbackFcn_downcall(long fnPtr) {
            ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
            return new CClosureObject<>((taskContext) -> {
                BufferPtr bufPtr = encoder.lockOrDuplicate();
                bufPtr.setNativePointer(0, taskContext.getPointer());
                encoder.invoke(bufPtr);
            }, fnPtr, encoder);
        }
    }

    public interface b2TreeBoxCastCallbackFcn_Internal extends Closure {

        CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(4), FFITypes.getCTypeInfo(-1), FFITypes.getCTypeInfo(5), FFITypes.getCTypeInfo(11), FFITypes.getCTypeInfo(-1) };

        float b2TreeBoxCastCallbackFcn_call(b2BoxCastInput.b2BoxCastInputPointer input, int proxyId, long userData, VoidPointer context);

        default CTypeInfo[] functionSignature() {
            return __ffi_cache;
        }

        default void invoke(BufferPtr buf) {
            buf.setFloat(0, b2TreeBoxCastCallbackFcn_call(new b2BoxCastInput.b2BoxCastInputPointer(buf.getNativePointer(0), false), buf.getInt(CHandler.IS_64_BIT ? 8 : 4), buf.getLong(CHandler.IS_64_BIT ? 12 : 8), new VoidPointer(buf.getNativePointer(CHandler.IS_64_BIT ? 20 : 16), false)));
        }

        default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
            buf.setFloat(0, b2TreeBoxCastCallbackFcn_call(manager.getPointing(b2BoxCastInput.b2BoxCastInputPointer.class, buf.getNativePointer(0)), buf.getInt(CHandler.IS_64_BIT ? 8 : 4), buf.getLong(CHandler.IS_64_BIT ? 12 : 8), manager.getPointing(VoidPointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 20 : 16))));
        }

        public static CClosureObject<b2TreeBoxCastCallbackFcn> b2TreeBoxCastCallbackFcn_downcall(long fnPtr) {
            ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
            return new CClosureObject<>((input, proxyId, userData, context) -> {
                BufferPtr bufPtr = encoder.lockOrDuplicate();
                bufPtr.setNativePointer(0, input.getPointer());
                bufPtr.setInt(CHandler.IS_64_BIT ? 8 : 4, proxyId);
                bufPtr.setLong(CHandler.IS_64_BIT ? 12 : 8, userData);
                bufPtr.setNativePointer(CHandler.IS_64_BIT ? 20 : 16, context.getPointer());
                encoder.invoke(bufPtr);
                float _retPar = bufPtr.getFloat(CHandler.IS_64_BIT ? 28 : 20);
                encoder.finish(bufPtr);
                return _retPar;
            }, fnPtr, encoder);
        }
    }

    public interface b2PlaneResultCallbackFcn_Internal extends Closure {

        CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(0), FFITypes.getCTypeInfo(83), FFITypes.getCTypeInfo(-1), FFITypes.getCTypeInfo(-1) };

        boolean b2PlaneResultCallbackFcn_call(b2ShapeId shapeId, b2PlaneResult.b2PlaneResultPointer plane, VoidPointer context);

        default CTypeInfo[] functionSignature() {
            return __ffi_cache;
        }

        default void invoke(BufferPtr buf) {
            buf.setBoolean(0, b2PlaneResultCallbackFcn_call(new b2ShapeId(buf.getNativePointer(0), true), new b2PlaneResult.b2PlaneResultPointer(buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4), false), new VoidPointer(buf.getNativePointer(CHandler.IS_64_BIT ? 16 : 8), false)));
        }

        default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
            buf.setBoolean(0, b2PlaneResultCallbackFcn_call(manager.getPointing(b2ShapeId.class, buf.getNativePointer(0)), manager.getPointing(b2PlaneResult.b2PlaneResultPointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4)), manager.getPointing(VoidPointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 16 : 8))));
        }

        public static CClosureObject<b2PlaneResultCallbackFcn> b2PlaneResultCallbackFcn_downcall(long fnPtr) {
            ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
            return new CClosureObject<>((shapeId, plane, context) -> {
                BufferPtr bufPtr = encoder.lockOrDuplicate();
                bufPtr.setNativePointer(0, shapeId.getPointer());
                bufPtr.setNativePointer(CHandler.IS_64_BIT ? 8 : 4, plane.getPointer());
                bufPtr.setNativePointer(CHandler.IS_64_BIT ? 16 : 8, context.getPointer());
                encoder.invoke(bufPtr);
                boolean _retPar = bufPtr.getBoolean(CHandler.IS_64_BIT ? 24 : 12);
                encoder.finish(bufPtr);
                return _retPar;
            }, fnPtr, encoder);
        }
    }

    public interface b2PreSolveCallbackFcn_Internal extends Closure {

        CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(-2), FFITypes.getCTypeInfo(83), FFITypes.getCTypeInfo(83), FFITypes.getCTypeInfo(-1), FFITypes.getCTypeInfo(-1) };

        void b2PreSolveCallbackFcn_call(b2ShapeId shapeIdA, b2ShapeId shapeIdB, b2Manifold.b2ManifoldPointer manifold, VoidPointer context);

        default CTypeInfo[] functionSignature() {
            return __ffi_cache;
        }

        default void invoke(BufferPtr buf) {
            b2PreSolveCallbackFcn_call(new b2ShapeId(buf.getNativePointer(0), true), new b2ShapeId(buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4), true), new b2Manifold.b2ManifoldPointer(buf.getNativePointer(CHandler.IS_64_BIT ? 16 : 8), false), new VoidPointer(buf.getNativePointer(CHandler.IS_64_BIT ? 24 : 12), false));
        }

        default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
            b2PreSolveCallbackFcn_call(manager.getPointing(b2ShapeId.class, buf.getNativePointer(0)), manager.getPointing(b2ShapeId.class, buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4)), manager.getPointing(b2Manifold.b2ManifoldPointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 16 : 8)), manager.getPointing(VoidPointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 24 : 12)));
        }

        public static CClosureObject<b2PreSolveCallbackFcn> b2PreSolveCallbackFcn_downcall(long fnPtr) {
            ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
            return new CClosureObject<>((shapeIdA, shapeIdB, manifold, context) -> {
                BufferPtr bufPtr = encoder.lockOrDuplicate();
                bufPtr.setNativePointer(0, shapeIdA.getPointer());
                bufPtr.setNativePointer(CHandler.IS_64_BIT ? 8 : 4, shapeIdB.getPointer());
                bufPtr.setNativePointer(CHandler.IS_64_BIT ? 16 : 8, manifold.getPointer());
                bufPtr.setNativePointer(CHandler.IS_64_BIT ? 24 : 12, context.getPointer());
                encoder.invoke(bufPtr);
            }, fnPtr, encoder);
        }
    }

    public interface b2FreeCallbackFcn_Internal extends Closure {

        CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(-2), FFITypes.getCTypeInfo(-1), FFITypes.getCTypeInfo(8) };

        void b2FreeCallbackFcn_call(VoidPointer mem, long size);

        default CTypeInfo[] functionSignature() {
            return __ffi_cache;
        }

        default void invoke(BufferPtr buf) {
            b2FreeCallbackFcn_call(new VoidPointer(buf.getNativePointer(0), false), buf.getLong(CHandler.IS_64_BIT ? 8 : 4));
        }

        default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
            b2FreeCallbackFcn_call(manager.getPointing(VoidPointer.class, buf.getNativePointer(0)), buf.getLong(CHandler.IS_64_BIT ? 8 : 4));
        }

        public static CClosureObject<b2FreeCallbackFcn> b2FreeCallbackFcn_downcall(long fnPtr) {
            ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
            return new CClosureObject<>((mem, size) -> {
                BufferPtr bufPtr = encoder.lockOrDuplicate();
                bufPtr.setNativePointer(0, mem.getPointer());
                bufPtr.setLong(CHandler.IS_64_BIT ? 8 : 4, size);
                encoder.invoke(bufPtr);
            }, fnPtr, encoder);
        }
    }

    public interface b2EnqueueTaskCallbackFcn_Internal extends Closure {

        CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(-1), FFITypes.getCTypeInfo(-1), FFITypes.getCTypeInfo(-1), FFITypes.getCTypeInfo(-1) };

        VoidPointer b2EnqueueTaskCallbackFcn_call(ClosureObject<b2TaskCallbackFcn> task, VoidPointer taskContext, VoidPointer userContext);

        default CTypeInfo[] functionSignature() {
            return __ffi_cache;
        }

        default void invoke(BufferPtr buf) {
            buf.setNativePointer(0, b2EnqueueTaskCallbackFcn_call(CHandler.getClosureObject(buf.getNativePointer(0), b2TaskCallbackFcn_Internal::b2TaskCallbackFcn_downcall), new VoidPointer(buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4), false), new VoidPointer(buf.getNativePointer(CHandler.IS_64_BIT ? 16 : 8), false)).getPointer());
        }

        default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
            buf.setNativePointer(0, b2EnqueueTaskCallbackFcn_call(CHandler.getClosureObject(buf.getNativePointer(0), b2TaskCallbackFcn_Internal::b2TaskCallbackFcn_downcall), manager.getPointing(VoidPointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4)), manager.getPointing(VoidPointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 16 : 8))).getPointer());
        }

        public static CClosureObject<b2EnqueueTaskCallbackFcn> b2EnqueueTaskCallbackFcn_downcall(long fnPtr) {
            ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
            return new CClosureObject<>((task, taskContext, userContext) -> {
                BufferPtr bufPtr = encoder.lockOrDuplicate();
                bufPtr.setNativePointer(0, task.getPointer());
                bufPtr.setNativePointer(CHandler.IS_64_BIT ? 8 : 4, taskContext.getPointer());
                bufPtr.setNativePointer(CHandler.IS_64_BIT ? 16 : 8, userContext.getPointer());
                encoder.invoke(bufPtr);
                VoidPointer _retPar = new VoidPointer(bufPtr.getNativePointer(CHandler.IS_64_BIT ? 24 : 12), false);
                encoder.finish(bufPtr);
                return _retPar;
            }, fnPtr, encoder);
        }
    }

    public interface b2CustomFilterCallbackFcn_Internal extends Closure {

        CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(0), FFITypes.getCTypeInfo(83), FFITypes.getCTypeInfo(83), FFITypes.getCTypeInfo(-1) };

        boolean b2CustomFilterCallbackFcn_call(b2ShapeId shapeIdA, b2ShapeId shapeIdB, VoidPointer context);

        default CTypeInfo[] functionSignature() {
            return __ffi_cache;
        }

        default void invoke(BufferPtr buf) {
            buf.setBoolean(0, b2CustomFilterCallbackFcn_call(new b2ShapeId(buf.getNativePointer(0), true), new b2ShapeId(buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4), true), new VoidPointer(buf.getNativePointer(CHandler.IS_64_BIT ? 16 : 8), false)));
        }

        default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
            buf.setBoolean(0, b2CustomFilterCallbackFcn_call(manager.getPointing(b2ShapeId.class, buf.getNativePointer(0)), manager.getPointing(b2ShapeId.class, buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4)), manager.getPointing(VoidPointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 16 : 8))));
        }

        public static CClosureObject<b2CustomFilterCallbackFcn> b2CustomFilterCallbackFcn_downcall(long fnPtr) {
            ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
            return new CClosureObject<>((shapeIdA, shapeIdB, context) -> {
                BufferPtr bufPtr = encoder.lockOrDuplicate();
                bufPtr.setNativePointer(0, shapeIdA.getPointer());
                bufPtr.setNativePointer(CHandler.IS_64_BIT ? 8 : 4, shapeIdB.getPointer());
                bufPtr.setNativePointer(CHandler.IS_64_BIT ? 16 : 8, context.getPointer());
                encoder.invoke(bufPtr);
                boolean _retPar = bufPtr.getBoolean(CHandler.IS_64_BIT ? 24 : 12);
                encoder.finish(bufPtr);
                return _retPar;
            }, fnPtr, encoder);
        }
    }

    public interface b2TreeRayCastCallbackFcn_Internal extends Closure {

        CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(4), FFITypes.getCTypeInfo(-1), FFITypes.getCTypeInfo(5), FFITypes.getCTypeInfo(11), FFITypes.getCTypeInfo(-1) };

        float b2TreeRayCastCallbackFcn_call(b2RayCastInput.b2RayCastInputPointer input, int proxyId, long userData, VoidPointer context);

        default CTypeInfo[] functionSignature() {
            return __ffi_cache;
        }

        default void invoke(BufferPtr buf) {
            buf.setFloat(0, b2TreeRayCastCallbackFcn_call(new b2RayCastInput.b2RayCastInputPointer(buf.getNativePointer(0), false), buf.getInt(CHandler.IS_64_BIT ? 8 : 4), buf.getLong(CHandler.IS_64_BIT ? 12 : 8), new VoidPointer(buf.getNativePointer(CHandler.IS_64_BIT ? 20 : 16), false)));
        }

        default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
            buf.setFloat(0, b2TreeRayCastCallbackFcn_call(manager.getPointing(b2RayCastInput.b2RayCastInputPointer.class, buf.getNativePointer(0)), buf.getInt(CHandler.IS_64_BIT ? 8 : 4), buf.getLong(CHandler.IS_64_BIT ? 12 : 8), manager.getPointing(VoidPointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 20 : 16))));
        }

        public static CClosureObject<b2TreeRayCastCallbackFcn> b2TreeRayCastCallbackFcn_downcall(long fnPtr) {
            ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
            return new CClosureObject<>((input, proxyId, userData, context) -> {
                BufferPtr bufPtr = encoder.lockOrDuplicate();
                bufPtr.setNativePointer(0, input.getPointer());
                bufPtr.setInt(CHandler.IS_64_BIT ? 8 : 4, proxyId);
                bufPtr.setLong(CHandler.IS_64_BIT ? 12 : 8, userData);
                bufPtr.setNativePointer(CHandler.IS_64_BIT ? 20 : 16, context.getPointer());
                encoder.invoke(bufPtr);
                float _retPar = bufPtr.getFloat(CHandler.IS_64_BIT ? 28 : 20);
                encoder.finish(bufPtr);
                return _retPar;
            }, fnPtr, encoder);
        }
    }

    public interface b2OverlapResultCallbackFcn_Internal extends Closure {

        CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(0), FFITypes.getCTypeInfo(83), FFITypes.getCTypeInfo(-1) };

        boolean b2OverlapResultCallbackFcn_call(b2ShapeId shapeId, VoidPointer context);

        default CTypeInfo[] functionSignature() {
            return __ffi_cache;
        }

        default void invoke(BufferPtr buf) {
            buf.setBoolean(0, b2OverlapResultCallbackFcn_call(new b2ShapeId(buf.getNativePointer(0), true), new VoidPointer(buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4), false)));
        }

        default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
            buf.setBoolean(0, b2OverlapResultCallbackFcn_call(manager.getPointing(b2ShapeId.class, buf.getNativePointer(0)), manager.getPointing(VoidPointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4))));
        }

        public static CClosureObject<b2OverlapResultCallbackFcn> b2OverlapResultCallbackFcn_downcall(long fnPtr) {
            ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
            return new CClosureObject<>((shapeId, context) -> {
                BufferPtr bufPtr = encoder.lockOrDuplicate();
                bufPtr.setNativePointer(0, shapeId.getPointer());
                bufPtr.setNativePointer(CHandler.IS_64_BIT ? 8 : 4, context.getPointer());
                encoder.invoke(bufPtr);
                boolean _retPar = bufPtr.getBoolean(CHandler.IS_64_BIT ? 16 : 8);
                encoder.finish(bufPtr);
                return _retPar;
            }, fnPtr, encoder);
        }
    }

    public interface b2CastResultCallbackFcn_Internal extends Closure {

        CTypeInfo[] __ffi_cache = new CTypeInfo[] { FFITypes.getCTypeInfo(4), FFITypes.getCTypeInfo(83), FFITypes.getCTypeInfo(94), FFITypes.getCTypeInfo(94), FFITypes.getCTypeInfo(4), FFITypes.getCTypeInfo(-1) };

        float b2CastResultCallbackFcn_call(b2ShapeId shapeId, b2Vec2 point, b2Vec2 normal, float fraction, VoidPointer context);

        default CTypeInfo[] functionSignature() {
            return __ffi_cache;
        }

        default void invoke(BufferPtr buf) {
            buf.setFloat(0, b2CastResultCallbackFcn_call(new b2ShapeId(buf.getNativePointer(0), true), new b2Vec2(buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4), true), new b2Vec2(buf.getNativePointer(CHandler.IS_64_BIT ? 16 : 8), true), buf.getFloat(CHandler.IS_64_BIT ? 24 : 12), new VoidPointer(buf.getNativePointer(CHandler.IS_64_BIT ? 28 : 16), false)));
        }

        default void invokePooled(BufferPtr buf, PointingPoolManager manager) {
            buf.setFloat(0, b2CastResultCallbackFcn_call(manager.getPointing(b2ShapeId.class, buf.getNativePointer(0)), manager.getPointing(b2Vec2.class, buf.getNativePointer(CHandler.IS_64_BIT ? 8 : 4)), manager.getPointing(b2Vec2.class, buf.getNativePointer(CHandler.IS_64_BIT ? 16 : 8)), buf.getFloat(CHandler.IS_64_BIT ? 24 : 12), manager.getPointing(VoidPointer.class, buf.getNativePointer(CHandler.IS_64_BIT ? 28 : 16))));
        }

        public static CClosureObject<b2CastResultCallbackFcn> b2CastResultCallbackFcn_downcall(long fnPtr) {
            ClosureEncoder encoder = new ClosureEncoder(fnPtr, __ffi_cache);
            return new CClosureObject<>((shapeId, point, normal, fraction, context) -> {
                BufferPtr bufPtr = encoder.lockOrDuplicate();
                bufPtr.setNativePointer(0, shapeId.getPointer());
                bufPtr.setNativePointer(CHandler.IS_64_BIT ? 8 : 4, point.getPointer());
                bufPtr.setNativePointer(CHandler.IS_64_BIT ? 16 : 8, normal.getPointer());
                bufPtr.setFloat(CHandler.IS_64_BIT ? 24 : 12, fraction);
                bufPtr.setNativePointer(CHandler.IS_64_BIT ? 28 : 16, context.getPointer());
                encoder.invoke(bufPtr);
                float _retPar = bufPtr.getFloat(CHandler.IS_64_BIT ? 36 : 20);
                encoder.finish(bufPtr);
                return _retPar;
            }, fnPtr, encoder);
        }
    }
}
