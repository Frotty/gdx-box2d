// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d;

import com.badlogic.gdx.jnigen.runtime.c.CXXException;
import com.badlogic.gdx.jnigen.runtime.closure.ClosureObject;
import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.box2d.structs.b2Version;
import com.badlogic.gdx.jnigen.runtime.pointer.integer.BytePointer;
import com.badlogic.gdx.jnigen.runtime.pointer.integer.UInt64Pointer;
import com.badlogic.gdx.jnigen.runtime.pointer.integer.UBytePointer;
import com.badlogic.gdx.box2d.structs.b2RayCastInput;
import com.badlogic.gdx.box2d.structs.b2Polygon;
import com.badlogic.gdx.box2d.structs.b2Hull;
import com.badlogic.gdx.box2d.structs.b2Vec2;
import com.badlogic.gdx.box2d.structs.b2Rot;
import com.badlogic.gdx.box2d.structs.b2Transform;
import com.badlogic.gdx.box2d.structs.b2MassData;
import com.badlogic.gdx.box2d.structs.b2Circle;
import com.badlogic.gdx.box2d.structs.b2Capsule;
import com.badlogic.gdx.box2d.structs.b2AABB;
import com.badlogic.gdx.box2d.structs.b2Segment;
import com.badlogic.gdx.box2d.structs.b2CastOutput;
import com.badlogic.gdx.box2d.structs.b2ShapeCastInput;
import com.badlogic.gdx.box2d.structs.b2SegmentDistanceResult;
import com.badlogic.gdx.box2d.structs.b2DistanceOutput;
import com.badlogic.gdx.box2d.structs.b2DistanceInput;
import com.badlogic.gdx.box2d.structs.b2SimplexCache;
import com.badlogic.gdx.box2d.structs.b2Simplex;
import com.badlogic.gdx.box2d.structs.b2ShapeCastPairInput;
import com.badlogic.gdx.box2d.structs.b2ShapeProxy;
import com.badlogic.gdx.box2d.structs.b2Sweep;
import com.badlogic.gdx.box2d.structs.b2TOIOutput;
import com.badlogic.gdx.box2d.structs.b2TOIInput;
import com.badlogic.gdx.box2d.structs.b2LocalManifold;
import com.badlogic.gdx.box2d.structs.b2ChainSegment;
import com.badlogic.gdx.box2d.structs.b2DynamicTree;
import com.badlogic.gdx.box2d.structs.b2TreeStats;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.structs.b2BoxCastInput;
import com.badlogic.gdx.box2d.structs.b2PlaneSolverResult;
import com.badlogic.gdx.box2d.structs.b2CollisionPlane;
import com.badlogic.gdx.box2d.structs.b2Plane;
import com.badlogic.gdx.box2d.structs.b2CosSin;
import com.badlogic.gdx.jnigen.runtime.pointer.FloatPointer;
import com.badlogic.gdx.box2d.structs.b2Mat22;
import com.badlogic.gdx.box2d.structs.b2WorldId;
import com.badlogic.gdx.box2d.structs.b2BodyId;
import com.badlogic.gdx.box2d.structs.b2ShapeId;
import com.badlogic.gdx.box2d.structs.b2ChainId;
import com.badlogic.gdx.box2d.structs.b2JointId;
import com.badlogic.gdx.box2d.structs.b2ContactId;
import com.badlogic.gdx.jnigen.runtime.pointer.integer.UIntPointer;
import com.badlogic.gdx.box2d.structs.b2WorldDef;
import com.badlogic.gdx.box2d.structs.b2BodyDef;
import com.badlogic.gdx.box2d.structs.b2Filter;
import com.badlogic.gdx.box2d.structs.b2QueryFilter;
import com.badlogic.gdx.box2d.structs.b2SurfaceMaterial;
import com.badlogic.gdx.box2d.structs.b2ShapeDef;
import com.badlogic.gdx.box2d.structs.b2ChainDef;
import com.badlogic.gdx.box2d.structs.b2DistanceJointDef;
import com.badlogic.gdx.box2d.structs.b2FilterJointDef;
import com.badlogic.gdx.box2d.structs.b2MotorJointDef;
import com.badlogic.gdx.box2d.structs.b2MoverJointDef;
import com.badlogic.gdx.box2d.structs.b2PogoJointDef;
import com.badlogic.gdx.box2d.structs.b2PrismaticJointDef;
import com.badlogic.gdx.box2d.structs.b2RevoluteJointDef;
import com.badlogic.gdx.box2d.structs.b2WeldJointDef;
import com.badlogic.gdx.box2d.structs.b2WheelJointDef;
import com.badlogic.gdx.box2d.structs.b2ExplosionDef;
import com.badlogic.gdx.box2d.enums.b2HexColor;
import com.badlogic.gdx.box2d.structs.b2DebugDraw;
import com.badlogic.gdx.box2d.structs.b2BodyEvents;
import com.badlogic.gdx.box2d.structs.b2SensorEvents;
import com.badlogic.gdx.box2d.structs.b2ContactEvents;
import com.badlogic.gdx.box2d.structs.b2JointEvents;
import com.badlogic.gdx.box2d.structs.b2RayResult;
import com.badlogic.gdx.box2d.structs.b2Profile;
import com.badlogic.gdx.box2d.structs.b2Counters;
import com.badlogic.gdx.box2d.structs.b2Capacity;
import com.badlogic.gdx.box2d.structs.b2Recording;
import com.badlogic.gdx.box2d.enums.b2BodyType;
import com.badlogic.gdx.box2d.structs.b2MotionLocks;
import com.badlogic.gdx.box2d.structs.b2ContactData;
import com.badlogic.gdx.box2d.enums.b2ShapeType;
import com.badlogic.gdx.box2d.enums.b2JointType;
import com.badlogic.gdx.box2d.structs.b2Replay;
import com.badlogic.gdx.box2d.structs.b2ReplayInfo;
import com.badlogic.gdx.box2d.structs.b2ReplayQueryInfo;
import com.badlogic.gdx.box2d.structs.b2ReplayQueryHit;
import com.badlogic.gdx.jnigen.runtime.closure.Closure;
import com.badlogic.gdx.box2d.Box2d_Internal.b2TreeQueryCallbackFcn_Internal;
import com.badlogic.gdx.box2d.Box2d_Internal.b2PreContinuousCallbackFcn_Internal;
import com.badlogic.gdx.box2d.Box2d_Internal.b2RestitutionCallbackFcn_Internal;
import com.badlogic.gdx.box2d.Box2d_Internal.b2AllocCallbackFcn_Internal;
import com.badlogic.gdx.box2d.Box2d_Internal.b2FrictionCallbackFcn_Internal;
import com.badlogic.gdx.box2d.Box2d_Internal.b2FinishTaskCallbackFcn_Internal;
import com.badlogic.gdx.box2d.Box2d_Internal.b2AssertCallbackFcn_Internal;
import com.badlogic.gdx.box2d.Box2d_Internal.b2LogCallbackFcn_Internal;
import com.badlogic.gdx.box2d.Box2d_Internal.b2TaskCallbackFcn_Internal;
import com.badlogic.gdx.box2d.Box2d_Internal.b2TreeBoxCastCallbackFcn_Internal;
import com.badlogic.gdx.box2d.Box2d_Internal.b2PlaneResultCallbackFcn_Internal;
import com.badlogic.gdx.box2d.structs.b2PlaneResult;
import com.badlogic.gdx.box2d.Box2d_Internal.b2PreSolveCallbackFcn_Internal;
import com.badlogic.gdx.box2d.structs.b2Manifold;
import com.badlogic.gdx.box2d.Box2d_Internal.b2FreeCallbackFcn_Internal;
import com.badlogic.gdx.box2d.Box2d_Internal.b2EnqueueTaskCallbackFcn_Internal;
import com.badlogic.gdx.box2d.Box2d_Internal.b2CustomFilterCallbackFcn_Internal;
import com.badlogic.gdx.box2d.Box2d_Internal.b2TreeRayCastCallbackFcn_Internal;
import com.badlogic.gdx.box2d.Box2d_Internal.b2OverlapResultCallbackFcn_Internal;
import com.badlogic.gdx.box2d.Box2d_Internal.b2CastResultCallbackFcn_Internal;

public final class Box2d {

    static {
        new com.badlogic.gdx.jnigen.loader.SharedLibraryLoader().load("gdx-box2d");
        CHandler.init();
        FFITypes.init();
        init(IllegalArgumentException.class, CXXException.class);
        // The native handler is process-wide. The closure must outlive all worlds.
        b2SetAssertCallback(ClosureObject.fromClosure((condition, fileName, lineNumber) -> {
            throw new Box2dAssertionError("BOX2D ASSERTION: " + condition.getString() + ", " + fileName.getString() + ", line " + lineNumber);
        }));
    }

    public static void initialize() {
    }

    /*JNI
#include <jnigen.h>
#include <box2d/box2d.h>

static jclass illegalArgumentExceptionClass = NULL;
static jclass cxxExceptionClass = NULL;
*/
    private static native void init(Class<?> illegalArgumentException, Class<?> cxxException);/*
    	illegalArgumentExceptionClass = (jclass)env->NewGlobalRef(illegalArgumentException);
    	cxxExceptionClass = (jclass)env->NewGlobalRef(cxxException);
    */

    /**
     * This allows the user to override the allocation functions. These should be set during
     * application startup.
     */
    public static void b2SetAllocator(ClosureObject<b2AllocCallbackFcn> allocFcn, ClosureObject<b2FreeCallbackFcn> freeFcn) {
        b2SetAllocator_internal(allocFcn.getPointer(), freeFcn.getPointer());
    }

    public static native void b2SetAllocator_internal(long allocFcn, long freeFcn);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2SetAllocator((b2AllocCallbackFcn *)allocFcn, (b2FreeCallbackFcn *)freeFcn);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * @return the total bytes allocated by Box2D
     */
    public static long b2GetByteCount() {
        return b2GetByteCount_internal();
    }

    public static native long b2GetByteCount_internal();/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jlong)b2GetByteCount();
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Override the default assert function
     * @param assertFcn a non-null assert callback
     */
    public static void b2SetAssertCallback(ClosureObject<b2AssertCallbackFcn> assertFcn) {
        b2SetAssertCallback_internal(assertFcn.getPointer());
    }

    public static native void b2SetAssertCallback_internal(long assertFcn);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2SetAssertCallback((b2AssertCallbackFcn *)assertFcn);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Override the default log function
     * @param logFcn a non-null log callback
     */
    public static void b2SetLogCallback(ClosureObject<b2LogCallbackFcn> logFcn) {
        b2SetLogCallback_internal(logFcn.getPointer());
    }

    public static native void b2SetLogCallback_internal(long logFcn);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2SetLogCallback((b2LogCallbackFcn *)logFcn);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the current version of Box2D
     */
    public static b2Version b2GetVersion() {
        return new b2Version(b2GetVersion_internal(0), true);
    }

    /**
     * Get the current version of Box2D
     */
    public static void b2GetVersion(b2Version _retPar) {
        b2GetVersion_internal(_retPar.getPointer());
    }

    public static native long b2GetVersion_internal(long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Version* _ret = (b2Version*) (_retPar == 0 ? malloc(sizeof(b2Version)) : (void*)_retPar);
    	*_ret = b2GetVersion();
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * @return true if the library was built with BOX2D_DOUBLE_PRECISION (large world mode)
     */
    public static boolean b2IsDoublePrecision() {
        return b2IsDoublePrecision_internal();
    }

    public static native boolean b2IsDoublePrecision_internal();/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2IsDoublePrecision();
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * @return true if the current CPU has the AVX2 instruction set.
     */
    public static boolean b2IsAVX2Available() {
        return b2IsAVX2Available_internal();
    }

    public static native boolean b2IsAVX2Available_internal();/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2IsAVX2Available();
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    public static int b2InternalAssert(BytePointer condition, BytePointer fileName, int lineNumber) {
        return b2InternalAssert_internal(condition.getPointer(), fileName.getPointer(), lineNumber);
    }

    public static native int b2InternalAssert_internal(long condition, long fileName, int lineNumber);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, lineNumber, 2, return 0);
    	return (jint)b2InternalAssert((const char *)condition, (const char *)fileName, (int)lineNumber);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the absolute number of system ticks. The value is platform specific.
     */
    public static long b2GetTicks() {
        return b2GetTicks_internal();
    }

    public static native long b2GetTicks_internal();/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jlong)b2GetTicks();
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the milliseconds passed from an initial tick value.
     */
    public static float b2GetMilliseconds(long ticks) {
        return b2GetMilliseconds_internal(ticks);
    }

    public static native float b2GetMilliseconds_internal(long ticks);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, uint64_t, ticks, 0, return 0);
    	return (jfloat)b2GetMilliseconds((uint64_t)ticks);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the milliseconds passed from an initial tick value. Resets the passed in value to the
     * current tick value.
     */
    public static float b2GetMillisecondsAndReset(UInt64Pointer ticks) {
        return b2GetMillisecondsAndReset_internal(ticks.getPointer());
    }

    public static native float b2GetMillisecondsAndReset_internal(long ticks);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2GetMillisecondsAndReset((uint64_t *)ticks);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Yield to be used in a busy loop.
     */
    public static void b2Yield() {
        b2Yield_internal();
    }

    public static native void b2Yield_internal();/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Yield();
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Simple djb2 hash function for determinism testing
     */
    public static long b2Hash(long hash, UBytePointer data, int count) {
        return b2Hash_internal(hash, data.getPointer(), count);
    }

    public static native long b2Hash_internal(long hash, long data, int count);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, count, 2, return 0);
    	CHECK_AND_THROW_C_TYPE(env, uint32_t, hash, 0, return 0);
    	return (jlong)b2Hash((uint32_t)hash, (const uint8_t *)data, (int)count);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Validate ray cast input data (NaN, etc)
     */
    public static boolean b2IsValidRay(b2RayCastInput.b2RayCastInputPointer input) {
        return b2IsValidRay_internal(input.getPointer());
    }

    public static native boolean b2IsValidRay_internal(long input);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2IsValidRay((const b2RayCastInput *)input);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Make a convex polygon from a convex hull. This will assert if the hull is not valid.
     * @warning Do not manually fill in the hull data, it must come directly from b2ComputeHull
     */
    public static b2Polygon b2MakePolygon(b2Hull.b2HullPointer hull, float radius) {
        return new b2Polygon(b2MakePolygon_internal(hull.getPointer(), radius, 0), true);
    }

    /**
     * Make a convex polygon from a convex hull. This will assert if the hull is not valid.
     * @warning Do not manually fill in the hull data, it must come directly from b2ComputeHull
     */
    public static void b2MakePolygon(b2Hull.b2HullPointer hull, float radius, b2Polygon _retPar) {
        b2MakePolygon_internal(hull.getPointer(), radius, _retPar.getPointer());
    }

    public static native long b2MakePolygon_internal(long hull, float radius, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Polygon* _ret = (b2Polygon*) (_retPar == 0 ? malloc(sizeof(b2Polygon)) : (void*)_retPar);
    	*_ret = b2MakePolygon((const b2Hull *)hull, (float)radius);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Make an offset convex polygon from a convex hull. This will assert if the hull is not valid.
     * @warning Do not manually fill in the hull data, it must come directly from b2ComputeHull
     */
    public static b2Polygon b2MakeOffsetPolygon(b2Hull.b2HullPointer hull, b2Vec2 position, b2Rot rotation) {
        return new b2Polygon(b2MakeOffsetPolygon_internal(hull.getPointer(), position.getPointer(), rotation.getPointer(), 0), true);
    }

    /**
     * Make an offset convex polygon from a convex hull. This will assert if the hull is not valid.
     * @warning Do not manually fill in the hull data, it must come directly from b2ComputeHull
     */
    public static void b2MakeOffsetPolygon(b2Hull.b2HullPointer hull, b2Vec2 position, b2Rot rotation, b2Polygon _retPar) {
        b2MakeOffsetPolygon_internal(hull.getPointer(), position.getPointer(), rotation.getPointer(), _retPar.getPointer());
    }

    public static native long b2MakeOffsetPolygon_internal(long hull, long position, long rotation, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Polygon* _ret = (b2Polygon*) (_retPar == 0 ? malloc(sizeof(b2Polygon)) : (void*)_retPar);
    	*_ret = b2MakeOffsetPolygon((const b2Hull *)hull, *(b2Vec2*)position, *(b2Rot*)rotation);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Make an offset convex polygon from a convex hull with a radius. This will assert if the hull is
     * not valid.
     * @warning Do not manually fill in the hull data, it must come directly from b2ComputeHull
     */
    public static b2Polygon b2MakeOffsetRoundedPolygon(b2Hull.b2HullPointer hull, b2Vec2 position, b2Rot rotation, float radius) {
        return new b2Polygon(b2MakeOffsetRoundedPolygon_internal(hull.getPointer(), position.getPointer(), rotation.getPointer(), radius, 0), true);
    }

    /**
     * Make an offset convex polygon from a convex hull with a radius. This will assert if the hull is
     * not valid.
     * @warning Do not manually fill in the hull data, it must come directly from b2ComputeHull
     */
    public static void b2MakeOffsetRoundedPolygon(b2Hull.b2HullPointer hull, b2Vec2 position, b2Rot rotation, float radius, b2Polygon _retPar) {
        b2MakeOffsetRoundedPolygon_internal(hull.getPointer(), position.getPointer(), rotation.getPointer(), radius, _retPar.getPointer());
    }

    public static native long b2MakeOffsetRoundedPolygon_internal(long hull, long position, long rotation, float radius, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Polygon* _ret = (b2Polygon*) (_retPar == 0 ? malloc(sizeof(b2Polygon)) : (void*)_retPar);
    	*_ret = b2MakeOffsetRoundedPolygon((const b2Hull *)hull, *(b2Vec2*)position, *(b2Rot*)rotation, (float)radius);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Make a square polygon, bypassing the need for a convex hull.
     * @param halfWidth the half-width
     */
    public static b2Polygon b2MakeSquare(float halfWidth) {
        return new b2Polygon(b2MakeSquare_internal(halfWidth, 0), true);
    }

    /**
     * Make a square polygon, bypassing the need for a convex hull.
     * @param halfWidth the half-width
     */
    public static void b2MakeSquare(float halfWidth, b2Polygon _retPar) {
        b2MakeSquare_internal(halfWidth, _retPar.getPointer());
    }

    public static native long b2MakeSquare_internal(float halfWidth, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Polygon* _ret = (b2Polygon*) (_retPar == 0 ? malloc(sizeof(b2Polygon)) : (void*)_retPar);
    	*_ret = b2MakeSquare((float)halfWidth);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Make a box (rectangle) polygon, bypassing the need for a convex hull.
     * @param halfWidth the half-width (x-axis)
     * @param halfHeight the half-height (y-axis)
     */
    public static b2Polygon b2MakeBox(float halfWidth, float halfHeight) {
        return new b2Polygon(b2MakeBox_internal(halfWidth, halfHeight, 0), true);
    }

    /**
     * Make a box (rectangle) polygon, bypassing the need for a convex hull.
     * @param halfWidth the half-width (x-axis)
     * @param halfHeight the half-height (y-axis)
     */
    public static void b2MakeBox(float halfWidth, float halfHeight, b2Polygon _retPar) {
        b2MakeBox_internal(halfWidth, halfHeight, _retPar.getPointer());
    }

    public static native long b2MakeBox_internal(float halfWidth, float halfHeight, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Polygon* _ret = (b2Polygon*) (_retPar == 0 ? malloc(sizeof(b2Polygon)) : (void*)_retPar);
    	*_ret = b2MakeBox((float)halfWidth, (float)halfHeight);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Make a rounded box, bypassing the need for a convex hull.
     * @param halfWidth the half-width (x-axis)
     * @param halfHeight the half-height (y-axis)
     * @param radius the radius of the rounded extension
     */
    public static b2Polygon b2MakeRoundedBox(float halfWidth, float halfHeight, float radius) {
        return new b2Polygon(b2MakeRoundedBox_internal(halfWidth, halfHeight, radius, 0), true);
    }

    /**
     * Make a rounded box, bypassing the need for a convex hull.
     * @param halfWidth the half-width (x-axis)
     * @param halfHeight the half-height (y-axis)
     * @param radius the radius of the rounded extension
     */
    public static void b2MakeRoundedBox(float halfWidth, float halfHeight, float radius, b2Polygon _retPar) {
        b2MakeRoundedBox_internal(halfWidth, halfHeight, radius, _retPar.getPointer());
    }

    public static native long b2MakeRoundedBox_internal(float halfWidth, float halfHeight, float radius, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Polygon* _ret = (b2Polygon*) (_retPar == 0 ? malloc(sizeof(b2Polygon)) : (void*)_retPar);
    	*_ret = b2MakeRoundedBox((float)halfWidth, (float)halfHeight, (float)radius);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Make an offset box, bypassing the need for a convex hull.
     * @param halfWidth the half-width (x-axis)
     * @param halfHeight the half-height (y-axis)
     * @param center the local center of the box
     * @param rotation the local rotation of the box
     */
    public static b2Polygon b2MakeOffsetBox(float halfWidth, float halfHeight, b2Vec2 center, b2Rot rotation) {
        return new b2Polygon(b2MakeOffsetBox_internal(halfWidth, halfHeight, center.getPointer(), rotation.getPointer(), 0), true);
    }

    /**
     * Make an offset box, bypassing the need for a convex hull.
     * @param halfWidth the half-width (x-axis)
     * @param halfHeight the half-height (y-axis)
     * @param center the local center of the box
     * @param rotation the local rotation of the box
     */
    public static void b2MakeOffsetBox(float halfWidth, float halfHeight, b2Vec2 center, b2Rot rotation, b2Polygon _retPar) {
        b2MakeOffsetBox_internal(halfWidth, halfHeight, center.getPointer(), rotation.getPointer(), _retPar.getPointer());
    }

    public static native long b2MakeOffsetBox_internal(float halfWidth, float halfHeight, long center, long rotation, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Polygon* _ret = (b2Polygon*) (_retPar == 0 ? malloc(sizeof(b2Polygon)) : (void*)_retPar);
    	*_ret = b2MakeOffsetBox((float)halfWidth, (float)halfHeight, *(b2Vec2*)center, *(b2Rot*)rotation);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Make an offset rounded box, bypassing the need for a convex hull.
     * @param halfWidth the half-width (x-axis)
     * @param halfHeight the half-height (y-axis)
     * @param center the local center of the box
     * @param rotation the local rotation of the box
     * @param radius the radius of the rounded extension
     */
    public static b2Polygon b2MakeOffsetRoundedBox(float halfWidth, float halfHeight, b2Vec2 center, b2Rot rotation, float radius) {
        return new b2Polygon(b2MakeOffsetRoundedBox_internal(halfWidth, halfHeight, center.getPointer(), rotation.getPointer(), radius, 0), true);
    }

    /**
     * Make an offset rounded box, bypassing the need for a convex hull.
     * @param halfWidth the half-width (x-axis)
     * @param halfHeight the half-height (y-axis)
     * @param center the local center of the box
     * @param rotation the local rotation of the box
     * @param radius the radius of the rounded extension
     */
    public static void b2MakeOffsetRoundedBox(float halfWidth, float halfHeight, b2Vec2 center, b2Rot rotation, float radius, b2Polygon _retPar) {
        b2MakeOffsetRoundedBox_internal(halfWidth, halfHeight, center.getPointer(), rotation.getPointer(), radius, _retPar.getPointer());
    }

    public static native long b2MakeOffsetRoundedBox_internal(float halfWidth, float halfHeight, long center, long rotation, float radius, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Polygon* _ret = (b2Polygon*) (_retPar == 0 ? malloc(sizeof(b2Polygon)) : (void*)_retPar);
    	*_ret = b2MakeOffsetRoundedBox((float)halfWidth, (float)halfHeight, *(b2Vec2*)center, *(b2Rot*)rotation, (float)radius);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Transform a polygon. This is useful for transferring a shape from one body to another.
     */
    public static b2Polygon b2TransformPolygon(b2Transform transform, b2Polygon.b2PolygonPointer polygon) {
        return new b2Polygon(b2TransformPolygon_internal(transform.getPointer(), polygon.getPointer(), 0), true);
    }

    /**
     * Transform a polygon. This is useful for transferring a shape from one body to another.
     */
    public static void b2TransformPolygon(b2Transform transform, b2Polygon.b2PolygonPointer polygon, b2Polygon _retPar) {
        b2TransformPolygon_internal(transform.getPointer(), polygon.getPointer(), _retPar.getPointer());
    }

    public static native long b2TransformPolygon_internal(long transform, long polygon, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Polygon* _ret = (b2Polygon*) (_retPar == 0 ? malloc(sizeof(b2Polygon)) : (void*)_retPar);
    	*_ret = b2TransformPolygon(*(b2Transform*)transform, (const b2Polygon *)polygon);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute mass properties of a circle
     */
    public static b2MassData b2ComputeCircleMass(b2Circle.b2CirclePointer shape, float density) {
        return new b2MassData(b2ComputeCircleMass_internal(shape.getPointer(), density, 0), true);
    }

    /**
     * Compute mass properties of a circle
     */
    public static void b2ComputeCircleMass(b2Circle.b2CirclePointer shape, float density, b2MassData _retPar) {
        b2ComputeCircleMass_internal(shape.getPointer(), density, _retPar.getPointer());
    }

    public static native long b2ComputeCircleMass_internal(long shape, float density, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2MassData* _ret = (b2MassData*) (_retPar == 0 ? malloc(sizeof(b2MassData)) : (void*)_retPar);
    	*_ret = b2ComputeCircleMass((const b2Circle *)shape, (float)density);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute mass properties of a capsule
     */
    public static b2MassData b2ComputeCapsuleMass(b2Capsule.b2CapsulePointer shape, float density) {
        return new b2MassData(b2ComputeCapsuleMass_internal(shape.getPointer(), density, 0), true);
    }

    /**
     * Compute mass properties of a capsule
     */
    public static void b2ComputeCapsuleMass(b2Capsule.b2CapsulePointer shape, float density, b2MassData _retPar) {
        b2ComputeCapsuleMass_internal(shape.getPointer(), density, _retPar.getPointer());
    }

    public static native long b2ComputeCapsuleMass_internal(long shape, float density, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2MassData* _ret = (b2MassData*) (_retPar == 0 ? malloc(sizeof(b2MassData)) : (void*)_retPar);
    	*_ret = b2ComputeCapsuleMass((const b2Capsule *)shape, (float)density);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute mass properties of a polygon
     */
    public static b2MassData b2ComputePolygonMass(b2Polygon.b2PolygonPointer shape, float density) {
        return new b2MassData(b2ComputePolygonMass_internal(shape.getPointer(), density, 0), true);
    }

    /**
     * Compute mass properties of a polygon
     */
    public static void b2ComputePolygonMass(b2Polygon.b2PolygonPointer shape, float density, b2MassData _retPar) {
        b2ComputePolygonMass_internal(shape.getPointer(), density, _retPar.getPointer());
    }

    public static native long b2ComputePolygonMass_internal(long shape, float density, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2MassData* _ret = (b2MassData*) (_retPar == 0 ? malloc(sizeof(b2MassData)) : (void*)_retPar);
    	*_ret = b2ComputePolygonMass((const b2Polygon *)shape, (float)density);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the bounding box of a transformed circle
     */
    public static b2AABB b2ComputeCircleBounds(b2Circle.b2CirclePointer shape, b2Transform transform) {
        return new b2AABB(b2ComputeCircleBounds_internal(shape.getPointer(), transform.getPointer(), 0), true);
    }

    /**
     * Compute the bounding box of a transformed circle
     */
    public static void b2ComputeCircleBounds(b2Circle.b2CirclePointer shape, b2Transform transform, b2AABB _retPar) {
        b2ComputeCircleBounds_internal(shape.getPointer(), transform.getPointer(), _retPar.getPointer());
    }

    public static native long b2ComputeCircleBounds_internal(long shape, long transform, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2AABB* _ret = (b2AABB*) (_retPar == 0 ? malloc(sizeof(b2AABB)) : (void*)_retPar);
    	*_ret = b2ComputeCircleBounds((const b2Circle *)shape, *(b2WorldTransform*)transform);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the bounding box of a transformed capsule
     */
    public static b2AABB b2ComputeCapsuleBounds(b2Capsule.b2CapsulePointer shape, b2Transform transform) {
        return new b2AABB(b2ComputeCapsuleBounds_internal(shape.getPointer(), transform.getPointer(), 0), true);
    }

    /**
     * Compute the bounding box of a transformed capsule
     */
    public static void b2ComputeCapsuleBounds(b2Capsule.b2CapsulePointer shape, b2Transform transform, b2AABB _retPar) {
        b2ComputeCapsuleBounds_internal(shape.getPointer(), transform.getPointer(), _retPar.getPointer());
    }

    public static native long b2ComputeCapsuleBounds_internal(long shape, long transform, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2AABB* _ret = (b2AABB*) (_retPar == 0 ? malloc(sizeof(b2AABB)) : (void*)_retPar);
    	*_ret = b2ComputeCapsuleBounds((const b2Capsule *)shape, *(b2WorldTransform*)transform);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the bounding box of a transformed polygon
     */
    public static b2AABB b2ComputePolygonBounds(b2Polygon.b2PolygonPointer shape, b2Transform transform) {
        return new b2AABB(b2ComputePolygonBounds_internal(shape.getPointer(), transform.getPointer(), 0), true);
    }

    /**
     * Compute the bounding box of a transformed polygon
     */
    public static void b2ComputePolygonBounds(b2Polygon.b2PolygonPointer shape, b2Transform transform, b2AABB _retPar) {
        b2ComputePolygonBounds_internal(shape.getPointer(), transform.getPointer(), _retPar.getPointer());
    }

    public static native long b2ComputePolygonBounds_internal(long shape, long transform, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2AABB* _ret = (b2AABB*) (_retPar == 0 ? malloc(sizeof(b2AABB)) : (void*)_retPar);
    	*_ret = b2ComputePolygonBounds((const b2Polygon *)shape, *(b2WorldTransform*)transform);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the bounding box of a transformed line segment
     */
    public static b2AABB b2ComputeSegmentBounds(b2Segment.b2SegmentPointer shape, b2Transform transform) {
        return new b2AABB(b2ComputeSegmentBounds_internal(shape.getPointer(), transform.getPointer(), 0), true);
    }

    /**
     * Compute the bounding box of a transformed line segment
     */
    public static void b2ComputeSegmentBounds(b2Segment.b2SegmentPointer shape, b2Transform transform, b2AABB _retPar) {
        b2ComputeSegmentBounds_internal(shape.getPointer(), transform.getPointer(), _retPar.getPointer());
    }

    public static native long b2ComputeSegmentBounds_internal(long shape, long transform, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2AABB* _ret = (b2AABB*) (_retPar == 0 ? malloc(sizeof(b2AABB)) : (void*)_retPar);
    	*_ret = b2ComputeSegmentBounds((const b2Segment *)shape, *(b2WorldTransform*)transform);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Test a point for overlap with a circle in local space
     */
    public static boolean b2PointInCircle(b2Circle.b2CirclePointer shape, b2Vec2 point) {
        return b2PointInCircle_internal(shape.getPointer(), point.getPointer());
    }

    public static native boolean b2PointInCircle_internal(long shape, long point);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2PointInCircle((const b2Circle *)shape, *(b2Vec2*)point);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Test a point for overlap with a capsule in local space
     */
    public static boolean b2PointInCapsule(b2Capsule.b2CapsulePointer shape, b2Vec2 point) {
        return b2PointInCapsule_internal(shape.getPointer(), point.getPointer());
    }

    public static native boolean b2PointInCapsule_internal(long shape, long point);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2PointInCapsule((const b2Capsule *)shape, *(b2Vec2*)point);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Test a point for overlap with a convex polygon in local space
     */
    public static boolean b2PointInPolygon(b2Polygon.b2PolygonPointer shape, b2Vec2 point) {
        return b2PointInPolygon_internal(shape.getPointer(), point.getPointer());
    }

    public static native boolean b2PointInPolygon_internal(long shape, long point);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2PointInPolygon((const b2Polygon *)shape, *(b2Vec2*)point);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Ray cast versus circle shape in local space.
     */
    public static b2CastOutput b2CastRayCircle(b2Circle.b2CirclePointer shape, b2RayCastInput.b2RayCastInputPointer input) {
        return new b2CastOutput(b2CastRayCircle_internal(shape.getPointer(), input.getPointer(), 0), true);
    }

    /**
     * Ray cast versus circle shape in local space.
     */
    public static void b2CastRayCircle(b2Circle.b2CirclePointer shape, b2RayCastInput.b2RayCastInputPointer input, b2CastOutput _retPar) {
        b2CastRayCircle_internal(shape.getPointer(), input.getPointer(), _retPar.getPointer());
    }

    public static native long b2CastRayCircle_internal(long shape, long input, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2CastOutput* _ret = (b2CastOutput*) (_retPar == 0 ? malloc(sizeof(b2CastOutput)) : (void*)_retPar);
    	*_ret = b2CastRayCircle((const b2Circle *)shape, (const b2RayCastInput *)input);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Ray cast versus capsule shape in local space.
     */
    public static b2CastOutput b2CastRayCapsule(b2Capsule.b2CapsulePointer shape, b2RayCastInput.b2RayCastInputPointer input) {
        return new b2CastOutput(b2CastRayCapsule_internal(shape.getPointer(), input.getPointer(), 0), true);
    }

    /**
     * Ray cast versus capsule shape in local space.
     */
    public static void b2CastRayCapsule(b2Capsule.b2CapsulePointer shape, b2RayCastInput.b2RayCastInputPointer input, b2CastOutput _retPar) {
        b2CastRayCapsule_internal(shape.getPointer(), input.getPointer(), _retPar.getPointer());
    }

    public static native long b2CastRayCapsule_internal(long shape, long input, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2CastOutput* _ret = (b2CastOutput*) (_retPar == 0 ? malloc(sizeof(b2CastOutput)) : (void*)_retPar);
    	*_ret = b2CastRayCapsule((const b2Capsule *)shape, (const b2RayCastInput *)input);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Ray cast versus segment shape in local space. Optionally treat the segment as one-sided with
     * hits from the left side being treated as a miss.
     */
    public static b2CastOutput b2CastRaySegment(b2Segment.b2SegmentPointer shape, b2RayCastInput.b2RayCastInputPointer input, boolean oneSided) {
        return new b2CastOutput(b2CastRaySegment_internal(shape.getPointer(), input.getPointer(), oneSided, 0), true);
    }

    /**
     * Ray cast versus segment shape in local space. Optionally treat the segment as one-sided with
     * hits from the left side being treated as a miss.
     */
    public static void b2CastRaySegment(b2Segment.b2SegmentPointer shape, b2RayCastInput.b2RayCastInputPointer input, boolean oneSided, b2CastOutput _retPar) {
        b2CastRaySegment_internal(shape.getPointer(), input.getPointer(), oneSided, _retPar.getPointer());
    }

    public static native long b2CastRaySegment_internal(long shape, long input, boolean oneSided, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, oneSided, 2, return 0);
    	b2CastOutput* _ret = (b2CastOutput*) (_retPar == 0 ? malloc(sizeof(b2CastOutput)) : (void*)_retPar);
    	*_ret = b2CastRaySegment((const b2Segment *)shape, (const b2RayCastInput *)input, (bool)oneSided);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Ray cast versus polygon shape in local space.
     */
    public static b2CastOutput b2CastRayPolygon(b2Polygon.b2PolygonPointer shape, b2RayCastInput.b2RayCastInputPointer input) {
        return new b2CastOutput(b2CastRayPolygon_internal(shape.getPointer(), input.getPointer(), 0), true);
    }

    /**
     * Ray cast versus polygon shape in local space.
     */
    public static void b2CastRayPolygon(b2Polygon.b2PolygonPointer shape, b2RayCastInput.b2RayCastInputPointer input, b2CastOutput _retPar) {
        b2CastRayPolygon_internal(shape.getPointer(), input.getPointer(), _retPar.getPointer());
    }

    public static native long b2CastRayPolygon_internal(long shape, long input, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2CastOutput* _ret = (b2CastOutput*) (_retPar == 0 ? malloc(sizeof(b2CastOutput)) : (void*)_retPar);
    	*_ret = b2CastRayPolygon((const b2Polygon *)shape, (const b2RayCastInput *)input);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Shape cast versus a circle.
     */
    public static b2CastOutput b2CastShapeCircle(b2Circle.b2CirclePointer shape, b2ShapeCastInput.b2ShapeCastInputPointer input) {
        return new b2CastOutput(b2CastShapeCircle_internal(shape.getPointer(), input.getPointer(), 0), true);
    }

    /**
     * Shape cast versus a circle.
     */
    public static void b2CastShapeCircle(b2Circle.b2CirclePointer shape, b2ShapeCastInput.b2ShapeCastInputPointer input, b2CastOutput _retPar) {
        b2CastShapeCircle_internal(shape.getPointer(), input.getPointer(), _retPar.getPointer());
    }

    public static native long b2CastShapeCircle_internal(long shape, long input, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2CastOutput* _ret = (b2CastOutput*) (_retPar == 0 ? malloc(sizeof(b2CastOutput)) : (void*)_retPar);
    	*_ret = b2CastShapeCircle((const b2Circle *)shape, (const b2ShapeCastInput *)input);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Shape cast versus a capsule.
     */
    public static b2CastOutput b2CastShapeCapsule(b2Capsule.b2CapsulePointer shape, b2ShapeCastInput.b2ShapeCastInputPointer input) {
        return new b2CastOutput(b2CastShapeCapsule_internal(shape.getPointer(), input.getPointer(), 0), true);
    }

    /**
     * Shape cast versus a capsule.
     */
    public static void b2CastShapeCapsule(b2Capsule.b2CapsulePointer shape, b2ShapeCastInput.b2ShapeCastInputPointer input, b2CastOutput _retPar) {
        b2CastShapeCapsule_internal(shape.getPointer(), input.getPointer(), _retPar.getPointer());
    }

    public static native long b2CastShapeCapsule_internal(long shape, long input, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2CastOutput* _ret = (b2CastOutput*) (_retPar == 0 ? malloc(sizeof(b2CastOutput)) : (void*)_retPar);
    	*_ret = b2CastShapeCapsule((const b2Capsule *)shape, (const b2ShapeCastInput *)input);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Shape cast versus a line segment.
     */
    public static b2CastOutput b2CastShapeSegment(b2Segment.b2SegmentPointer shape, b2ShapeCastInput.b2ShapeCastInputPointer input) {
        return new b2CastOutput(b2CastShapeSegment_internal(shape.getPointer(), input.getPointer(), 0), true);
    }

    /**
     * Shape cast versus a line segment.
     */
    public static void b2CastShapeSegment(b2Segment.b2SegmentPointer shape, b2ShapeCastInput.b2ShapeCastInputPointer input, b2CastOutput _retPar) {
        b2CastShapeSegment_internal(shape.getPointer(), input.getPointer(), _retPar.getPointer());
    }

    public static native long b2CastShapeSegment_internal(long shape, long input, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2CastOutput* _ret = (b2CastOutput*) (_retPar == 0 ? malloc(sizeof(b2CastOutput)) : (void*)_retPar);
    	*_ret = b2CastShapeSegment((const b2Segment *)shape, (const b2ShapeCastInput *)input);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Shape cast versus a convex polygon.
     */
    public static b2CastOutput b2CastShapePolygon(b2Polygon.b2PolygonPointer shape, b2ShapeCastInput.b2ShapeCastInputPointer input) {
        return new b2CastOutput(b2CastShapePolygon_internal(shape.getPointer(), input.getPointer(), 0), true);
    }

    /**
     * Shape cast versus a convex polygon.
     */
    public static void b2CastShapePolygon(b2Polygon.b2PolygonPointer shape, b2ShapeCastInput.b2ShapeCastInputPointer input, b2CastOutput _retPar) {
        b2CastShapePolygon_internal(shape.getPointer(), input.getPointer(), _retPar.getPointer());
    }

    public static native long b2CastShapePolygon_internal(long shape, long input, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2CastOutput* _ret = (b2CastOutput*) (_retPar == 0 ? malloc(sizeof(b2CastOutput)) : (void*)_retPar);
    	*_ret = b2CastShapePolygon((const b2Polygon *)shape, (const b2ShapeCastInput *)input);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the convex hull of a set of points. Returns an empty hull if it fails. Some failure
     * cases:
     * - all points very close together
     * - all points on a line
     * - less than 3 points
     * - more than B2_MAX_POLYGON_VERTICES points
     *
     * This welds close points and removes collinear points.
     * @warning Do not modify a hull once it has been computed
     */
    public static b2Hull b2ComputeHull(b2Vec2.b2Vec2Pointer points, int count) {
        return new b2Hull(b2ComputeHull_internal(points.getPointer(), count, 0), true);
    }

    /**
     * Compute the convex hull of a set of points. Returns an empty hull if it fails. Some failure
     * cases:
     * - all points very close together
     * - all points on a line
     * - less than 3 points
     * - more than B2_MAX_POLYGON_VERTICES points
     *
     * This welds close points and removes collinear points.
     * @warning Do not modify a hull once it has been computed
     */
    public static void b2ComputeHull(b2Vec2.b2Vec2Pointer points, int count, b2Hull _retPar) {
        b2ComputeHull_internal(points.getPointer(), count, _retPar.getPointer());
    }

    public static native long b2ComputeHull_internal(long points, int count, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, count, 1, return 0);
    	b2Hull* _ret = (b2Hull*) (_retPar == 0 ? malloc(sizeof(b2Hull)) : (void*)_retPar);
    	*_ret = b2ComputeHull((const b2Vec2 *)points, (int)count);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * This determines if a hull is valid. Checks for:
     * - convexity
     * - collinear points
     *
     * This is expensive and should not be called at runtime.
     */
    public static boolean b2ValidateHull(b2Hull.b2HullPointer hull) {
        return b2ValidateHull_internal(hull.getPointer());
    }

    public static native boolean b2ValidateHull_internal(long hull);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2ValidateHull((const b2Hull *)hull);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the distance between two line segments, clamping at the end points if needed.
     */
    public static b2SegmentDistanceResult b2ComputeSegmentDistance(b2Vec2 p1, b2Vec2 q1, b2Vec2 p2, b2Vec2 q2) {
        return new b2SegmentDistanceResult(b2ComputeSegmentDistance_internal(p1.getPointer(), q1.getPointer(), p2.getPointer(), q2.getPointer(), 0), true);
    }

    /**
     * Compute the distance between two line segments, clamping at the end points if needed.
     */
    public static void b2ComputeSegmentDistance(b2Vec2 p1, b2Vec2 q1, b2Vec2 p2, b2Vec2 q2, b2SegmentDistanceResult _retPar) {
        b2ComputeSegmentDistance_internal(p1.getPointer(), q1.getPointer(), p2.getPointer(), q2.getPointer(), _retPar.getPointer());
    }

    public static native long b2ComputeSegmentDistance_internal(long p1, long q1, long p2, long q2, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2SegmentDistanceResult* _ret = (b2SegmentDistanceResult*) (_retPar == 0 ? malloc(sizeof(b2SegmentDistanceResult)) : (void*)_retPar);
    	*_ret = b2ComputeSegmentDistance(*(b2Vec2*)p1, *(b2Vec2*)q1, *(b2Vec2*)p2, *(b2Vec2*)q2);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the closest points between two shapes represented as point clouds. b2SimplexCache cache
     * is input/output. On the first call set b2SimplexCache.count to zero. The underlying GJK
     * algorithm may be debugged by passing in debug simplexes and capacity. You may pass in NULL and 0
     * for these.
     */
    public static b2DistanceOutput b2ComputeShapeDistance(b2DistanceInput.b2DistanceInputPointer input, b2SimplexCache.b2SimplexCachePointer cache, b2Simplex.b2SimplexPointer simplexes, int simplexCapacity) {
        return new b2DistanceOutput(b2ComputeShapeDistance_internal(input.getPointer(), cache.getPointer(), simplexes.getPointer(), simplexCapacity, 0), true);
    }

    /**
     * Compute the closest points between two shapes represented as point clouds. b2SimplexCache cache
     * is input/output. On the first call set b2SimplexCache.count to zero. The underlying GJK
     * algorithm may be debugged by passing in debug simplexes and capacity. You may pass in NULL and 0
     * for these.
     */
    public static void b2ComputeShapeDistance(b2DistanceInput.b2DistanceInputPointer input, b2SimplexCache.b2SimplexCachePointer cache, b2Simplex.b2SimplexPointer simplexes, int simplexCapacity, b2DistanceOutput _retPar) {
        b2ComputeShapeDistance_internal(input.getPointer(), cache.getPointer(), simplexes.getPointer(), simplexCapacity, _retPar.getPointer());
    }

    public static native long b2ComputeShapeDistance_internal(long input, long cache, long simplexes, int simplexCapacity, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, simplexCapacity, 3, return 0);
    	b2DistanceOutput* _ret = (b2DistanceOutput*) (_retPar == 0 ? malloc(sizeof(b2DistanceOutput)) : (void*)_retPar);
    	*_ret = b2ComputeShapeDistance((const b2DistanceInput *)input, (b2SimplexCache *)cache, (b2Simplex *)simplexes, (int)simplexCapacity);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Perform a linear shape cast of shape B moving and shape A fixed. Determines the hit point,
     * normal, and translation fraction. The query runs in frame A, so the hit point and normal are
     * returned in frame A. Initially touching shapes return a zero fraction in the output.
     */
    public static b2CastOutput b2CastShape(b2ShapeCastPairInput.b2ShapeCastPairInputPointer input) {
        return new b2CastOutput(b2CastShape_internal(input.getPointer(), 0), true);
    }

    /**
     * Perform a linear shape cast of shape B moving and shape A fixed. Determines the hit point,
     * normal, and translation fraction. The query runs in frame A, so the hit point and normal are
     * returned in frame A. Initially touching shapes return a zero fraction in the output.
     */
    public static void b2CastShape(b2ShapeCastPairInput.b2ShapeCastPairInputPointer input, b2CastOutput _retPar) {
        b2CastShape_internal(input.getPointer(), _retPar.getPointer());
    }

    public static native long b2CastShape_internal(long input, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2CastOutput* _ret = (b2CastOutput*) (_retPar == 0 ? malloc(sizeof(b2CastOutput)) : (void*)_retPar);
    	*_ret = b2CastShape((const b2ShapeCastPairInput *)input);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Make a proxy for use in overlap, shape cast, and related functions. This is a deep copy of the
     * points.
     */
    public static b2ShapeProxy b2MakeProxy(b2Vec2.b2Vec2Pointer points, int count, float radius) {
        return new b2ShapeProxy(b2MakeProxy_internal(points.getPointer(), count, radius, 0), true);
    }

    /**
     * Make a proxy for use in overlap, shape cast, and related functions. This is a deep copy of the
     * points.
     */
    public static void b2MakeProxy(b2Vec2.b2Vec2Pointer points, int count, float radius, b2ShapeProxy _retPar) {
        b2MakeProxy_internal(points.getPointer(), count, radius, _retPar.getPointer());
    }

    public static native long b2MakeProxy_internal(long points, int count, float radius, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, count, 1, return 0);
    	b2ShapeProxy* _ret = (b2ShapeProxy*) (_retPar == 0 ? malloc(sizeof(b2ShapeProxy)) : (void*)_retPar);
    	*_ret = b2MakeProxy((const b2Vec2 *)points, (int)count, (float)radius);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Make a proxy with a transform. This is a deep copy of the points.
     */
    public static b2ShapeProxy b2MakeOffsetProxy(b2Vec2.b2Vec2Pointer points, int count, float radius, b2Vec2 position, b2Rot rotation) {
        return new b2ShapeProxy(b2MakeOffsetProxy_internal(points.getPointer(), count, radius, position.getPointer(), rotation.getPointer(), 0), true);
    }

    /**
     * Make a proxy with a transform. This is a deep copy of the points.
     */
    public static void b2MakeOffsetProxy(b2Vec2.b2Vec2Pointer points, int count, float radius, b2Vec2 position, b2Rot rotation, b2ShapeProxy _retPar) {
        b2MakeOffsetProxy_internal(points.getPointer(), count, radius, position.getPointer(), rotation.getPointer(), _retPar.getPointer());
    }

    public static native long b2MakeOffsetProxy_internal(long points, int count, float radius, long position, long rotation, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, count, 1, return 0);
    	b2ShapeProxy* _ret = (b2ShapeProxy*) (_retPar == 0 ? malloc(sizeof(b2ShapeProxy)) : (void*)_retPar);
    	*_ret = b2MakeOffsetProxy((const b2Vec2 *)points, (int)count, (float)radius, *(b2Vec2*)position, *(b2Rot*)rotation);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Evaluate the transform sweep at a specific time.
     */
    public static b2Transform b2GetSweepTransform(b2Sweep.b2SweepPointer sweep, float time) {
        return new b2Transform(b2GetSweepTransform_internal(sweep.getPointer(), time, 0), true);
    }

    /**
     * Evaluate the transform sweep at a specific time.
     */
    public static void b2GetSweepTransform(b2Sweep.b2SweepPointer sweep, float time, b2Transform _retPar) {
        b2GetSweepTransform_internal(sweep.getPointer(), time, _retPar.getPointer());
    }

    public static native long b2GetSweepTransform_internal(long sweep, float time, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Transform* _ret = (b2Transform*) (_retPar == 0 ? malloc(sizeof(b2Transform)) : (void*)_retPar);
    	*_ret = b2GetSweepTransform((const b2Sweep *)sweep, (float)time);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the upper bound on time before two shapes penetrate. Time is represented as a fraction
     * between [0,maxFraction]. This uses a swept separating axis and may miss some intermediate,
     * non-tunneling collisions. If you change the time interval, you should call this function again.
     */
    public static b2TOIOutput b2ComputeTimeOfImpact(b2TOIInput.b2TOIInputPointer input) {
        return new b2TOIOutput(b2ComputeTimeOfImpact_internal(input.getPointer(), 0), true);
    }

    /**
     * Compute the upper bound on time before two shapes penetrate. Time is represented as a fraction
     * between [0,maxFraction]. This uses a swept separating axis and may miss some intermediate,
     * non-tunneling collisions. If you change the time interval, you should call this function again.
     */
    public static void b2ComputeTimeOfImpact(b2TOIInput.b2TOIInputPointer input, b2TOIOutput _retPar) {
        b2ComputeTimeOfImpact_internal(input.getPointer(), _retPar.getPointer());
    }

    public static native long b2ComputeTimeOfImpact_internal(long input, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2TOIOutput* _ret = (b2TOIOutput*) (_retPar == 0 ? malloc(sizeof(b2TOIOutput)) : (void*)_retPar);
    	*_ret = b2ComputeTimeOfImpact((const b2TOIInput *)input);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the contact manifold between two circles
     */
    public static b2LocalManifold b2CollideCircles(b2Circle.b2CirclePointer circleA, b2Circle.b2CirclePointer circleB, b2Transform xf) {
        return new b2LocalManifold(b2CollideCircles_internal(circleA.getPointer(), circleB.getPointer(), xf.getPointer(), 0), true);
    }

    /**
     * Compute the contact manifold between two circles
     */
    public static void b2CollideCircles(b2Circle.b2CirclePointer circleA, b2Circle.b2CirclePointer circleB, b2Transform xf, b2LocalManifold _retPar) {
        b2CollideCircles_internal(circleA.getPointer(), circleB.getPointer(), xf.getPointer(), _retPar.getPointer());
    }

    public static native long b2CollideCircles_internal(long circleA, long circleB, long xf, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2LocalManifold* _ret = (b2LocalManifold*) (_retPar == 0 ? malloc(sizeof(b2LocalManifold)) : (void*)_retPar);
    	*_ret = b2CollideCircles((const b2Circle *)circleA, (const b2Circle *)circleB, *(b2Transform*)xf);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the contact manifold between a capsule and circle
     */
    public static b2LocalManifold b2CollideCapsuleAndCircle(b2Capsule.b2CapsulePointer capsuleA, b2Circle.b2CirclePointer circleB, b2Transform xf) {
        return new b2LocalManifold(b2CollideCapsuleAndCircle_internal(capsuleA.getPointer(), circleB.getPointer(), xf.getPointer(), 0), true);
    }

    /**
     * Compute the contact manifold between a capsule and circle
     */
    public static void b2CollideCapsuleAndCircle(b2Capsule.b2CapsulePointer capsuleA, b2Circle.b2CirclePointer circleB, b2Transform xf, b2LocalManifold _retPar) {
        b2CollideCapsuleAndCircle_internal(capsuleA.getPointer(), circleB.getPointer(), xf.getPointer(), _retPar.getPointer());
    }

    public static native long b2CollideCapsuleAndCircle_internal(long capsuleA, long circleB, long xf, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2LocalManifold* _ret = (b2LocalManifold*) (_retPar == 0 ? malloc(sizeof(b2LocalManifold)) : (void*)_retPar);
    	*_ret = b2CollideCapsuleAndCircle((const b2Capsule *)capsuleA, (const b2Circle *)circleB, *(b2Transform*)xf);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the contact manifold between a segment and a circle
     */
    public static b2LocalManifold b2CollideSegmentAndCircle(b2Segment.b2SegmentPointer segmentA, b2Circle.b2CirclePointer circleB, b2Transform xf) {
        return new b2LocalManifold(b2CollideSegmentAndCircle_internal(segmentA.getPointer(), circleB.getPointer(), xf.getPointer(), 0), true);
    }

    /**
     * Compute the contact manifold between a segment and a circle
     */
    public static void b2CollideSegmentAndCircle(b2Segment.b2SegmentPointer segmentA, b2Circle.b2CirclePointer circleB, b2Transform xf, b2LocalManifold _retPar) {
        b2CollideSegmentAndCircle_internal(segmentA.getPointer(), circleB.getPointer(), xf.getPointer(), _retPar.getPointer());
    }

    public static native long b2CollideSegmentAndCircle_internal(long segmentA, long circleB, long xf, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2LocalManifold* _ret = (b2LocalManifold*) (_retPar == 0 ? malloc(sizeof(b2LocalManifold)) : (void*)_retPar);
    	*_ret = b2CollideSegmentAndCircle((const b2Segment *)segmentA, (const b2Circle *)circleB, *(b2Transform*)xf);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the contact manifold between a polygon and a circle
     */
    public static b2LocalManifold b2CollidePolygonAndCircle(b2Polygon.b2PolygonPointer polygonA, b2Circle.b2CirclePointer circleB, b2Transform xf) {
        return new b2LocalManifold(b2CollidePolygonAndCircle_internal(polygonA.getPointer(), circleB.getPointer(), xf.getPointer(), 0), true);
    }

    /**
     * Compute the contact manifold between a polygon and a circle
     */
    public static void b2CollidePolygonAndCircle(b2Polygon.b2PolygonPointer polygonA, b2Circle.b2CirclePointer circleB, b2Transform xf, b2LocalManifold _retPar) {
        b2CollidePolygonAndCircle_internal(polygonA.getPointer(), circleB.getPointer(), xf.getPointer(), _retPar.getPointer());
    }

    public static native long b2CollidePolygonAndCircle_internal(long polygonA, long circleB, long xf, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2LocalManifold* _ret = (b2LocalManifold*) (_retPar == 0 ? malloc(sizeof(b2LocalManifold)) : (void*)_retPar);
    	*_ret = b2CollidePolygonAndCircle((const b2Polygon *)polygonA, (const b2Circle *)circleB, *(b2Transform*)xf);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the contact manifold between two capsules
     */
    public static b2LocalManifold b2CollideCapsules(b2Capsule.b2CapsulePointer capsuleA, b2Capsule.b2CapsulePointer capsuleB, b2Transform xf) {
        return new b2LocalManifold(b2CollideCapsules_internal(capsuleA.getPointer(), capsuleB.getPointer(), xf.getPointer(), 0), true);
    }

    /**
     * Compute the contact manifold between two capsules
     */
    public static void b2CollideCapsules(b2Capsule.b2CapsulePointer capsuleA, b2Capsule.b2CapsulePointer capsuleB, b2Transform xf, b2LocalManifold _retPar) {
        b2CollideCapsules_internal(capsuleA.getPointer(), capsuleB.getPointer(), xf.getPointer(), _retPar.getPointer());
    }

    public static native long b2CollideCapsules_internal(long capsuleA, long capsuleB, long xf, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2LocalManifold* _ret = (b2LocalManifold*) (_retPar == 0 ? malloc(sizeof(b2LocalManifold)) : (void*)_retPar);
    	*_ret = b2CollideCapsules((const b2Capsule *)capsuleA, (const b2Capsule *)capsuleB, *(b2Transform*)xf);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the contact manifold between a segment and a capsule
     */
    public static b2LocalManifold b2CollideSegmentAndCapsule(b2Segment.b2SegmentPointer segmentA, b2Capsule.b2CapsulePointer capsuleB, b2Transform xf) {
        return new b2LocalManifold(b2CollideSegmentAndCapsule_internal(segmentA.getPointer(), capsuleB.getPointer(), xf.getPointer(), 0), true);
    }

    /**
     * Compute the contact manifold between a segment and a capsule
     */
    public static void b2CollideSegmentAndCapsule(b2Segment.b2SegmentPointer segmentA, b2Capsule.b2CapsulePointer capsuleB, b2Transform xf, b2LocalManifold _retPar) {
        b2CollideSegmentAndCapsule_internal(segmentA.getPointer(), capsuleB.getPointer(), xf.getPointer(), _retPar.getPointer());
    }

    public static native long b2CollideSegmentAndCapsule_internal(long segmentA, long capsuleB, long xf, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2LocalManifold* _ret = (b2LocalManifold*) (_retPar == 0 ? malloc(sizeof(b2LocalManifold)) : (void*)_retPar);
    	*_ret = b2CollideSegmentAndCapsule((const b2Segment *)segmentA, (const b2Capsule *)capsuleB, *(b2Transform*)xf);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the contact manifold between a polygon and capsule
     */
    public static b2LocalManifold b2CollidePolygonAndCapsule(b2Polygon.b2PolygonPointer polygonA, b2Capsule.b2CapsulePointer capsuleB, b2Transform xf) {
        return new b2LocalManifold(b2CollidePolygonAndCapsule_internal(polygonA.getPointer(), capsuleB.getPointer(), xf.getPointer(), 0), true);
    }

    /**
     * Compute the contact manifold between a polygon and capsule
     */
    public static void b2CollidePolygonAndCapsule(b2Polygon.b2PolygonPointer polygonA, b2Capsule.b2CapsulePointer capsuleB, b2Transform xf, b2LocalManifold _retPar) {
        b2CollidePolygonAndCapsule_internal(polygonA.getPointer(), capsuleB.getPointer(), xf.getPointer(), _retPar.getPointer());
    }

    public static native long b2CollidePolygonAndCapsule_internal(long polygonA, long capsuleB, long xf, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2LocalManifold* _ret = (b2LocalManifold*) (_retPar == 0 ? malloc(sizeof(b2LocalManifold)) : (void*)_retPar);
    	*_ret = b2CollidePolygonAndCapsule((const b2Polygon *)polygonA, (const b2Capsule *)capsuleB, *(b2Transform*)xf);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the contact manifold between two polygons
     */
    public static b2LocalManifold b2CollidePolygons(b2Polygon.b2PolygonPointer polygonA, b2Polygon.b2PolygonPointer polygonB, b2Transform xf) {
        return new b2LocalManifold(b2CollidePolygons_internal(polygonA.getPointer(), polygonB.getPointer(), xf.getPointer(), 0), true);
    }

    /**
     * Compute the contact manifold between two polygons
     */
    public static void b2CollidePolygons(b2Polygon.b2PolygonPointer polygonA, b2Polygon.b2PolygonPointer polygonB, b2Transform xf, b2LocalManifold _retPar) {
        b2CollidePolygons_internal(polygonA.getPointer(), polygonB.getPointer(), xf.getPointer(), _retPar.getPointer());
    }

    public static native long b2CollidePolygons_internal(long polygonA, long polygonB, long xf, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2LocalManifold* _ret = (b2LocalManifold*) (_retPar == 0 ? malloc(sizeof(b2LocalManifold)) : (void*)_retPar);
    	*_ret = b2CollidePolygons((const b2Polygon *)polygonA, (const b2Polygon *)polygonB, *(b2Transform*)xf);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the contact manifold between a segment and a polygon
     */
    public static b2LocalManifold b2CollideSegmentAndPolygon(b2Segment.b2SegmentPointer segmentA, b2Polygon.b2PolygonPointer polygonB, b2Transform xf) {
        return new b2LocalManifold(b2CollideSegmentAndPolygon_internal(segmentA.getPointer(), polygonB.getPointer(), xf.getPointer(), 0), true);
    }

    /**
     * Compute the contact manifold between a segment and a polygon
     */
    public static void b2CollideSegmentAndPolygon(b2Segment.b2SegmentPointer segmentA, b2Polygon.b2PolygonPointer polygonB, b2Transform xf, b2LocalManifold _retPar) {
        b2CollideSegmentAndPolygon_internal(segmentA.getPointer(), polygonB.getPointer(), xf.getPointer(), _retPar.getPointer());
    }

    public static native long b2CollideSegmentAndPolygon_internal(long segmentA, long polygonB, long xf, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2LocalManifold* _ret = (b2LocalManifold*) (_retPar == 0 ? malloc(sizeof(b2LocalManifold)) : (void*)_retPar);
    	*_ret = b2CollideSegmentAndPolygon((const b2Segment *)segmentA, (const b2Polygon *)polygonB, *(b2Transform*)xf);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the contact manifold between a chain segment and a circle
     */
    public static b2LocalManifold b2CollideChainSegmentAndCircle(b2ChainSegment.b2ChainSegmentPointer segmentA, b2Circle.b2CirclePointer circleB, b2Transform xf) {
        return new b2LocalManifold(b2CollideChainSegmentAndCircle_internal(segmentA.getPointer(), circleB.getPointer(), xf.getPointer(), 0), true);
    }

    /**
     * Compute the contact manifold between a chain segment and a circle
     */
    public static void b2CollideChainSegmentAndCircle(b2ChainSegment.b2ChainSegmentPointer segmentA, b2Circle.b2CirclePointer circleB, b2Transform xf, b2LocalManifold _retPar) {
        b2CollideChainSegmentAndCircle_internal(segmentA.getPointer(), circleB.getPointer(), xf.getPointer(), _retPar.getPointer());
    }

    public static native long b2CollideChainSegmentAndCircle_internal(long segmentA, long circleB, long xf, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2LocalManifold* _ret = (b2LocalManifold*) (_retPar == 0 ? malloc(sizeof(b2LocalManifold)) : (void*)_retPar);
    	*_ret = b2CollideChainSegmentAndCircle((const b2ChainSegment *)segmentA, (const b2Circle *)circleB, *(b2Transform*)xf);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the contact manifold between a chain segment and a capsule
     */
    public static b2LocalManifold b2CollideChainSegmentAndCapsule(b2ChainSegment.b2ChainSegmentPointer segmentA, b2Capsule.b2CapsulePointer capsuleB, b2Transform xf, b2SimplexCache.b2SimplexCachePointer cache) {
        return new b2LocalManifold(b2CollideChainSegmentAndCapsule_internal(segmentA.getPointer(), capsuleB.getPointer(), xf.getPointer(), cache.getPointer(), 0), true);
    }

    /**
     * Compute the contact manifold between a chain segment and a capsule
     */
    public static void b2CollideChainSegmentAndCapsule(b2ChainSegment.b2ChainSegmentPointer segmentA, b2Capsule.b2CapsulePointer capsuleB, b2Transform xf, b2SimplexCache.b2SimplexCachePointer cache, b2LocalManifold _retPar) {
        b2CollideChainSegmentAndCapsule_internal(segmentA.getPointer(), capsuleB.getPointer(), xf.getPointer(), cache.getPointer(), _retPar.getPointer());
    }

    public static native long b2CollideChainSegmentAndCapsule_internal(long segmentA, long capsuleB, long xf, long cache, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2LocalManifold* _ret = (b2LocalManifold*) (_retPar == 0 ? malloc(sizeof(b2LocalManifold)) : (void*)_retPar);
    	*_ret = b2CollideChainSegmentAndCapsule((const b2ChainSegment *)segmentA, (const b2Capsule *)capsuleB, *(b2Transform*)xf, (b2SimplexCache *)cache);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the contact manifold between a chain segment and a rounded polygon
     */
    public static b2LocalManifold b2CollideChainSegmentAndPolygon(b2ChainSegment.b2ChainSegmentPointer segmentA, b2Polygon.b2PolygonPointer polygonB, b2Transform xf, b2SimplexCache.b2SimplexCachePointer cache) {
        return new b2LocalManifold(b2CollideChainSegmentAndPolygon_internal(segmentA.getPointer(), polygonB.getPointer(), xf.getPointer(), cache.getPointer(), 0), true);
    }

    /**
     * Compute the contact manifold between a chain segment and a rounded polygon
     */
    public static void b2CollideChainSegmentAndPolygon(b2ChainSegment.b2ChainSegmentPointer segmentA, b2Polygon.b2PolygonPointer polygonB, b2Transform xf, b2SimplexCache.b2SimplexCachePointer cache, b2LocalManifold _retPar) {
        b2CollideChainSegmentAndPolygon_internal(segmentA.getPointer(), polygonB.getPointer(), xf.getPointer(), cache.getPointer(), _retPar.getPointer());
    }

    public static native long b2CollideChainSegmentAndPolygon_internal(long segmentA, long polygonB, long xf, long cache, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2LocalManifold* _ret = (b2LocalManifold*) (_retPar == 0 ? malloc(sizeof(b2LocalManifold)) : (void*)_retPar);
    	*_ret = b2CollideChainSegmentAndPolygon((const b2ChainSegment *)segmentA, (const b2Polygon *)polygonB, *(b2Transform*)xf, (b2SimplexCache *)cache);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Constructing the tree initializes the node pool.
     */
    public static b2DynamicTree.b2DynamicTreePointer b2CreateDynamicTree(int proxyCapacity) {
        return new b2DynamicTree.b2DynamicTreePointer(b2CreateDynamicTree_internal(proxyCapacity), false);
    }

    /**
     * Constructing the tree initializes the node pool.
     */
    public static void b2CreateDynamicTree(int proxyCapacity, b2DynamicTree.b2DynamicTreePointer _retPar) {
        _retPar.setPointer(b2CreateDynamicTree_internal(proxyCapacity));
    }

    public static native long b2CreateDynamicTree_internal(int proxyCapacity);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, proxyCapacity, 0, return 0);
    	return (jlong)b2CreateDynamicTree((int)proxyCapacity);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Destroy the tree, freeing the node pool.
     */
    public static void b2DestroyDynamicTree(b2DynamicTree.b2DynamicTreePointer tree) {
        b2DestroyDynamicTree_internal(tree.getPointer());
    }

    public static native void b2DestroyDynamicTree_internal(long tree);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2DestroyDynamicTree((b2DynamicTree *)tree);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Create a proxy. Provide an AABB and a userData value.
     */
    public static int b2CreateTreeProxy(b2DynamicTree.b2DynamicTreePointer tree, b2AABB aabb, long categoryBits, long userData) {
        return b2CreateTreeProxy_internal(tree.getPointer(), aabb.getPointer(), categoryBits, userData);
    }

    public static native int b2CreateTreeProxy_internal(long tree, long aabb, long categoryBits, long userData);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, uint64_t, userData, 3, return 0);
    	CHECK_AND_THROW_C_TYPE(env, uint64_t, categoryBits, 2, return 0);
    	return (jint)b2CreateTreeProxy((b2DynamicTree *)tree, *(b2AABB*)aabb, (uint64_t)categoryBits, (uint64_t)userData);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Destroy a proxy. This asserts if the id is invalid.
     */
    public static void b2DestroyTreeProxy(b2DynamicTree.b2DynamicTreePointer tree, int proxyId) {
        b2DestroyTreeProxy_internal(tree.getPointer(), proxyId);
    }

    public static native void b2DestroyTreeProxy_internal(long tree, int proxyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, proxyId, 1, return);
    	b2DestroyTreeProxy((b2DynamicTree *)tree, (int)proxyId);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Move a proxy to a new AABB by removing and reinserting into the tree.
     */
    public static void b2DynamicTree_MoveProxy(b2DynamicTree.b2DynamicTreePointer tree, int proxyId, b2AABB aabb) {
        b2DynamicTree_MoveProxy_internal(tree.getPointer(), proxyId, aabb.getPointer());
    }

    public static native void b2DynamicTree_MoveProxy_internal(long tree, int proxyId, long aabb);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, proxyId, 1, return);
    	b2DynamicTree_MoveProxy((b2DynamicTree *)tree, (int)proxyId, *(b2AABB*)aabb);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Modify the category bits on a proxy.
     */
    public static void b2DynamicTree_SetCategoryBits(b2DynamicTree.b2DynamicTreePointer tree, int proxyId, long categoryBits) {
        b2DynamicTree_SetCategoryBits_internal(tree.getPointer(), proxyId, categoryBits);
    }

    public static native void b2DynamicTree_SetCategoryBits_internal(long tree, int proxyId, long categoryBits);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, uint64_t, categoryBits, 2, return);
    	CHECK_AND_THROW_C_TYPE(env, int, proxyId, 1, return);
    	b2DynamicTree_SetCategoryBits((b2DynamicTree *)tree, (int)proxyId, (uint64_t)categoryBits);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the category bits on a proxy.
     */
    public static long b2DynamicTree_GetCategoryBits(b2DynamicTree.b2DynamicTreePointer tree, int proxyId) {
        return b2DynamicTree_GetCategoryBits_internal(tree.getPointer(), proxyId);
    }

    public static native long b2DynamicTree_GetCategoryBits_internal(long tree, int proxyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, proxyId, 1, return 0);
    	return (jlong)b2DynamicTree_GetCategoryBits((b2DynamicTree *)tree, (int)proxyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Query an AABB for overlapping proxies. The callback is called for each proxy that overlaps the
     * supplied AABB.
     * @return performance data
     */
    public static b2TreeStats b2DynamicTree_OverlapAABB(b2DynamicTree.b2DynamicTreePointer tree, b2AABB aabb, long maskBits, ClosureObject<b2TreeQueryCallbackFcn> callback, VoidPointer context) {
        return new b2TreeStats(b2DynamicTree_OverlapAABB_internal(tree.getPointer(), aabb.getPointer(), maskBits, callback.getPointer(), context.getPointer(), 0), true);
    }

    /**
     * Query an AABB for overlapping proxies. The callback is called for each proxy that overlaps the
     * supplied AABB.
     * @return performance data
     */
    public static void b2DynamicTree_OverlapAABB(b2DynamicTree.b2DynamicTreePointer tree, b2AABB aabb, long maskBits, ClosureObject<b2TreeQueryCallbackFcn> callback, VoidPointer context, b2TreeStats _retPar) {
        b2DynamicTree_OverlapAABB_internal(tree.getPointer(), aabb.getPointer(), maskBits, callback.getPointer(), context.getPointer(), _retPar.getPointer());
    }

    public static native long b2DynamicTree_OverlapAABB_internal(long tree, long aabb, long maskBits, long callback, long context, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, uint64_t, maskBits, 2, return 0);
    	b2TreeStats* _ret = (b2TreeStats*) (_retPar == 0 ? malloc(sizeof(b2TreeStats)) : (void*)_retPar);
    	*_ret = b2DynamicTree_OverlapAABB((const b2DynamicTree *)tree, *(b2AABB*)aabb, (uint64_t)maskBits, (b2TreeQueryCallbackFcn *)callback, (void *)context);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Query an AABB for overlapping proxies. The callback is called for each proxy that overlaps the
     * supplied AABB. No filtering is performed.
     * @return performance data
     */
    public static b2TreeStats b2DynamicTree_OverlapAABBAll(b2DynamicTree.b2DynamicTreePointer tree, b2AABB aabb, ClosureObject<b2TreeQueryCallbackFcn> callback, VoidPointer context) {
        return new b2TreeStats(b2DynamicTree_OverlapAABBAll_internal(tree.getPointer(), aabb.getPointer(), callback.getPointer(), context.getPointer(), 0), true);
    }

    /**
     * Query an AABB for overlapping proxies. The callback is called for each proxy that overlaps the
     * supplied AABB. No filtering is performed.
     * @return performance data
     */
    public static void b2DynamicTree_OverlapAABBAll(b2DynamicTree.b2DynamicTreePointer tree, b2AABB aabb, ClosureObject<b2TreeQueryCallbackFcn> callback, VoidPointer context, b2TreeStats _retPar) {
        b2DynamicTree_OverlapAABBAll_internal(tree.getPointer(), aabb.getPointer(), callback.getPointer(), context.getPointer(), _retPar.getPointer());
    }

    public static native long b2DynamicTree_OverlapAABBAll_internal(long tree, long aabb, long callback, long context, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2TreeStats* _ret = (b2TreeStats*) (_retPar == 0 ? malloc(sizeof(b2TreeStats)) : (void*)_retPar);
    	*_ret = b2DynamicTree_OverlapAABBAll((const b2DynamicTree *)tree, *(b2AABB*)aabb, (b2TreeQueryCallbackFcn *)callback, (void *)context);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Ray cast against the proxies in the tree. This relies on the callback to perform an exact ray
     * cast in the case where the proxy contains a shape. The callback also performs any collision
     * filtering. This has performance roughly equal to k * log(n), where k is the number of collisions
     * and n is the number of proxies in the tree. Bit-wise filtering using mask bits can improve
     * performance in some scenarios. However, this filtering may be approximate, so the user should
     * still apply filtering to results.
     * @param tree the dynamic tree to ray cast
     * @param input the ray cast input data.
     * @param maskBits mask bits used to filter proxies.
     * @param callback a callback that is called for each proxy that is hit by the ray
     * @param context user context that is passed to the callback
     * @return performance data
     */
    public static b2TreeStats b2DynamicTree_CastRay(b2DynamicTree.b2DynamicTreePointer tree, b2RayCastInput.b2RayCastInputPointer input, long maskBits, ClosureObject<b2TreeRayCastCallbackFcn> callback, VoidPointer context) {
        return new b2TreeStats(b2DynamicTree_CastRay_internal(tree.getPointer(), input.getPointer(), maskBits, callback.getPointer(), context.getPointer(), 0), true);
    }

    /**
     * Ray cast against the proxies in the tree. This relies on the callback to perform an exact ray
     * cast in the case where the proxy contains a shape. The callback also performs any collision
     * filtering. This has performance roughly equal to k * log(n), where k is the number of collisions
     * and n is the number of proxies in the tree. Bit-wise filtering using mask bits can improve
     * performance in some scenarios. However, this filtering may be approximate, so the user should
     * still apply filtering to results.
     * @param tree the dynamic tree to ray cast
     * @param input the ray cast input data.
     * @param maskBits mask bits used to filter proxies.
     * @param callback a callback that is called for each proxy that is hit by the ray
     * @param context user context that is passed to the callback
     * @return performance data
     */
    public static void b2DynamicTree_CastRay(b2DynamicTree.b2DynamicTreePointer tree, b2RayCastInput.b2RayCastInputPointer input, long maskBits, ClosureObject<b2TreeRayCastCallbackFcn> callback, VoidPointer context, b2TreeStats _retPar) {
        b2DynamicTree_CastRay_internal(tree.getPointer(), input.getPointer(), maskBits, callback.getPointer(), context.getPointer(), _retPar.getPointer());
    }

    public static native long b2DynamicTree_CastRay_internal(long tree, long input, long maskBits, long callback, long context, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, uint64_t, maskBits, 2, return 0);
    	b2TreeStats* _ret = (b2TreeStats*) (_retPar == 0 ? malloc(sizeof(b2TreeStats)) : (void*)_retPar);
    	*_ret = b2DynamicTree_CastRay((const b2DynamicTree *)tree, (const b2RayCastInput *)input, (uint64_t)maskBits, (b2TreeRayCastCallbackFcn *)callback, (void *)context);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Cast a swept AABB through the tree. This has performance roughly equal to k * log(n), where k is
     * the number of collisions and n is the number of proxies in the tree.
     * @param tree the dynamic tree to cast through
     * @param input the AABB cast input. The box sweeps from its origin to origin + maxFraction *
     * translation.
     * @param maskBits filter bits: `bool accept = (maskBits & proxy->categoryBits) != 0;`
     * @param callback a callback that is called for each proxy the swept box may hit
     * @param context user context that is passed to the callback
     * @return performance data
     */
    public static b2TreeStats b2DynamicTree_CastBox(b2DynamicTree.b2DynamicTreePointer tree, b2BoxCastInput.b2BoxCastInputPointer input, long maskBits, ClosureObject<b2TreeBoxCastCallbackFcn> callback, VoidPointer context) {
        return new b2TreeStats(b2DynamicTree_CastBox_internal(tree.getPointer(), input.getPointer(), maskBits, callback.getPointer(), context.getPointer(), 0), true);
    }

    /**
     * Cast a swept AABB through the tree. This has performance roughly equal to k * log(n), where k is
     * the number of collisions and n is the number of proxies in the tree.
     * @param tree the dynamic tree to cast through
     * @param input the AABB cast input. The box sweeps from its origin to origin + maxFraction *
     * translation.
     * @param maskBits filter bits: `bool accept = (maskBits & proxy->categoryBits) != 0;`
     * @param callback a callback that is called for each proxy the swept box may hit
     * @param context user context that is passed to the callback
     * @return performance data
     */
    public static void b2DynamicTree_CastBox(b2DynamicTree.b2DynamicTreePointer tree, b2BoxCastInput.b2BoxCastInputPointer input, long maskBits, ClosureObject<b2TreeBoxCastCallbackFcn> callback, VoidPointer context, b2TreeStats _retPar) {
        b2DynamicTree_CastBox_internal(tree.getPointer(), input.getPointer(), maskBits, callback.getPointer(), context.getPointer(), _retPar.getPointer());
    }

    public static native long b2DynamicTree_CastBox_internal(long tree, long input, long maskBits, long callback, long context, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, uint64_t, maskBits, 2, return 0);
    	b2TreeStats* _ret = (b2TreeStats*) (_retPar == 0 ? malloc(sizeof(b2TreeStats)) : (void*)_retPar);
    	*_ret = b2DynamicTree_CastBox((const b2DynamicTree *)tree, (const b2BoxCastInput *)input, (uint64_t)maskBits, (b2TreeBoxCastCallbackFcn *)callback, (void *)context);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the height of the binary tree.
     */
    public static int b2DynamicTree_GetHeight(b2DynamicTree.b2DynamicTreePointer tree) {
        return b2DynamicTree_GetHeight_internal(tree.getPointer());
    }

    public static native int b2DynamicTree_GetHeight_internal(long tree);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jint)b2DynamicTree_GetHeight((const b2DynamicTree *)tree);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the ratio of the sum of the internal node areas to the root area.
     */
    public static float b2DynamicTree_GetAreaRatio(b2DynamicTree.b2DynamicTreePointer tree) {
        return b2DynamicTree_GetAreaRatio_internal(tree.getPointer());
    }

    public static native float b2DynamicTree_GetAreaRatio_internal(long tree);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2DynamicTree_GetAreaRatio((const b2DynamicTree *)tree);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the bounding box that contains the entire tree
     */
    public static b2AABB b2DynamicTree_GetRootBounds(b2DynamicTree.b2DynamicTreePointer tree) {
        return new b2AABB(b2DynamicTree_GetRootBounds_internal(tree.getPointer(), 0), true);
    }

    /**
     * Get the bounding box that contains the entire tree
     */
    public static void b2DynamicTree_GetRootBounds(b2DynamicTree.b2DynamicTreePointer tree, b2AABB _retPar) {
        b2DynamicTree_GetRootBounds_internal(tree.getPointer(), _retPar.getPointer());
    }

    public static native long b2DynamicTree_GetRootBounds_internal(long tree, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2AABB* _ret = (b2AABB*) (_retPar == 0 ? malloc(sizeof(b2AABB)) : (void*)_retPar);
    	*_ret = b2DynamicTree_GetRootBounds((const b2DynamicTree *)tree);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the number of proxies created
     */
    public static int b2DynamicTree_GetProxyCount(b2DynamicTree.b2DynamicTreePointer tree) {
        return b2DynamicTree_GetProxyCount_internal(tree.getPointer());
    }

    public static native int b2DynamicTree_GetProxyCount_internal(long tree);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jint)b2DynamicTree_GetProxyCount((const b2DynamicTree *)tree);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the number of bytes used by this tree
     */
    public static long b2DynamicTree_GetByteCount(b2DynamicTree.b2DynamicTreePointer tree) {
        return b2DynamicTree_GetByteCount_internal(tree.getPointer());
    }

    public static native long b2DynamicTree_GetByteCount_internal(long tree);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jlong)b2DynamicTree_GetByteCount((const b2DynamicTree *)tree);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get proxy user data
     */
    public static long b2DynamicTree_GetUserData(b2DynamicTree.b2DynamicTreePointer tree, int proxyId) {
        return b2DynamicTree_GetUserData_internal(tree.getPointer(), proxyId);
    }

    public static native long b2DynamicTree_GetUserData_internal(long tree, int proxyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, proxyId, 1, return 0);
    	return (jlong)b2DynamicTree_GetUserData((const b2DynamicTree *)tree, (int)proxyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the AABB of a proxy
     */
    public static b2AABB b2DynamicTree_GetProxyBounds(b2DynamicTree.b2DynamicTreePointer tree, int proxyId) {
        return new b2AABB(b2DynamicTree_GetProxyBounds_internal(tree.getPointer(), proxyId, 0), true);
    }

    /**
     * Get the AABB of a proxy
     */
    public static void b2DynamicTree_GetProxyBounds(b2DynamicTree.b2DynamicTreePointer tree, int proxyId, b2AABB _retPar) {
        b2DynamicTree_GetProxyBounds_internal(tree.getPointer(), proxyId, _retPar.getPointer());
    }

    public static native long b2DynamicTree_GetProxyBounds_internal(long tree, int proxyId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, proxyId, 1, return 0);
    	b2AABB* _ret = (b2AABB*) (_retPar == 0 ? malloc(sizeof(b2AABB)) : (void*)_retPar);
    	*_ret = b2DynamicTree_GetProxyBounds((const b2DynamicTree *)tree, (int)proxyId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Validate the tree.
     */
    public static void b2DynamicTree_Validate(b2DynamicTree.b2DynamicTreePointer tree) {
        b2DynamicTree_Validate_internal(tree.getPointer());
    }

    public static native void b2DynamicTree_Validate_internal(long tree);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2DynamicTree_Validate((const b2DynamicTree *)tree);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Solves the position of a mover that satisfies the given collision planes.
     * @param targetDelta the desired translation from the position used to generate the collision
     * planes
     * @param planes the collision planes
     * @param count the number of collision planes
     */
    public static b2PlaneSolverResult b2SolvePlanes(b2Vec2 targetDelta, b2CollisionPlane.b2CollisionPlanePointer planes, int count) {
        return new b2PlaneSolverResult(b2SolvePlanes_internal(targetDelta.getPointer(), planes.getPointer(), count, 0), true);
    }

    /**
     * Solves the position of a mover that satisfies the given collision planes.
     * @param targetDelta the desired translation from the position used to generate the collision
     * planes
     * @param planes the collision planes
     * @param count the number of collision planes
     */
    public static void b2SolvePlanes(b2Vec2 targetDelta, b2CollisionPlane.b2CollisionPlanePointer planes, int count, b2PlaneSolverResult _retPar) {
        b2SolvePlanes_internal(targetDelta.getPointer(), planes.getPointer(), count, _retPar.getPointer());
    }

    public static native long b2SolvePlanes_internal(long targetDelta, long planes, int count, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, count, 2, return 0);
    	b2PlaneSolverResult* _ret = (b2PlaneSolverResult*) (_retPar == 0 ? malloc(sizeof(b2PlaneSolverResult)) : (void*)_retPar);
    	*_ret = b2SolvePlanes(*(b2Vec2*)targetDelta, (b2CollisionPlane *)planes, (int)count);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Clips the velocity against the given collision planes. Planes with zero push or clipVelocity set
     * to false are skipped.
     */
    public static b2Vec2 b2ClipVector(b2Vec2 vector, b2CollisionPlane.b2CollisionPlanePointer planes, int count) {
        return new b2Vec2(b2ClipVector_internal(vector.getPointer(), planes.getPointer(), count, 0), true);
    }

    /**
     * Clips the velocity against the given collision planes. Planes with zero push or clipVelocity set
     * to false are skipped.
     */
    public static void b2ClipVector(b2Vec2 vector, b2CollisionPlane.b2CollisionPlanePointer planes, int count, b2Vec2 _retPar) {
        b2ClipVector_internal(vector.getPointer(), planes.getPointer(), count, _retPar.getPointer());
    }

    public static native long b2ClipVector_internal(long vector, long planes, int count, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, count, 2, return 0);
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2ClipVector(*(b2Vec2*)vector, (const b2CollisionPlane *)planes, (int)count);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Is this a valid number? Not NaN or infinity.
     */
    public static boolean b2IsValidFloat(float a) {
        return b2IsValidFloat_internal(a);
    }

    public static native boolean b2IsValidFloat_internal(float a);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2IsValidFloat((float)a);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Is this a valid vector? Not NaN or infinity.
     */
    public static boolean b2IsValidVec2(b2Vec2 v) {
        return b2IsValidVec2_internal(v.getPointer());
    }

    public static native boolean b2IsValidVec2_internal(long v);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2IsValidVec2(*(b2Vec2*)v);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Is this a valid rotation? Not NaN or infinity. Is normalized.
     */
    public static boolean b2IsValidRot(b2Rot q) {
        return b2IsValidRot_internal(q.getPointer());
    }

    public static native boolean b2IsValidRot_internal(long q);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2IsValidRot(*(b2Rot*)q);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Is this a valid transform? Not NaN or infinity. Rotation is normalized.
     */
    public static boolean b2IsValidTransform(b2Transform t) {
        return b2IsValidTransform_internal(t.getPointer());
    }

    public static native boolean b2IsValidTransform_internal(long t);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2IsValidTransform(*(b2Transform*)t);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Is this a valid bounding box? Not NaN or infinity. Upper bound greater than or equal to lower
     * bound.
     */
    public static boolean b2IsValidAABB(b2AABB aabb) {
        return b2IsValidAABB_internal(aabb.getPointer());
    }

    public static native boolean b2IsValidAABB_internal(long aabb);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2IsValidAABB(*(b2AABB*)aabb);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Is this a valid plane? Normal is a unit vector. Not NaN or infinity.
     */
    public static boolean b2IsValidPlane(b2Plane a) {
        return b2IsValidPlane_internal(a.getPointer());
    }

    public static native boolean b2IsValidPlane_internal(long a);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2IsValidPlane(*(b2Plane*)a);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Is this a valid world position? Not NaN or infinity.
     */
    public static boolean b2IsValidPos(b2Vec2 p) {
        return b2IsValidPos_internal(p.getPointer());
    }

    public static native boolean b2IsValidPos_internal(long p);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2IsValidPos(*(b2Pos*)p);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Is this a valid world transform? Not NaN or infinity. Rotation is normalized.
     */
    public static boolean b2IsValidWorldTransform(b2Transform t) {
        return b2IsValidWorldTransform_internal(t.getPointer());
    }

    public static native boolean b2IsValidWorldTransform_internal(long t);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2IsValidWorldTransform(*(b2WorldTransform*)t);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * @return the minimum of two integers
     */
    public static int b2MinInt(int a, int b) {
        return b2MinInt_internal(a, b);
    }

    public static native int b2MinInt_internal(int a, int b);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, b, 1, return 0);
    	CHECK_AND_THROW_C_TYPE(env, int, a, 0, return 0);
    	return (jint)b2MinInt((int)a, (int)b);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * @return the maximum of two integers
     */
    public static int b2MaxInt(int a, int b) {
        return b2MaxInt_internal(a, b);
    }

    public static native int b2MaxInt_internal(int a, int b);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, b, 1, return 0);
    	CHECK_AND_THROW_C_TYPE(env, int, a, 0, return 0);
    	return (jint)b2MaxInt((int)a, (int)b);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * @return the absolute value of an integer
     */
    public static int b2AbsInt(int a) {
        return b2AbsInt_internal(a);
    }

    public static native int b2AbsInt_internal(int a);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, a, 0, return 0);
    	return (jint)b2AbsInt((int)a);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * @return an integer clamped between a lower and upper bound
     */
    public static int b2ClampInt(int a, int lower, int upper) {
        return b2ClampInt_internal(a, lower, upper);
    }

    public static native int b2ClampInt_internal(int a, int lower, int upper);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, upper, 2, return 0);
    	CHECK_AND_THROW_C_TYPE(env, int, lower, 1, return 0);
    	CHECK_AND_THROW_C_TYPE(env, int, a, 0, return 0);
    	return (jint)b2ClampInt((int)a, (int)lower, (int)upper);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * https://en.wikipedia.org/wiki/Floor_and_ceiling_functions
     */
    public static int b2CeilingInt(int numerator, int denominator) {
        return b2CeilingInt_internal(numerator, denominator);
    }

    public static native int b2CeilingInt_internal(int numerator, int denominator);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, denominator, 1, return 0);
    	CHECK_AND_THROW_C_TYPE(env, int, numerator, 0, return 0);
    	return (jint)b2CeilingInt((int)numerator, (int)denominator);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * @return the minimum of two floats
     */
    public static float b2MinFloat(float a, float b) {
        return b2MinFloat_internal(a, b);
    }

    public static native float b2MinFloat_internal(float a, float b);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2MinFloat((float)a, (float)b);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * @return the maximum of two floats
     */
    public static float b2MaxFloat(float a, float b) {
        return b2MaxFloat_internal(a, b);
    }

    public static native float b2MaxFloat_internal(float a, float b);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2MaxFloat((float)a, (float)b);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * @return the absolute value of a float
     */
    public static float b2AbsFloat(float a) {
        return b2AbsFloat_internal(a);
    }

    public static native float b2AbsFloat_internal(float a);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2AbsFloat((float)a);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * @return a float clamped between a lower and upper bound
     */
    public static float b2ClampFloat(float a, float lower, float upper) {
        return b2ClampFloat_internal(a, lower, upper);
    }

    public static native float b2ClampFloat_internal(float a, float lower, float upper);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2ClampFloat((float)a, (float)lower, (float)upper);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute an approximate arctangent in the range [-pi, pi] This is hand coded for cross-platform
     * determinism. The atan2f function in the standard library is not cross-platform deterministic.
     * Accurate to around 0.0023 degrees
     */
    public static float b2Atan2(float y, float x) {
        return b2Atan2_internal(y, x);
    }

    public static native float b2Atan2_internal(float y, float x);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Atan2((float)y, (float)x);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the cosine and sine of an angle in radians. Implemented for cross-platform determinism.
     */
    public static b2CosSin b2ComputeCosSin(float radians) {
        return new b2CosSin(b2ComputeCosSin_internal(radians, 0), true);
    }

    /**
     * Compute the cosine and sine of an angle in radians. Implemented for cross-platform determinism.
     */
    public static void b2ComputeCosSin(float radians, b2CosSin _retPar) {
        b2ComputeCosSin_internal(radians, _retPar.getPointer());
    }

    public static native long b2ComputeCosSin_internal(float radians, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2CosSin* _ret = (b2CosSin*) (_retPar == 0 ? malloc(sizeof(b2CosSin)) : (void*)_retPar);
    	*_ret = b2ComputeCosSin((float)radians);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Vector dot product
     */
    public static float b2Dot(b2Vec2 a, b2Vec2 b) {
        return b2Dot_internal(a.getPointer(), b.getPointer());
    }

    public static native float b2Dot_internal(long a, long b);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Dot(*(b2Vec2*)a, *(b2Vec2*)b);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Vector cross product. In 2D this yields a scalar.
     */
    public static float b2Cross(b2Vec2 a, b2Vec2 b) {
        return b2Cross_internal(a.getPointer(), b.getPointer());
    }

    public static native float b2Cross_internal(long a, long b);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Cross(*(b2Vec2*)a, *(b2Vec2*)b);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Perform the cross product on a vector and a scalar. In 2D this produces a vector.
     */
    public static b2Vec2 b2CrossVS(b2Vec2 v, float s) {
        return new b2Vec2(b2CrossVS_internal(v.getPointer(), s, 0), true);
    }

    /**
     * Perform the cross product on a vector and a scalar. In 2D this produces a vector.
     */
    public static void b2CrossVS(b2Vec2 v, float s, b2Vec2 _retPar) {
        b2CrossVS_internal(v.getPointer(), s, _retPar.getPointer());
    }

    public static native long b2CrossVS_internal(long v, float s, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2CrossVS(*(b2Vec2*)v, (float)s);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Perform the cross product on a scalar and a vector. In 2D this produces a vector.
     */
    public static b2Vec2 b2CrossSV(float s, b2Vec2 v) {
        return new b2Vec2(b2CrossSV_internal(s, v.getPointer(), 0), true);
    }

    /**
     * Perform the cross product on a scalar and a vector. In 2D this produces a vector.
     */
    public static void b2CrossSV(float s, b2Vec2 v, b2Vec2 _retPar) {
        b2CrossSV_internal(s, v.getPointer(), _retPar.getPointer());
    }

    public static native long b2CrossSV_internal(float s, long v, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2CrossSV((float)s, *(b2Vec2*)v);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get a left pointing perpendicular vector. Equivalent to b2CrossSV(1.0f, v)
     */
    public static b2Vec2 b2LeftPerp(b2Vec2 v) {
        return new b2Vec2(b2LeftPerp_internal(v.getPointer(), 0), true);
    }

    /**
     * Get a left pointing perpendicular vector. Equivalent to b2CrossSV(1.0f, v)
     */
    public static void b2LeftPerp(b2Vec2 v, b2Vec2 _retPar) {
        b2LeftPerp_internal(v.getPointer(), _retPar.getPointer());
    }

    public static native long b2LeftPerp_internal(long v, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2LeftPerp(*(b2Vec2*)v);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get a right pointing perpendicular vector. Equivalent to b2CrossVS(v, 1.0f)
     */
    public static b2Vec2 b2RightPerp(b2Vec2 v) {
        return new b2Vec2(b2RightPerp_internal(v.getPointer(), 0), true);
    }

    /**
     * Get a right pointing perpendicular vector. Equivalent to b2CrossVS(v, 1.0f)
     */
    public static void b2RightPerp(b2Vec2 v, b2Vec2 _retPar) {
        b2RightPerp_internal(v.getPointer(), _retPar.getPointer());
    }

    public static native long b2RightPerp_internal(long v, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2RightPerp(*(b2Vec2*)v);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Vector addition
     */
    public static b2Vec2 b2Add(b2Vec2 a, b2Vec2 b) {
        return new b2Vec2(b2Add_internal(a.getPointer(), b.getPointer(), 0), true);
    }

    /**
     * Vector addition
     */
    public static void b2Add(b2Vec2 a, b2Vec2 b, b2Vec2 _retPar) {
        b2Add_internal(a.getPointer(), b.getPointer(), _retPar.getPointer());
    }

    public static native long b2Add_internal(long a, long b, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2Add(*(b2Vec2*)a, *(b2Vec2*)b);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Vector subtraction
     */
    public static b2Vec2 b2Sub(b2Vec2 a, b2Vec2 b) {
        return new b2Vec2(b2Sub_internal(a.getPointer(), b.getPointer(), 0), true);
    }

    /**
     * Vector subtraction
     */
    public static void b2Sub(b2Vec2 a, b2Vec2 b, b2Vec2 _retPar) {
        b2Sub_internal(a.getPointer(), b.getPointer(), _retPar.getPointer());
    }

    public static native long b2Sub_internal(long a, long b, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2Sub(*(b2Vec2*)a, *(b2Vec2*)b);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Vector negation
     */
    public static b2Vec2 b2Neg(b2Vec2 a) {
        return new b2Vec2(b2Neg_internal(a.getPointer(), 0), true);
    }

    /**
     * Vector negation
     */
    public static void b2Neg(b2Vec2 a, b2Vec2 _retPar) {
        b2Neg_internal(a.getPointer(), _retPar.getPointer());
    }

    public static native long b2Neg_internal(long a, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2Neg(*(b2Vec2*)a);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Vector linear interpolation
     * https://fgiesen.wordpress.com/2012/08/15/linear-interpolation-past-present-and-future/
     */
    public static b2Vec2 b2Lerp(b2Vec2 a, b2Vec2 b, float t) {
        return new b2Vec2(b2Lerp_internal(a.getPointer(), b.getPointer(), t, 0), true);
    }

    /**
     * Vector linear interpolation
     * https://fgiesen.wordpress.com/2012/08/15/linear-interpolation-past-present-and-future/
     */
    public static void b2Lerp(b2Vec2 a, b2Vec2 b, float t, b2Vec2 _retPar) {
        b2Lerp_internal(a.getPointer(), b.getPointer(), t, _retPar.getPointer());
    }

    public static native long b2Lerp_internal(long a, long b, float t, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2Lerp(*(b2Vec2*)a, *(b2Vec2*)b, (float)t);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Component-wise multiplication
     */
    public static b2Vec2 b2Mul(b2Vec2 a, b2Vec2 b) {
        return new b2Vec2(b2Mul_internal(a.getPointer(), b.getPointer(), 0), true);
    }

    /**
     * Component-wise multiplication
     */
    public static void b2Mul(b2Vec2 a, b2Vec2 b, b2Vec2 _retPar) {
        b2Mul_internal(a.getPointer(), b.getPointer(), _retPar.getPointer());
    }

    public static native long b2Mul_internal(long a, long b, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2Mul(*(b2Vec2*)a, *(b2Vec2*)b);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Multiply a scalar and vector
     */
    public static b2Vec2 b2MulSV(float s, b2Vec2 v) {
        return new b2Vec2(b2MulSV_internal(s, v.getPointer(), 0), true);
    }

    /**
     * Multiply a scalar and vector
     */
    public static void b2MulSV(float s, b2Vec2 v, b2Vec2 _retPar) {
        b2MulSV_internal(s, v.getPointer(), _retPar.getPointer());
    }

    public static native long b2MulSV_internal(float s, long v, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2MulSV((float)s, *(b2Vec2*)v);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * a + s * b
     */
    public static b2Vec2 b2MulAdd(b2Vec2 a, float s, b2Vec2 b) {
        return new b2Vec2(b2MulAdd_internal(a.getPointer(), s, b.getPointer(), 0), true);
    }

    /**
     * a + s * b
     */
    public static void b2MulAdd(b2Vec2 a, float s, b2Vec2 b, b2Vec2 _retPar) {
        b2MulAdd_internal(a.getPointer(), s, b.getPointer(), _retPar.getPointer());
    }

    public static native long b2MulAdd_internal(long a, float s, long b, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2MulAdd(*(b2Vec2*)a, (float)s, *(b2Vec2*)b);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * a - s * b
     */
    public static b2Vec2 b2MulSub(b2Vec2 a, float s, b2Vec2 b) {
        return new b2Vec2(b2MulSub_internal(a.getPointer(), s, b.getPointer(), 0), true);
    }

    /**
     * a - s * b
     */
    public static void b2MulSub(b2Vec2 a, float s, b2Vec2 b, b2Vec2 _retPar) {
        b2MulSub_internal(a.getPointer(), s, b.getPointer(), _retPar.getPointer());
    }

    public static native long b2MulSub_internal(long a, float s, long b, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2MulSub(*(b2Vec2*)a, (float)s, *(b2Vec2*)b);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Component-wise absolute vector
     */
    public static b2Vec2 b2Abs(b2Vec2 a) {
        return new b2Vec2(b2Abs_internal(a.getPointer(), 0), true);
    }

    /**
     * Component-wise absolute vector
     */
    public static void b2Abs(b2Vec2 a, b2Vec2 _retPar) {
        b2Abs_internal(a.getPointer(), _retPar.getPointer());
    }

    public static native long b2Abs_internal(long a, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2Abs(*(b2Vec2*)a);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Component-wise minimum vector
     */
    public static b2Vec2 b2Min(b2Vec2 a, b2Vec2 b) {
        return new b2Vec2(b2Min_internal(a.getPointer(), b.getPointer(), 0), true);
    }

    /**
     * Component-wise minimum vector
     */
    public static void b2Min(b2Vec2 a, b2Vec2 b, b2Vec2 _retPar) {
        b2Min_internal(a.getPointer(), b.getPointer(), _retPar.getPointer());
    }

    public static native long b2Min_internal(long a, long b, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2Min(*(b2Vec2*)a, *(b2Vec2*)b);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Component-wise maximum vector
     */
    public static b2Vec2 b2Max(b2Vec2 a, b2Vec2 b) {
        return new b2Vec2(b2Max_internal(a.getPointer(), b.getPointer(), 0), true);
    }

    /**
     * Component-wise maximum vector
     */
    public static void b2Max(b2Vec2 a, b2Vec2 b, b2Vec2 _retPar) {
        b2Max_internal(a.getPointer(), b.getPointer(), _retPar.getPointer());
    }

    public static native long b2Max_internal(long a, long b, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2Max(*(b2Vec2*)a, *(b2Vec2*)b);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Component-wise clamp vector v into the range [a, b]
     */
    public static b2Vec2 b2Clamp(b2Vec2 v, b2Vec2 a, b2Vec2 b) {
        return new b2Vec2(b2Clamp_internal(v.getPointer(), a.getPointer(), b.getPointer(), 0), true);
    }

    /**
     * Component-wise clamp vector v into the range [a, b]
     */
    public static void b2Clamp(b2Vec2 v, b2Vec2 a, b2Vec2 b, b2Vec2 _retPar) {
        b2Clamp_internal(v.getPointer(), a.getPointer(), b.getPointer(), _retPar.getPointer());
    }

    public static native long b2Clamp_internal(long v, long a, long b, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2Clamp(*(b2Vec2*)v, *(b2Vec2*)a, *(b2Vec2*)b);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the length of this vector (the norm)
     */
    public static float b2Length(b2Vec2 v) {
        return b2Length_internal(v.getPointer());
    }

    public static native float b2Length_internal(long v);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Length(*(b2Vec2*)v);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the distance between two points
     */
    public static float b2Distance(b2Vec2 a, b2Vec2 b) {
        return b2Distance_internal(a.getPointer(), b.getPointer());
    }

    public static native float b2Distance_internal(long a, long b);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Distance(*(b2Vec2*)a, *(b2Vec2*)b);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Convert a vector into a unit vector if possible, otherwise returns the zero vector.
     */
    public static b2Vec2 b2Normalize(b2Vec2 a) {
        return new b2Vec2(b2Normalize_internal(a.getPointer(), 0), true);
    }

    /**
     * Convert a vector into a unit vector if possible, otherwise returns the zero vector.
     */
    public static void b2Normalize(b2Vec2 a, b2Vec2 _retPar) {
        b2Normalize_internal(a.getPointer(), _retPar.getPointer());
    }

    public static native long b2Normalize_internal(long a, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2Normalize(*(b2Vec2*)a);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Determines if the provided vector is normalized (norm(a) == 1).
     */
    public static boolean b2IsNormalized(b2Vec2 a) {
        return b2IsNormalized_internal(a.getPointer());
    }

    public static native boolean b2IsNormalized_internal(long a);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2IsNormalized(*(b2Vec2*)a);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Convert a vector into a unit vector if possible, otherwise returns the zero vector. Also outputs
     * the length.
     */
    public static b2Vec2 b2GetLengthAndNormalize(FloatPointer length, b2Vec2 a) {
        return new b2Vec2(b2GetLengthAndNormalize_internal(length.getPointer(), a.getPointer(), 0), true);
    }

    /**
     * Convert a vector into a unit vector if possible, otherwise returns the zero vector. Also outputs
     * the length.
     */
    public static void b2GetLengthAndNormalize(FloatPointer length, b2Vec2 a, b2Vec2 _retPar) {
        b2GetLengthAndNormalize_internal(length.getPointer(), a.getPointer(), _retPar.getPointer());
    }

    public static native long b2GetLengthAndNormalize_internal(long length, long a, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2GetLengthAndNormalize((float *)length, *(b2Vec2*)a);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Normalize rotation
     */
    public static b2Rot b2NormalizeRot(b2Rot q) {
        return new b2Rot(b2NormalizeRot_internal(q.getPointer(), 0), true);
    }

    /**
     * Normalize rotation
     */
    public static void b2NormalizeRot(b2Rot q, b2Rot _retPar) {
        b2NormalizeRot_internal(q.getPointer(), _retPar.getPointer());
    }

    public static native long b2NormalizeRot_internal(long q, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Rot* _ret = (b2Rot*) (_retPar == 0 ? malloc(sizeof(b2Rot)) : (void*)_retPar);
    	*_ret = b2NormalizeRot(*(b2Rot*)q);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Integrate rotation from angular velocity
     * @param q1 initial rotation
     * @param deltaAngle the angular displacement in radians
     */
    public static b2Rot b2IntegrateRotation(b2Rot q1, float deltaAngle) {
        return new b2Rot(b2IntegrateRotation_internal(q1.getPointer(), deltaAngle, 0), true);
    }

    /**
     * Integrate rotation from angular velocity
     * @param q1 initial rotation
     * @param deltaAngle the angular displacement in radians
     */
    public static void b2IntegrateRotation(b2Rot q1, float deltaAngle, b2Rot _retPar) {
        b2IntegrateRotation_internal(q1.getPointer(), deltaAngle, _retPar.getPointer());
    }

    public static native long b2IntegrateRotation_internal(long q1, float deltaAngle, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Rot* _ret = (b2Rot*) (_retPar == 0 ? malloc(sizeof(b2Rot)) : (void*)_retPar);
    	*_ret = b2IntegrateRotation(*(b2Rot*)q1, (float)deltaAngle);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the length squared of this vector
     */
    public static float b2LengthSquared(b2Vec2 v) {
        return b2LengthSquared_internal(v.getPointer());
    }

    public static native float b2LengthSquared_internal(long v);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2LengthSquared(*(b2Vec2*)v);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the distance squared between points
     */
    public static float b2DistanceSquared(b2Vec2 a, b2Vec2 b) {
        return b2DistanceSquared_internal(a.getPointer(), b.getPointer());
    }

    public static native float b2DistanceSquared_internal(long a, long b);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2DistanceSquared(*(b2Vec2*)a, *(b2Vec2*)b);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Make a rotation using an angle in radians
     */
    public static b2Rot b2MakeRot(float radians) {
        return new b2Rot(b2MakeRot_internal(radians, 0), true);
    }

    /**
     * Make a rotation using an angle in radians
     */
    public static void b2MakeRot(float radians, b2Rot _retPar) {
        b2MakeRot_internal(radians, _retPar.getPointer());
    }

    public static native long b2MakeRot_internal(float radians, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Rot* _ret = (b2Rot*) (_retPar == 0 ? malloc(sizeof(b2Rot)) : (void*)_retPar);
    	*_ret = b2MakeRot((float)radians);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Make a rotation using a unit vector
     */
    public static b2Rot b2MakeRotFromUnitVector(b2Vec2 unitVector) {
        return new b2Rot(b2MakeRotFromUnitVector_internal(unitVector.getPointer(), 0), true);
    }

    /**
     * Make a rotation using a unit vector
     */
    public static void b2MakeRotFromUnitVector(b2Vec2 unitVector, b2Rot _retPar) {
        b2MakeRotFromUnitVector_internal(unitVector.getPointer(), _retPar.getPointer());
    }

    public static native long b2MakeRotFromUnitVector_internal(long unitVector, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Rot* _ret = (b2Rot*) (_retPar == 0 ? malloc(sizeof(b2Rot)) : (void*)_retPar);
    	*_ret = b2MakeRotFromUnitVector(*(b2Vec2*)unitVector);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the rotation between two unit vectors
     */
    public static b2Rot b2ComputeRotationBetweenUnitVectors(b2Vec2 v1, b2Vec2 v2) {
        return new b2Rot(b2ComputeRotationBetweenUnitVectors_internal(v1.getPointer(), v2.getPointer(), 0), true);
    }

    /**
     * Compute the rotation between two unit vectors
     */
    public static void b2ComputeRotationBetweenUnitVectors(b2Vec2 v1, b2Vec2 v2, b2Rot _retPar) {
        b2ComputeRotationBetweenUnitVectors_internal(v1.getPointer(), v2.getPointer(), _retPar.getPointer());
    }

    public static native long b2ComputeRotationBetweenUnitVectors_internal(long v1, long v2, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Rot* _ret = (b2Rot*) (_retPar == 0 ? malloc(sizeof(b2Rot)) : (void*)_retPar);
    	*_ret = b2ComputeRotationBetweenUnitVectors(*(b2Vec2*)v1, *(b2Vec2*)v2);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Is this rotation normalized?
     */
    public static boolean b2IsNormalizedRot(b2Rot q) {
        return b2IsNormalizedRot_internal(q.getPointer());
    }

    public static native boolean b2IsNormalizedRot_internal(long q);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2IsNormalizedRot(*(b2Rot*)q);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the inverse of a rotation
     */
    public static b2Rot b2InvertRot(b2Rot a) {
        return new b2Rot(b2InvertRot_internal(a.getPointer(), 0), true);
    }

    /**
     * Get the inverse of a rotation
     */
    public static void b2InvertRot(b2Rot a, b2Rot _retPar) {
        b2InvertRot_internal(a.getPointer(), _retPar.getPointer());
    }

    public static native long b2InvertRot_internal(long a, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Rot* _ret = (b2Rot*) (_retPar == 0 ? malloc(sizeof(b2Rot)) : (void*)_retPar);
    	*_ret = b2InvertRot(*(b2Rot*)a);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Normalized linear interpolation
     * https://fgiesen.wordpress.com/2012/08/15/linear-interpolation-past-present-and-future/
     * https://web.archive.org/web/20170825184056/http://number-none.com/product/Understanding%20Slerp,%20Then%20Not%20Using%20It/
     */
    public static b2Rot b2NLerp(b2Rot q1, b2Rot q2, float t) {
        return new b2Rot(b2NLerp_internal(q1.getPointer(), q2.getPointer(), t, 0), true);
    }

    /**
     * Normalized linear interpolation
     * https://fgiesen.wordpress.com/2012/08/15/linear-interpolation-past-present-and-future/
     * https://web.archive.org/web/20170825184056/http://number-none.com/product/Understanding%20Slerp,%20Then%20Not%20Using%20It/
     */
    public static void b2NLerp(b2Rot q1, b2Rot q2, float t, b2Rot _retPar) {
        b2NLerp_internal(q1.getPointer(), q2.getPointer(), t, _retPar.getPointer());
    }

    public static native long b2NLerp_internal(long q1, long q2, float t, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Rot* _ret = (b2Rot*) (_retPar == 0 ? malloc(sizeof(b2Rot)) : (void*)_retPar);
    	*_ret = b2NLerp(*(b2Rot*)q1, *(b2Rot*)q2, (float)t);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the angular velocity necessary to rotate between two rotations over a given time
     * @param q1 initial rotation
     * @param q2 final rotation
     * @param inv_h inverse time step
     */
    public static float b2ComputeAngularVelocity(b2Rot q1, b2Rot q2, float inv_h) {
        return b2ComputeAngularVelocity_internal(q1.getPointer(), q2.getPointer(), inv_h);
    }

    public static native float b2ComputeAngularVelocity_internal(long q1, long q2, float inv_h);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2ComputeAngularVelocity(*(b2Rot*)q1, *(b2Rot*)q2, (float)inv_h);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the angle in radians in the range [-pi, pi]
     */
    public static float b2Rot_GetAngle(b2Rot q) {
        return b2Rot_GetAngle_internal(q.getPointer());
    }

    public static native float b2Rot_GetAngle_internal(long q);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Rot_GetAngle(*(b2Rot*)q);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the x-axis
     */
    public static b2Vec2 b2Rot_GetXAxis(b2Rot q) {
        return new b2Vec2(b2Rot_GetXAxis_internal(q.getPointer(), 0), true);
    }

    /**
     * Get the x-axis
     */
    public static void b2Rot_GetXAxis(b2Rot q, b2Vec2 _retPar) {
        b2Rot_GetXAxis_internal(q.getPointer(), _retPar.getPointer());
    }

    public static native long b2Rot_GetXAxis_internal(long q, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2Rot_GetXAxis(*(b2Rot*)q);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the y-axis
     */
    public static b2Vec2 b2Rot_GetYAxis(b2Rot q) {
        return new b2Vec2(b2Rot_GetYAxis_internal(q.getPointer(), 0), true);
    }

    /**
     * Get the y-axis
     */
    public static void b2Rot_GetYAxis(b2Rot q, b2Vec2 _retPar) {
        b2Rot_GetYAxis_internal(q.getPointer(), _retPar.getPointer());
    }

    public static native long b2Rot_GetYAxis_internal(long q, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2Rot_GetYAxis(*(b2Rot*)q);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Multiply two rotations: q * r
     */
    public static b2Rot b2MulRot(b2Rot q, b2Rot r) {
        return new b2Rot(b2MulRot_internal(q.getPointer(), r.getPointer(), 0), true);
    }

    /**
     * Multiply two rotations: q * r
     */
    public static void b2MulRot(b2Rot q, b2Rot r, b2Rot _retPar) {
        b2MulRot_internal(q.getPointer(), r.getPointer(), _retPar.getPointer());
    }

    public static native long b2MulRot_internal(long q, long r, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Rot* _ret = (b2Rot*) (_retPar == 0 ? malloc(sizeof(b2Rot)) : (void*)_retPar);
    	*_ret = b2MulRot(*(b2Rot*)q, *(b2Rot*)r);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Transpose multiply two rotations: inv(a) * b This rotates a vector local in frame b into a
     * vector local in frame a
     */
    public static b2Rot b2InvMulRot(b2Rot a, b2Rot b) {
        return new b2Rot(b2InvMulRot_internal(a.getPointer(), b.getPointer(), 0), true);
    }

    /**
     * Transpose multiply two rotations: inv(a) * b This rotates a vector local in frame b into a
     * vector local in frame a
     */
    public static void b2InvMulRot(b2Rot a, b2Rot b, b2Rot _retPar) {
        b2InvMulRot_internal(a.getPointer(), b.getPointer(), _retPar.getPointer());
    }

    public static native long b2InvMulRot_internal(long a, long b, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Rot* _ret = (b2Rot*) (_retPar == 0 ? malloc(sizeof(b2Rot)) : (void*)_retPar);
    	*_ret = b2InvMulRot(*(b2Rot*)a, *(b2Rot*)b);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * The angle of rotation b relative to rotation a. Radians.
     */
    public static float b2RelativeAngle(b2Rot a, b2Rot b) {
        return b2RelativeAngle_internal(a.getPointer(), b.getPointer());
    }

    public static native float b2RelativeAngle_internal(long a, long b);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2RelativeAngle(*(b2Rot*)a, *(b2Rot*)b);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Convert any angle into the range [-pi, pi].
     */
    public static float b2UnwindAngle(float radians) {
        return b2UnwindAngle_internal(radians);
    }

    public static native float b2UnwindAngle_internal(float radians);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2UnwindAngle((float)radians);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Rotate a vector.
     */
    public static b2Vec2 b2RotateVector(b2Rot q, b2Vec2 v) {
        return new b2Vec2(b2RotateVector_internal(q.getPointer(), v.getPointer(), 0), true);
    }

    /**
     * Rotate a vector.
     */
    public static void b2RotateVector(b2Rot q, b2Vec2 v, b2Vec2 _retPar) {
        b2RotateVector_internal(q.getPointer(), v.getPointer(), _retPar.getPointer());
    }

    public static native long b2RotateVector_internal(long q, long v, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2RotateVector(*(b2Rot*)q, *(b2Vec2*)v);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Inverse rotate a vector.
     */
    public static b2Vec2 b2InvRotateVector(b2Rot q, b2Vec2 v) {
        return new b2Vec2(b2InvRotateVector_internal(q.getPointer(), v.getPointer(), 0), true);
    }

    /**
     * Inverse rotate a vector.
     */
    public static void b2InvRotateVector(b2Rot q, b2Vec2 v, b2Vec2 _retPar) {
        b2InvRotateVector_internal(q.getPointer(), v.getPointer(), _retPar.getPointer());
    }

    public static native long b2InvRotateVector_internal(long q, long v, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2InvRotateVector(*(b2Rot*)q, *(b2Vec2*)v);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Transform a point (e.g. local space to world space).
     */
    public static b2Vec2 b2TransformPoint(b2Transform t, b2Vec2 p) {
        return new b2Vec2(b2TransformPoint_internal(t.getPointer(), p.getPointer(), 0), true);
    }

    /**
     * Transform a point (e.g. local space to world space).
     */
    public static void b2TransformPoint(b2Transform t, b2Vec2 p, b2Vec2 _retPar) {
        b2TransformPoint_internal(t.getPointer(), p.getPointer(), _retPar.getPointer());
    }

    public static native long b2TransformPoint_internal(long t, long p, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2TransformPoint(*(b2Transform*)t, *(b2Vec2*)p);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Inverse transform a point (e.g. world space to local space).
     */
    public static b2Vec2 b2InvTransformPoint(b2Transform t, b2Vec2 p) {
        return new b2Vec2(b2InvTransformPoint_internal(t.getPointer(), p.getPointer(), 0), true);
    }

    /**
     * Inverse transform a point (e.g. world space to local space).
     */
    public static void b2InvTransformPoint(b2Transform t, b2Vec2 p, b2Vec2 _retPar) {
        b2InvTransformPoint_internal(t.getPointer(), p.getPointer(), _retPar.getPointer());
    }

    public static native long b2InvTransformPoint_internal(long t, long p, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2InvTransformPoint(*(b2Transform*)t, *(b2Vec2*)p);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Multiply two transforms. If the result is applied to a point p local to frame B, the transform
     * would first convert p to a point local to frame A, then into a point in the world frame.
     * v2 = A.q.Rot(B.q.Rot(v1) + B.p) + A.p
     *    = (A.q * B.q).Rot(v1) + A.q.Rot(B.p) + A.p
     */
    public static b2Transform b2MulTransforms(b2Transform A, b2Transform B) {
        return new b2Transform(b2MulTransforms_internal(A.getPointer(), B.getPointer(), 0), true);
    }

    /**
     * Multiply two transforms. If the result is applied to a point p local to frame B, the transform
     * would first convert p to a point local to frame A, then into a point in the world frame.
     * v2 = A.q.Rot(B.q.Rot(v1) + B.p) + A.p
     *    = (A.q * B.q).Rot(v1) + A.q.Rot(B.p) + A.p
     */
    public static void b2MulTransforms(b2Transform A, b2Transform B, b2Transform _retPar) {
        b2MulTransforms_internal(A.getPointer(), B.getPointer(), _retPar.getPointer());
    }

    public static native long b2MulTransforms_internal(long A, long B, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Transform* _ret = (b2Transform*) (_retPar == 0 ? malloc(sizeof(b2Transform)) : (void*)_retPar);
    	*_ret = b2MulTransforms(*(b2Transform*)A, *(b2Transform*)B);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Creates a transform that converts a local point in frame B to a local point in frame A.
     * v2 = A.q' * (B.q * v1 + B.p - A.p)
     *    = A.q' * B.q * v1 + A.q' * (B.p - A.p)
     */
    public static b2Transform b2InvMulTransforms(b2Transform A, b2Transform B) {
        return new b2Transform(b2InvMulTransforms_internal(A.getPointer(), B.getPointer(), 0), true);
    }

    /**
     * Creates a transform that converts a local point in frame B to a local point in frame A.
     * v2 = A.q' * (B.q * v1 + B.p - A.p)
     *    = A.q' * B.q * v1 + A.q' * (B.p - A.p)
     */
    public static void b2InvMulTransforms(b2Transform A, b2Transform B, b2Transform _retPar) {
        b2InvMulTransforms_internal(A.getPointer(), B.getPointer(), _retPar.getPointer());
    }

    public static native long b2InvMulTransforms_internal(long A, long B, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Transform* _ret = (b2Transform*) (_retPar == 0 ? malloc(sizeof(b2Transform)) : (void*)_retPar);
    	*_ret = b2InvMulTransforms(*(b2Transform*)A, *(b2Transform*)B);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Convert a vector to a world position. No-op in single precision.
     */
    public static b2Vec2 b2ToPos(b2Vec2 v) {
        return new b2Vec2(b2ToPos_internal(v.getPointer(), 0), true);
    }

    /**
     * Convert a vector to a world position. No-op in single precision.
     */
    public static void b2ToPos(b2Vec2 v, b2Vec2 _retPar) {
        b2ToPos_internal(v.getPointer(), _retPar.getPointer());
    }

    public static native long b2ToPos_internal(long v, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Pos* _ret = (b2Pos*) (_retPar == 0 ? malloc(sizeof(b2Pos)) : (void*)_retPar);
    	*_ret = b2ToPos(*(b2Vec2*)v);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Lossy conversion of a world position to a float vector. No-op in single precision.
     */
    public static b2Vec2 b2ToVec2(b2Vec2 p) {
        return new b2Vec2(b2ToVec2_internal(p.getPointer(), 0), true);
    }

    /**
     * Lossy conversion of a world position to a float vector. No-op in single precision.
     */
    public static void b2ToVec2(b2Vec2 p, b2Vec2 _retPar) {
        b2ToVec2_internal(p.getPointer(), _retPar.getPointer());
    }

    public static native long b2ToVec2_internal(long p, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2ToVec2(*(b2Pos*)p);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Narrow a world coordinate to float, rounding toward negative infinity. Use with b2RoundUpFloat
     * to build a conservative float box that always contains double bounds, where plain rounding far
     * from the origin could clip. nextafterf is an exact IEEE operation, so this is cross-platform
     * deterministic. With large world mode off this is a plain conversion.
     */
    public static float b2RoundDownFloat(double x) {
        return b2RoundDownFloat_internal(x);
    }

    public static native float b2RoundDownFloat_internal(double x);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2RoundDownFloat((double)x);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Narrow a world coordinate to float, rounding toward positive infinity.
     */
    public static float b2RoundUpFloat(double x) {
        return b2RoundUpFloat_internal(x);
    }

    public static native float b2RoundUpFloat_internal(double x);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2RoundUpFloat((double)x);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * a - b, demoted to float. The primary precision boundary operation.
     */
    public static b2Vec2 b2SubPos(b2Vec2 a, b2Vec2 b) {
        return new b2Vec2(b2SubPos_internal(a.getPointer(), b.getPointer(), 0), true);
    }

    /**
     * a - b, demoted to float. The primary precision boundary operation.
     */
    public static void b2SubPos(b2Vec2 a, b2Vec2 b, b2Vec2 _retPar) {
        b2SubPos_internal(a.getPointer(), b.getPointer(), _retPar.getPointer());
    }

    public static native long b2SubPos_internal(long a, long b, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2SubPos(*(b2Pos*)a, *(b2Pos*)b);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * p + d
     */
    public static b2Vec2 b2OffsetPos(b2Vec2 p, b2Vec2 d) {
        return new b2Vec2(b2OffsetPos_internal(p.getPointer(), d.getPointer(), 0), true);
    }

    /**
     * p + d
     */
    public static void b2OffsetPos(b2Vec2 p, b2Vec2 d, b2Vec2 _retPar) {
        b2OffsetPos_internal(p.getPointer(), d.getPointer(), _retPar.getPointer());
    }

    public static native long b2OffsetPos_internal(long p, long d, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Pos* _ret = (b2Pos*) (_retPar == 0 ? malloc(sizeof(b2Pos)) : (void*)_retPar);
    	*_ret = b2OffsetPos(*(b2Pos*)p, *(b2Vec2*)d);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * World position interpolation for sweeps and sampling.
     */
    public static b2Vec2 b2LerpPos(b2Vec2 a, b2Vec2 b, float t) {
        return new b2Vec2(b2LerpPos_internal(a.getPointer(), b.getPointer(), t, 0), true);
    }

    /**
     * World position interpolation for sweeps and sampling.
     */
    public static void b2LerpPos(b2Vec2 a, b2Vec2 b, float t, b2Vec2 _retPar) {
        b2LerpPos_internal(a.getPointer(), b.getPointer(), t, _retPar.getPointer());
    }

    public static native long b2LerpPos_internal(long a, long b, float t, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Pos* _ret = (b2Pos*) (_retPar == 0 ? malloc(sizeof(b2Pos)) : (void*)_retPar);
    	*_ret = b2LerpPos(*(b2Pos*)a, *(b2Pos*)b, (float)t);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Transform a local point to a world position. Rotation in float, translation in double.
     */
    public static b2Vec2 b2TransformWorldPoint(b2Transform t, b2Vec2 p) {
        return new b2Vec2(b2TransformWorldPoint_internal(t.getPointer(), p.getPointer(), 0), true);
    }

    /**
     * Transform a local point to a world position. Rotation in float, translation in double.
     */
    public static void b2TransformWorldPoint(b2Transform t, b2Vec2 p, b2Vec2 _retPar) {
        b2TransformWorldPoint_internal(t.getPointer(), p.getPointer(), _retPar.getPointer());
    }

    public static native long b2TransformWorldPoint_internal(long t, long p, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Pos* _ret = (b2Pos*) (_retPar == 0 ? malloc(sizeof(b2Pos)) : (void*)_retPar);
    	*_ret = b2TransformWorldPoint(*(b2WorldTransform*)t, *(b2Vec2*)p);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Transform a world position to a local point. One double subtraction, then float.
     */
    public static b2Vec2 b2InvTransformWorldPoint(b2Transform t, b2Vec2 p) {
        return new b2Vec2(b2InvTransformWorldPoint_internal(t.getPointer(), p.getPointer(), 0), true);
    }

    /**
     * Transform a world position to a local point. One double subtraction, then float.
     */
    public static void b2InvTransformWorldPoint(b2Transform t, b2Vec2 p, b2Vec2 _retPar) {
        b2InvTransformWorldPoint_internal(t.getPointer(), p.getPointer(), _retPar.getPointer());
    }

    public static native long b2InvTransformWorldPoint_internal(long t, long p, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2InvTransformWorldPoint(*(b2WorldTransform*)t, *(b2Pos*)p);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Relative transform of frame B in frame A.
     */
    public static b2Transform b2InvMulWorldTransforms(b2Transform A, b2Transform B) {
        return new b2Transform(b2InvMulWorldTransforms_internal(A.getPointer(), B.getPointer(), 0), true);
    }

    /**
     * Relative transform of frame B in frame A.
     */
    public static void b2InvMulWorldTransforms(b2Transform A, b2Transform B, b2Transform _retPar) {
        b2InvMulWorldTransforms_internal(A.getPointer(), B.getPointer(), _retPar.getPointer());
    }

    public static native long b2InvMulWorldTransforms_internal(long A, long B, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Transform* _ret = (b2Transform*) (_retPar == 0 ? malloc(sizeof(b2Transform)) : (void*)_retPar);
    	*_ret = b2InvMulWorldTransforms(*(b2WorldTransform*)A, *(b2WorldTransform*)B);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Convert a local transform B into world space using world transform A.
     */
    public static b2Transform b2MulWorldTransforms(b2Transform A, b2Transform B) {
        return new b2Transform(b2MulWorldTransforms_internal(A.getPointer(), B.getPointer(), 0), true);
    }

    /**
     * Convert a local transform B into world space using world transform A.
     */
    public static void b2MulWorldTransforms(b2Transform A, b2Transform B, b2Transform _retPar) {
        b2MulWorldTransforms_internal(A.getPointer(), B.getPointer(), _retPar.getPointer());
    }

    public static native long b2MulWorldTransforms_internal(long A, long B, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2WorldTransform* _ret = (b2WorldTransform*) (_retPar == 0 ? malloc(sizeof(b2WorldTransform)) : (void*)_retPar);
    	*_ret = b2MulWorldTransforms(*(b2WorldTransform*)A, *(b2Transform*)B);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Shift a world transform into the frame of a base position.
     */
    public static b2Transform b2ToRelativeTransform(b2Transform t, b2Vec2 base) {
        return new b2Transform(b2ToRelativeTransform_internal(t.getPointer(), base.getPointer(), 0), true);
    }

    /**
     * Shift a world transform into the frame of a base position.
     */
    public static void b2ToRelativeTransform(b2Transform t, b2Vec2 base, b2Transform _retPar) {
        b2ToRelativeTransform_internal(t.getPointer(), base.getPointer(), _retPar.getPointer());
    }

    public static native long b2ToRelativeTransform_internal(long t, long base, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Transform* _ret = (b2Transform*) (_retPar == 0 ? malloc(sizeof(b2Transform)) : (void*)_retPar);
    	*_ret = b2ToRelativeTransform(*(b2WorldTransform*)t, *(b2Pos*)base);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Promote a float transform to a world transform. Lossless.
     */
    public static b2Transform b2MakeWorldTransform(b2Transform t) {
        return new b2Transform(b2MakeWorldTransform_internal(t.getPointer(), 0), true);
    }

    /**
     * Promote a float transform to a world transform. Lossless.
     */
    public static void b2MakeWorldTransform(b2Transform t, b2Transform _retPar) {
        b2MakeWorldTransform_internal(t.getPointer(), _retPar.getPointer());
    }

    public static native long b2MakeWorldTransform_internal(long t, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2WorldTransform* _ret = (b2WorldTransform*) (_retPar == 0 ? malloc(sizeof(b2WorldTransform)) : (void*)_retPar);
    	*_ret = b2MakeWorldTransform(*(b2Transform*)t);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Multiply a 2-by-2 matrix times a 2D vector
     */
    public static b2Vec2 b2MulMV(b2Mat22 A, b2Vec2 v) {
        return new b2Vec2(b2MulMV_internal(A.getPointer(), v.getPointer(), 0), true);
    }

    /**
     * Multiply a 2-by-2 matrix times a 2D vector
     */
    public static void b2MulMV(b2Mat22 A, b2Vec2 v, b2Vec2 _retPar) {
        b2MulMV_internal(A.getPointer(), v.getPointer(), _retPar.getPointer());
    }

    public static native long b2MulMV_internal(long A, long v, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2MulMV(*(b2Mat22*)A, *(b2Vec2*)v);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the inverse of a 2-by-2 matrix
     */
    public static b2Mat22 b2GetInverse22(b2Mat22 A) {
        return new b2Mat22(b2GetInverse22_internal(A.getPointer(), 0), true);
    }

    /**
     * Get the inverse of a 2-by-2 matrix
     */
    public static void b2GetInverse22(b2Mat22 A, b2Mat22 _retPar) {
        b2GetInverse22_internal(A.getPointer(), _retPar.getPointer());
    }

    public static native long b2GetInverse22_internal(long A, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Mat22* _ret = (b2Mat22*) (_retPar == 0 ? malloc(sizeof(b2Mat22)) : (void*)_retPar);
    	*_ret = b2GetInverse22(*(b2Mat22*)A);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Solve A * x = b, where b is a column vector. This is more efficient than computing the inverse
     * in one-shot cases.
     */
    public static b2Vec2 b2Solve22(b2Mat22 A, b2Vec2 b) {
        return new b2Vec2(b2Solve22_internal(A.getPointer(), b.getPointer(), 0), true);
    }

    /**
     * Solve A * x = b, where b is a column vector. This is more efficient than computing the inverse
     * in one-shot cases.
     */
    public static void b2Solve22(b2Mat22 A, b2Vec2 b, b2Vec2 _retPar) {
        b2Solve22_internal(A.getPointer(), b.getPointer(), _retPar.getPointer());
    }

    public static native long b2Solve22_internal(long A, long b, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2Solve22(*(b2Mat22*)A, *(b2Vec2*)b);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Does a fully contain b
     */
    public static boolean b2AABB_Contains(b2AABB a, b2AABB b) {
        return b2AABB_Contains_internal(a.getPointer(), b.getPointer());
    }

    public static native boolean b2AABB_Contains_internal(long a, long b);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2AABB_Contains(*(b2AABB*)a, *(b2AABB*)b);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the center of the AABB.
     */
    public static b2Vec2 b2AABB_Center(b2AABB a) {
        return new b2Vec2(b2AABB_Center_internal(a.getPointer(), 0), true);
    }

    /**
     * Get the center of the AABB.
     */
    public static void b2AABB_Center(b2AABB a, b2Vec2 _retPar) {
        b2AABB_Center_internal(a.getPointer(), _retPar.getPointer());
    }

    public static native long b2AABB_Center_internal(long a, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2AABB_Center(*(b2AABB*)a);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the extents of the AABB (half-widths).
     */
    public static b2Vec2 b2AABB_Extents(b2AABB a) {
        return new b2Vec2(b2AABB_Extents_internal(a.getPointer(), 0), true);
    }

    /**
     * Get the extents of the AABB (half-widths).
     */
    public static void b2AABB_Extents(b2AABB a, b2Vec2 _retPar) {
        b2AABB_Extents_internal(a.getPointer(), _retPar.getPointer());
    }

    public static native long b2AABB_Extents_internal(long a, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2AABB_Extents(*(b2AABB*)a);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Union of two AABBs
     */
    public static b2AABB b2AABB_Union(b2AABB a, b2AABB b) {
        return new b2AABB(b2AABB_Union_internal(a.getPointer(), b.getPointer(), 0), true);
    }

    /**
     * Union of two AABBs
     */
    public static void b2AABB_Union(b2AABB a, b2AABB b, b2AABB _retPar) {
        b2AABB_Union_internal(a.getPointer(), b.getPointer(), _retPar.getPointer());
    }

    public static native long b2AABB_Union_internal(long a, long b, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2AABB* _ret = (b2AABB*) (_retPar == 0 ? malloc(sizeof(b2AABB)) : (void*)_retPar);
    	*_ret = b2AABB_Union(*(b2AABB*)a, *(b2AABB*)b);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Do a and b overlap
     */
    public static boolean b2AABB_Overlaps(b2AABB a, b2AABB b) {
        return b2AABB_Overlaps_internal(a.getPointer(), b.getPointer());
    }

    public static native boolean b2AABB_Overlaps_internal(long a, long b);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2AABB_Overlaps(*(b2AABB*)a, *(b2AABB*)b);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the bounding box of an array of circles
     */
    public static b2AABB b2MakeAABB(b2Vec2.b2Vec2Pointer points, int count, float radius) {
        return new b2AABB(b2MakeAABB_internal(points.getPointer(), count, radius, 0), true);
    }

    /**
     * Compute the bounding box of an array of circles
     */
    public static void b2MakeAABB(b2Vec2.b2Vec2Pointer points, int count, float radius, b2AABB _retPar) {
        b2MakeAABB_internal(points.getPointer(), count, radius, _retPar.getPointer());
    }

    public static native long b2MakeAABB_internal(long points, int count, float radius, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, count, 1, return 0);
    	b2AABB* _ret = (b2AABB*) (_retPar == 0 ? malloc(sizeof(b2AABB)) : (void*)_retPar);
    	*_ret = b2MakeAABB((const b2Vec2 *)points, (int)count, (float)radius);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Signed separation of a point from a plane
     */
    public static float b2PlaneSeparation(b2Plane plane, b2Vec2 point) {
        return b2PlaneSeparation_internal(plane.getPointer(), point.getPointer());
    }

    public static native float b2PlaneSeparation_internal(long plane, long point);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2PlaneSeparation(*(b2Plane*)plane, *(b2Vec2*)point);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * One-dimensional mass-spring-damper simulation. Returns the new velocity given the position and
     * time step. You can then compute the new position using:
     * position += timeStep * newVelocity
     * This drives towards a zero position. By using implicit integration we get a stable solution that
     * doesn't require transcendental functions.
     */
    public static float b2SpringDamper(float hertz, float dampingRatio, float position, float velocity, float timeStep) {
        return b2SpringDamper_internal(hertz, dampingRatio, position, velocity, timeStep);
    }

    public static native float b2SpringDamper_internal(float hertz, float dampingRatio, float position, float velocity, float timeStep);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2SpringDamper((float)hertz, (float)dampingRatio, (float)position, (float)velocity, (float)timeStep);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Box2D bases all length units on meters, but you may need different units for your game. You can
     * set this value to use different units. This should be done at application startup and only
     * modified once. Default value is 1. For example, if your game uses pixels for units you can use
     * pixels for all length values sent to Box2D. There should be no extra cost. However, Box2D has
     * some internal tolerances and thresholds that have been tuned for meters. By calling this
     * function, Box2D is able to adjust those tolerances and thresholds to improve accuracy. A good
     * rule of thumb is to pass the height of your player character to this function. So if your player
     * character is 32 pixels high, then pass 32 to this function. Then you may confidently use pixels
     * for all the length values sent to Box2D. All length values returned from Box2D will also be
     * pixels because Box2D does not do any scaling internally. However, you are now on the hook for
     * coming up with good values for gravity, density, and forces.
     * @warning This must be modified before any calls to Box2D
     */
    public static void b2SetLengthUnitsPerMeter(float lengthUnits) {
        b2SetLengthUnitsPerMeter_internal(lengthUnits);
    }

    public static native void b2SetLengthUnitsPerMeter_internal(float lengthUnits);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2SetLengthUnitsPerMeter((float)lengthUnits);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the current length units per meter.
     */
    public static float b2GetLengthUnitsPerMeter() {
        return b2GetLengthUnitsPerMeter_internal();
    }

    public static native float b2GetLengthUnitsPerMeter_internal();/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2GetLengthUnitsPerMeter();
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Store a world id into a uint32_t.
     */
    public static long b2StoreWorldId(b2WorldId id) {
        return b2StoreWorldId_internal(id.getPointer());
    }

    public static native long b2StoreWorldId_internal(long id);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jlong)b2StoreWorldId(*(b2WorldId*)id);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Load a uint32_t into a world id.
     */
    public static b2WorldId b2LoadWorldId(long x) {
        return new b2WorldId(b2LoadWorldId_internal(x, 0), true);
    }

    /**
     * Load a uint32_t into a world id.
     */
    public static void b2LoadWorldId(long x, b2WorldId _retPar) {
        b2LoadWorldId_internal(x, _retPar.getPointer());
    }

    public static native long b2LoadWorldId_internal(long x, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, uint32_t, x, 0, return 0);
    	b2WorldId* _ret = (b2WorldId*) (_retPar == 0 ? malloc(sizeof(b2WorldId)) : (void*)_retPar);
    	*_ret = b2LoadWorldId((uint32_t)x);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Store a body id into a uint64_t.
     */
    public static long b2StoreBodyId(b2BodyId id) {
        return b2StoreBodyId_internal(id.getPointer());
    }

    public static native long b2StoreBodyId_internal(long id);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jlong)b2StoreBodyId(*(b2BodyId*)id);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Load a uint64_t into a body id.
     */
    public static b2BodyId b2LoadBodyId(long x) {
        return new b2BodyId(b2LoadBodyId_internal(x, 0), true);
    }

    /**
     * Load a uint64_t into a body id.
     */
    public static void b2LoadBodyId(long x, b2BodyId _retPar) {
        b2LoadBodyId_internal(x, _retPar.getPointer());
    }

    public static native long b2LoadBodyId_internal(long x, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, uint64_t, x, 0, return 0);
    	b2BodyId* _ret = (b2BodyId*) (_retPar == 0 ? malloc(sizeof(b2BodyId)) : (void*)_retPar);
    	*_ret = b2LoadBodyId((uint64_t)x);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Store a shape id into a uint64_t.
     */
    public static long b2StoreShapeId(b2ShapeId id) {
        return b2StoreShapeId_internal(id.getPointer());
    }

    public static native long b2StoreShapeId_internal(long id);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jlong)b2StoreShapeId(*(b2ShapeId*)id);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Load a uint64_t into a shape id.
     */
    public static b2ShapeId b2LoadShapeId(long x) {
        return new b2ShapeId(b2LoadShapeId_internal(x, 0), true);
    }

    /**
     * Load a uint64_t into a shape id.
     */
    public static void b2LoadShapeId(long x, b2ShapeId _retPar) {
        b2LoadShapeId_internal(x, _retPar.getPointer());
    }

    public static native long b2LoadShapeId_internal(long x, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, uint64_t, x, 0, return 0);
    	b2ShapeId* _ret = (b2ShapeId*) (_retPar == 0 ? malloc(sizeof(b2ShapeId)) : (void*)_retPar);
    	*_ret = b2LoadShapeId((uint64_t)x);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Store a chain id into a uint64_t.
     */
    public static long b2StoreChainId(b2ChainId id) {
        return b2StoreChainId_internal(id.getPointer());
    }

    public static native long b2StoreChainId_internal(long id);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jlong)b2StoreChainId(*(b2ChainId*)id);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Load a uint64_t into a chain id.
     */
    public static b2ChainId b2LoadChainId(long x) {
        return new b2ChainId(b2LoadChainId_internal(x, 0), true);
    }

    /**
     * Load a uint64_t into a chain id.
     */
    public static void b2LoadChainId(long x, b2ChainId _retPar) {
        b2LoadChainId_internal(x, _retPar.getPointer());
    }

    public static native long b2LoadChainId_internal(long x, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, uint64_t, x, 0, return 0);
    	b2ChainId* _ret = (b2ChainId*) (_retPar == 0 ? malloc(sizeof(b2ChainId)) : (void*)_retPar);
    	*_ret = b2LoadChainId((uint64_t)x);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Store a joint id into a uint64_t.
     */
    public static long b2StoreJointId(b2JointId id) {
        return b2StoreJointId_internal(id.getPointer());
    }

    public static native long b2StoreJointId_internal(long id);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jlong)b2StoreJointId(*(b2JointId*)id);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Load a uint64_t into a joint id.
     */
    public static b2JointId b2LoadJointId(long x) {
        return new b2JointId(b2LoadJointId_internal(x, 0), true);
    }

    /**
     * Load a uint64_t into a joint id.
     */
    public static void b2LoadJointId(long x, b2JointId _retPar) {
        b2LoadJointId_internal(x, _retPar.getPointer());
    }

    public static native long b2LoadJointId_internal(long x, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, uint64_t, x, 0, return 0);
    	b2JointId* _ret = (b2JointId*) (_retPar == 0 ? malloc(sizeof(b2JointId)) : (void*)_retPar);
    	*_ret = b2LoadJointId((uint64_t)x);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Store a contact id.
     */
    public static void b2StoreContactId(b2ContactId id, UIntPointer values) {
        b2StoreContactId_internal(id.getPointer(), values.getPointer());
    }

    public static native void b2StoreContactId_internal(long id, long values);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2StoreContactId(*(b2ContactId*)id, (uint32_t*)values);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Load a contact id.
     */
    public static b2ContactId b2LoadContactId(UIntPointer values) {
        return new b2ContactId(b2LoadContactId_internal(values.getPointer(), 0), true);
    }

    /**
     * Load a contact id.
     */
    public static void b2LoadContactId(UIntPointer values, b2ContactId _retPar) {
        b2LoadContactId_internal(values.getPointer(), _retPar.getPointer());
    }

    public static native long b2LoadContactId_internal(long values, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2ContactId* _ret = (b2ContactId*) (_retPar == 0 ? malloc(sizeof(b2ContactId)) : (void*)_retPar);
    	*_ret = b2LoadContactId((uint32_t*)values);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Use this to initialize your world definition
     * @ingroup world
     */
    public static b2WorldDef b2DefaultWorldDef() {
        return new b2WorldDef(b2DefaultWorldDef_internal(0), true);
    }

    /**
     * Use this to initialize your world definition
     * @ingroup world
     */
    public static void b2DefaultWorldDef(b2WorldDef _retPar) {
        b2DefaultWorldDef_internal(_retPar.getPointer());
    }

    public static native long b2DefaultWorldDef_internal(long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2WorldDef* _ret = (b2WorldDef*) (_retPar == 0 ? malloc(sizeof(b2WorldDef)) : (void*)_retPar);
    	*_ret = b2DefaultWorldDef();
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Use this to initialize your body definition
     * @ingroup body
     */
    public static b2BodyDef b2DefaultBodyDef() {
        return new b2BodyDef(b2DefaultBodyDef_internal(0), true);
    }

    /**
     * Use this to initialize your body definition
     * @ingroup body
     */
    public static void b2DefaultBodyDef(b2BodyDef _retPar) {
        b2DefaultBodyDef_internal(_retPar.getPointer());
    }

    public static native long b2DefaultBodyDef_internal(long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2BodyDef* _ret = (b2BodyDef*) (_retPar == 0 ? malloc(sizeof(b2BodyDef)) : (void*)_retPar);
    	*_ret = b2DefaultBodyDef();
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Use this to initialize your filter
     * @ingroup shape
     */
    public static b2Filter b2DefaultFilter() {
        return new b2Filter(b2DefaultFilter_internal(0), true);
    }

    /**
     * Use this to initialize your filter
     * @ingroup shape
     */
    public static void b2DefaultFilter(b2Filter _retPar) {
        b2DefaultFilter_internal(_retPar.getPointer());
    }

    public static native long b2DefaultFilter_internal(long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Filter* _ret = (b2Filter*) (_retPar == 0 ? malloc(sizeof(b2Filter)) : (void*)_retPar);
    	*_ret = b2DefaultFilter();
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Use this to initialize your query filter
     * @ingroup shape
     */
    public static b2QueryFilter b2DefaultQueryFilter() {
        return new b2QueryFilter(b2DefaultQueryFilter_internal(0), true);
    }

    /**
     * Use this to initialize your query filter
     * @ingroup shape
     */
    public static void b2DefaultQueryFilter(b2QueryFilter _retPar) {
        b2DefaultQueryFilter_internal(_retPar.getPointer());
    }

    public static native long b2DefaultQueryFilter_internal(long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2QueryFilter* _ret = (b2QueryFilter*) (_retPar == 0 ? malloc(sizeof(b2QueryFilter)) : (void*)_retPar);
    	*_ret = b2DefaultQueryFilter();
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Use this to initialize your surface material
     * @ingroup shape
     */
    public static b2SurfaceMaterial b2DefaultSurfaceMaterial() {
        return new b2SurfaceMaterial(b2DefaultSurfaceMaterial_internal(0), true);
    }

    /**
     * Use this to initialize your surface material
     * @ingroup shape
     */
    public static void b2DefaultSurfaceMaterial(b2SurfaceMaterial _retPar) {
        b2DefaultSurfaceMaterial_internal(_retPar.getPointer());
    }

    public static native long b2DefaultSurfaceMaterial_internal(long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2SurfaceMaterial* _ret = (b2SurfaceMaterial*) (_retPar == 0 ? malloc(sizeof(b2SurfaceMaterial)) : (void*)_retPar);
    	*_ret = b2DefaultSurfaceMaterial();
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Use this to initialize your shape definition
     * @ingroup shape
     */
    public static b2ShapeDef b2DefaultShapeDef() {
        return new b2ShapeDef(b2DefaultShapeDef_internal(0), true);
    }

    /**
     * Use this to initialize your shape definition
     * @ingroup shape
     */
    public static void b2DefaultShapeDef(b2ShapeDef _retPar) {
        b2DefaultShapeDef_internal(_retPar.getPointer());
    }

    public static native long b2DefaultShapeDef_internal(long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2ShapeDef* _ret = (b2ShapeDef*) (_retPar == 0 ? malloc(sizeof(b2ShapeDef)) : (void*)_retPar);
    	*_ret = b2DefaultShapeDef();
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Use this to initialize your chain definition
     * @ingroup chain
     */
    public static b2ChainDef b2DefaultChainDef() {
        return new b2ChainDef(b2DefaultChainDef_internal(0), true);
    }

    /**
     * Use this to initialize your chain definition
     * @ingroup chain
     */
    public static void b2DefaultChainDef(b2ChainDef _retPar) {
        b2DefaultChainDef_internal(_retPar.getPointer());
    }

    public static native long b2DefaultChainDef_internal(long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2ChainDef* _ret = (b2ChainDef*) (_retPar == 0 ? malloc(sizeof(b2ChainDef)) : (void*)_retPar);
    	*_ret = b2DefaultChainDef();
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Use this to initialize your joint definition
     * @ingroup distance_joint
     */
    public static b2DistanceJointDef b2DefaultDistanceJointDef() {
        return new b2DistanceJointDef(b2DefaultDistanceJointDef_internal(0), true);
    }

    /**
     * Use this to initialize your joint definition
     * @ingroup distance_joint
     */
    public static void b2DefaultDistanceJointDef(b2DistanceJointDef _retPar) {
        b2DefaultDistanceJointDef_internal(_retPar.getPointer());
    }

    public static native long b2DefaultDistanceJointDef_internal(long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2DistanceJointDef* _ret = (b2DistanceJointDef*) (_retPar == 0 ? malloc(sizeof(b2DistanceJointDef)) : (void*)_retPar);
    	*_ret = b2DefaultDistanceJointDef();
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Use this to initialize your joint definition
     * @ingroup filter_joint
     */
    public static b2FilterJointDef b2DefaultFilterJointDef() {
        return new b2FilterJointDef(b2DefaultFilterJointDef_internal(0), true);
    }

    /**
     * Use this to initialize your joint definition
     * @ingroup filter_joint
     */
    public static void b2DefaultFilterJointDef(b2FilterJointDef _retPar) {
        b2DefaultFilterJointDef_internal(_retPar.getPointer());
    }

    public static native long b2DefaultFilterJointDef_internal(long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2FilterJointDef* _ret = (b2FilterJointDef*) (_retPar == 0 ? malloc(sizeof(b2FilterJointDef)) : (void*)_retPar);
    	*_ret = b2DefaultFilterJointDef();
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Use this to initialize your joint definition
     * @ingroup motor_joint
     */
    public static b2MotorJointDef b2DefaultMotorJointDef() {
        return new b2MotorJointDef(b2DefaultMotorJointDef_internal(0), true);
    }

    /**
     * Use this to initialize your joint definition
     * @ingroup motor_joint
     */
    public static void b2DefaultMotorJointDef(b2MotorJointDef _retPar) {
        b2DefaultMotorJointDef_internal(_retPar.getPointer());
    }

    public static native long b2DefaultMotorJointDef_internal(long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2MotorJointDef* _ret = (b2MotorJointDef*) (_retPar == 0 ? malloc(sizeof(b2MotorJointDef)) : (void*)_retPar);
    	*_ret = b2DefaultMotorJointDef();
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Use this to initialize your joint definition
     * @ingroup mover_joint
     */
    public static b2MoverJointDef b2DefaultMoverJointDef() {
        return new b2MoverJointDef(b2DefaultMoverJointDef_internal(0), true);
    }

    /**
     * Use this to initialize your joint definition
     * @ingroup mover_joint
     */
    public static void b2DefaultMoverJointDef(b2MoverJointDef _retPar) {
        b2DefaultMoverJointDef_internal(_retPar.getPointer());
    }

    public static native long b2DefaultMoverJointDef_internal(long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2MoverJointDef* _ret = (b2MoverJointDef*) (_retPar == 0 ? malloc(sizeof(b2MoverJointDef)) : (void*)_retPar);
    	*_ret = b2DefaultMoverJointDef();
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Use this to initialize your joint definition
     * @ingroup pogo_joint
     */
    public static b2PogoJointDef b2DefaultPogoJointDef() {
        return new b2PogoJointDef(b2DefaultPogoJointDef_internal(0), true);
    }

    /**
     * Use this to initialize your joint definition
     * @ingroup pogo_joint
     */
    public static void b2DefaultPogoJointDef(b2PogoJointDef _retPar) {
        b2DefaultPogoJointDef_internal(_retPar.getPointer());
    }

    public static native long b2DefaultPogoJointDef_internal(long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2PogoJointDef* _ret = (b2PogoJointDef*) (_retPar == 0 ? malloc(sizeof(b2PogoJointDef)) : (void*)_retPar);
    	*_ret = b2DefaultPogoJointDef();
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Use this to initialize your joint definition
     * @ingroup prismatic_joint
     */
    public static b2PrismaticJointDef b2DefaultPrismaticJointDef() {
        return new b2PrismaticJointDef(b2DefaultPrismaticJointDef_internal(0), true);
    }

    /**
     * Use this to initialize your joint definition
     * @ingroup prismatic_joint
     */
    public static void b2DefaultPrismaticJointDef(b2PrismaticJointDef _retPar) {
        b2DefaultPrismaticJointDef_internal(_retPar.getPointer());
    }

    public static native long b2DefaultPrismaticJointDef_internal(long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2PrismaticJointDef* _ret = (b2PrismaticJointDef*) (_retPar == 0 ? malloc(sizeof(b2PrismaticJointDef)) : (void*)_retPar);
    	*_ret = b2DefaultPrismaticJointDef();
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Use this to initialize your joint definition.
     * @ingroup revolute_joint
     */
    public static b2RevoluteJointDef b2DefaultRevoluteJointDef() {
        return new b2RevoluteJointDef(b2DefaultRevoluteJointDef_internal(0), true);
    }

    /**
     * Use this to initialize your joint definition.
     * @ingroup revolute_joint
     */
    public static void b2DefaultRevoluteJointDef(b2RevoluteJointDef _retPar) {
        b2DefaultRevoluteJointDef_internal(_retPar.getPointer());
    }

    public static native long b2DefaultRevoluteJointDef_internal(long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2RevoluteJointDef* _ret = (b2RevoluteJointDef*) (_retPar == 0 ? malloc(sizeof(b2RevoluteJointDef)) : (void*)_retPar);
    	*_ret = b2DefaultRevoluteJointDef();
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Use this to initialize your joint definition
     * @ingroup weld_joint
     */
    public static b2WeldJointDef b2DefaultWeldJointDef() {
        return new b2WeldJointDef(b2DefaultWeldJointDef_internal(0), true);
    }

    /**
     * Use this to initialize your joint definition
     * @ingroup weld_joint
     */
    public static void b2DefaultWeldJointDef(b2WeldJointDef _retPar) {
        b2DefaultWeldJointDef_internal(_retPar.getPointer());
    }

    public static native long b2DefaultWeldJointDef_internal(long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2WeldJointDef* _ret = (b2WeldJointDef*) (_retPar == 0 ? malloc(sizeof(b2WeldJointDef)) : (void*)_retPar);
    	*_ret = b2DefaultWeldJointDef();
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Use this to initialize your joint definition
     * @ingroup wheel_joint
     */
    public static b2WheelJointDef b2DefaultWheelJointDef() {
        return new b2WheelJointDef(b2DefaultWheelJointDef_internal(0), true);
    }

    /**
     * Use this to initialize your joint definition
     * @ingroup wheel_joint
     */
    public static void b2DefaultWheelJointDef(b2WheelJointDef _retPar) {
        b2DefaultWheelJointDef_internal(_retPar.getPointer());
    }

    public static native long b2DefaultWheelJointDef_internal(long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2WheelJointDef* _ret = (b2WheelJointDef*) (_retPar == 0 ? malloc(sizeof(b2WheelJointDef)) : (void*)_retPar);
    	*_ret = b2DefaultWheelJointDef();
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Use this to initialize your explosion definition
     * @ingroup world
     */
    public static b2ExplosionDef b2DefaultExplosionDef() {
        return new b2ExplosionDef(b2DefaultExplosionDef_internal(0), true);
    }

    /**
     * Use this to initialize your explosion definition
     * @ingroup world
     */
    public static void b2DefaultExplosionDef(b2ExplosionDef _retPar) {
        b2DefaultExplosionDef_internal(_retPar.getPointer());
    }

    public static native long b2DefaultExplosionDef_internal(long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2ExplosionDef* _ret = (b2ExplosionDef*) (_retPar == 0 ? malloc(sizeof(b2ExplosionDef)) : (void*)_retPar);
    	*_ret = b2DefaultExplosionDef();
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the visualization color assigned to a constraint graph color slot. The last index
     * (B2_GRAPH_COLOR_COUNT - 1) is the overflow color.
     * @ingroup debug
     */
    public static b2HexColor b2GetGraphColor(int index) {
        return b2HexColor.getByIndex((int) b2GetGraphColor_internal(index));
    }

    public static native int b2GetGraphColor_internal(int index);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, index, 0, return 0);
    	return (jint)b2GetGraphColor((int)index);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Use this to initialize your drawing interface. This allows you to implement a subset of the
     * drawing functions.
     * @ingroup debug
     */
    public static b2DebugDraw b2DefaultDebugDraw() {
        return new b2DebugDraw(b2DefaultDebugDraw_internal(0), true);
    }

    /**
     * Use this to initialize your drawing interface. This allows you to implement a subset of the
     * drawing functions.
     * @ingroup debug
     */
    public static void b2DefaultDebugDraw(b2DebugDraw _retPar) {
        b2DefaultDebugDraw_internal(_retPar.getPointer());
    }

    public static native long b2DefaultDebugDraw_internal(long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2DebugDraw* _ret = (b2DebugDraw*) (_retPar == 0 ? malloc(sizeof(b2DebugDraw)) : (void*)_retPar);
    	*_ret = b2DefaultDebugDraw();
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Create a world for rigid body simulation. A world contains bodies, shapes, and constraints. You
     * may create up to B2_MAX_WORLDS worlds. Each world is completely independent and may be simulated
     * in parallel.
     * @return the world id.
     */
    public static b2WorldId b2CreateWorld(b2WorldDef.b2WorldDefPointer def) {
        return new b2WorldId(b2CreateWorld_internal(def.getPointer(), 0), true);
    }

    /**
     * Create a world for rigid body simulation. A world contains bodies, shapes, and constraints. You
     * may create up to B2_MAX_WORLDS worlds. Each world is completely independent and may be simulated
     * in parallel.
     * @return the world id.
     */
    public static void b2CreateWorld(b2WorldDef.b2WorldDefPointer def, b2WorldId _retPar) {
        b2CreateWorld_internal(def.getPointer(), _retPar.getPointer());
    }

    public static native long b2CreateWorld_internal(long def, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2WorldId* _ret = (b2WorldId*) (_retPar == 0 ? malloc(sizeof(b2WorldId)) : (void*)_retPar);
    	*_ret = b2CreateWorld((const b2WorldDef *)def);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Destroy a world
     */
    public static void b2DestroyWorld(b2WorldId worldId) {
        b2DestroyWorld_internal(worldId.getPointer());
    }

    public static native void b2DestroyWorld_internal(long worldId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2DestroyWorld(*(b2WorldId*)worldId);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * World id validation. Provides validation for up to 64K allocations.
     */
    public static boolean b2World_IsValid(b2WorldId id) {
        return b2World_IsValid_internal(id.getPointer());
    }

    public static native boolean b2World_IsValid_internal(long id);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2World_IsValid(*(b2WorldId*)id);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Simulate a world for one time step. This performs collision detection, integration, and
     * constraint solution.
     * @param worldId The world to simulate
     * @param timeStep The amount of time to simulate, this should be a fixed number. Usually 1/60.
     * @param subStepCount The number of sub-steps, increasing the sub-step count can increase
     * accuracy. Usually 4.
     */
    public static void b2World_Step(b2WorldId worldId, float timeStep, int subStepCount) {
        b2World_Step_internal(worldId.getPointer(), timeStep, subStepCount);
    }

    public static native void b2World_Step_internal(long worldId, float timeStep, int subStepCount);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, subStepCount, 2, return);
    	b2World_Step(*(b2WorldId*)worldId, (float)timeStep, (int)subStepCount);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Call this to draw shapes and other debug draw data
     */
    public static void b2World_Draw(b2WorldId worldId, b2DebugDraw.b2DebugDrawPointer draw) {
        b2World_Draw_internal(worldId.getPointer(), draw.getPointer());
    }

    public static native void b2World_Draw_internal(long worldId, long draw);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2World_Draw(*(b2WorldId*)worldId, (b2DebugDraw *)draw);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Call this to get the world bounds based on the union of all shape bounds.
     */
    public static b2AABB b2World_GetBounds(b2WorldId worldId) {
        return new b2AABB(b2World_GetBounds_internal(worldId.getPointer(), 0), true);
    }

    /**
     * Call this to get the world bounds based on the union of all shape bounds.
     */
    public static void b2World_GetBounds(b2WorldId worldId, b2AABB _retPar) {
        b2World_GetBounds_internal(worldId.getPointer(), _retPar.getPointer());
    }

    public static native long b2World_GetBounds_internal(long worldId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2AABB* _ret = (b2AABB*) (_retPar == 0 ? malloc(sizeof(b2AABB)) : (void*)_retPar);
    	*_ret = b2World_GetBounds(*(b2WorldId*)worldId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the body events for the current time step. The event data is transient. Do not store a
     * reference to this data.
     */
    public static b2BodyEvents b2World_GetBodyEvents(b2WorldId worldId) {
        return new b2BodyEvents(b2World_GetBodyEvents_internal(worldId.getPointer(), 0), true);
    }

    /**
     * Get the body events for the current time step. The event data is transient. Do not store a
     * reference to this data.
     */
    public static void b2World_GetBodyEvents(b2WorldId worldId, b2BodyEvents _retPar) {
        b2World_GetBodyEvents_internal(worldId.getPointer(), _retPar.getPointer());
    }

    public static native long b2World_GetBodyEvents_internal(long worldId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2BodyEvents* _ret = (b2BodyEvents*) (_retPar == 0 ? malloc(sizeof(b2BodyEvents)) : (void*)_retPar);
    	*_ret = b2World_GetBodyEvents(*(b2WorldId*)worldId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get sensor events for the current time step. The event data is transient. Do not store a
     * reference to this data.
     */
    public static b2SensorEvents b2World_GetSensorEvents(b2WorldId worldId) {
        return new b2SensorEvents(b2World_GetSensorEvents_internal(worldId.getPointer(), 0), true);
    }

    /**
     * Get sensor events for the current time step. The event data is transient. Do not store a
     * reference to this data.
     */
    public static void b2World_GetSensorEvents(b2WorldId worldId, b2SensorEvents _retPar) {
        b2World_GetSensorEvents_internal(worldId.getPointer(), _retPar.getPointer());
    }

    public static native long b2World_GetSensorEvents_internal(long worldId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2SensorEvents* _ret = (b2SensorEvents*) (_retPar == 0 ? malloc(sizeof(b2SensorEvents)) : (void*)_retPar);
    	*_ret = b2World_GetSensorEvents(*(b2WorldId*)worldId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get contact events for the current time step. The event data is transient. Do not store a
     * reference to this data.
     */
    public static b2ContactEvents b2World_GetContactEvents(b2WorldId worldId) {
        return new b2ContactEvents(b2World_GetContactEvents_internal(worldId.getPointer(), 0), true);
    }

    /**
     * Get contact events for the current time step. The event data is transient. Do not store a
     * reference to this data.
     */
    public static void b2World_GetContactEvents(b2WorldId worldId, b2ContactEvents _retPar) {
        b2World_GetContactEvents_internal(worldId.getPointer(), _retPar.getPointer());
    }

    public static native long b2World_GetContactEvents_internal(long worldId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2ContactEvents* _ret = (b2ContactEvents*) (_retPar == 0 ? malloc(sizeof(b2ContactEvents)) : (void*)_retPar);
    	*_ret = b2World_GetContactEvents(*(b2WorldId*)worldId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the joint events for the current time step. The event data is transient. Do not store a
     * reference to this data.
     */
    public static b2JointEvents b2World_GetJointEvents(b2WorldId worldId) {
        return new b2JointEvents(b2World_GetJointEvents_internal(worldId.getPointer(), 0), true);
    }

    /**
     * Get the joint events for the current time step. The event data is transient. Do not store a
     * reference to this data.
     */
    public static void b2World_GetJointEvents(b2WorldId worldId, b2JointEvents _retPar) {
        b2World_GetJointEvents_internal(worldId.getPointer(), _retPar.getPointer());
    }

    public static native long b2World_GetJointEvents_internal(long worldId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2JointEvents* _ret = (b2JointEvents*) (_retPar == 0 ? malloc(sizeof(b2JointEvents)) : (void*)_retPar);
    	*_ret = b2World_GetJointEvents(*(b2WorldId*)worldId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Overlap test for all shapes that *potentially* overlap the provided AABB. The AABB is relative
     * to the origin, which keeps the test precise far from the world origin in large world mode. Near
     * the origin pass b2Pos_zero and a world AABB.
     */
    public static b2TreeStats b2World_OverlapAABB(b2WorldId worldId, b2Vec2 origin, b2AABB aabb, b2QueryFilter filter, ClosureObject<b2OverlapResultCallbackFcn> fcn, VoidPointer context) {
        return new b2TreeStats(b2World_OverlapAABB_internal(worldId.getPointer(), origin.getPointer(), aabb.getPointer(), filter.getPointer(), fcn.getPointer(), context.getPointer(), 0), true);
    }

    /**
     * Overlap test for all shapes that *potentially* overlap the provided AABB. The AABB is relative
     * to the origin, which keeps the test precise far from the world origin in large world mode. Near
     * the origin pass b2Pos_zero and a world AABB.
     */
    public static void b2World_OverlapAABB(b2WorldId worldId, b2Vec2 origin, b2AABB aabb, b2QueryFilter filter, ClosureObject<b2OverlapResultCallbackFcn> fcn, VoidPointer context, b2TreeStats _retPar) {
        b2World_OverlapAABB_internal(worldId.getPointer(), origin.getPointer(), aabb.getPointer(), filter.getPointer(), fcn.getPointer(), context.getPointer(), _retPar.getPointer());
    }

    public static native long b2World_OverlapAABB_internal(long worldId, long origin, long aabb, long filter, long fcn, long context, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2TreeStats* _ret = (b2TreeStats*) (_retPar == 0 ? malloc(sizeof(b2TreeStats)) : (void*)_retPar);
    	*_ret = b2World_OverlapAABB(*(b2WorldId*)worldId, *(b2Pos*)origin, *(b2AABB*)aabb, *(b2QueryFilter*)filter, (b2OverlapResultCallbackFcn *)fcn, (void *)context);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Overlap test for all shapes that overlap the provided shape proxy. The proxy points are relative
     * to the origin. Near the origin pass b2Pos_zero and world points.
     */
    public static b2TreeStats b2World_OverlapShape(b2WorldId worldId, b2Vec2 origin, b2ShapeProxy.b2ShapeProxyPointer proxy, b2QueryFilter filter, ClosureObject<b2OverlapResultCallbackFcn> fcn, VoidPointer context) {
        return new b2TreeStats(b2World_OverlapShape_internal(worldId.getPointer(), origin.getPointer(), proxy.getPointer(), filter.getPointer(), fcn.getPointer(), context.getPointer(), 0), true);
    }

    /**
     * Overlap test for all shapes that overlap the provided shape proxy. The proxy points are relative
     * to the origin. Near the origin pass b2Pos_zero and world points.
     */
    public static void b2World_OverlapShape(b2WorldId worldId, b2Vec2 origin, b2ShapeProxy.b2ShapeProxyPointer proxy, b2QueryFilter filter, ClosureObject<b2OverlapResultCallbackFcn> fcn, VoidPointer context, b2TreeStats _retPar) {
        b2World_OverlapShape_internal(worldId.getPointer(), origin.getPointer(), proxy.getPointer(), filter.getPointer(), fcn.getPointer(), context.getPointer(), _retPar.getPointer());
    }

    public static native long b2World_OverlapShape_internal(long worldId, long origin, long proxy, long filter, long fcn, long context, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2TreeStats* _ret = (b2TreeStats*) (_retPar == 0 ? malloc(sizeof(b2TreeStats)) : (void*)_retPar);
    	*_ret = b2World_OverlapShape(*(b2WorldId*)worldId, *(b2Pos*)origin, (const b2ShapeProxy *)proxy, *(b2QueryFilter*)filter, (b2OverlapResultCallbackFcn *)fcn, (void *)context);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Cast a ray into the world to collect shapes in the path of the ray. Your callback function
     * controls whether you get the closest point, any point, or n-points.
     * @note The callback function may receive shapes in any order
     * @param worldId The world to cast the ray against
     * @param origin The start point of the ray
     * @param translation The translation of the ray from the start point to the end point
     * @param filter Contains bit flags to filter unwanted shapes from the results
     * @param fcn A user implemented callback function
     * @param context A user context that is passed along to the callback function
     * @return traversal performance counters
     */
    public static b2TreeStats b2World_CastRay(b2WorldId worldId, b2Vec2 origin, b2Vec2 translation, b2QueryFilter filter, ClosureObject<b2CastResultCallbackFcn> fcn, VoidPointer context) {
        return new b2TreeStats(b2World_CastRay_internal(worldId.getPointer(), origin.getPointer(), translation.getPointer(), filter.getPointer(), fcn.getPointer(), context.getPointer(), 0), true);
    }

    /**
     * Cast a ray into the world to collect shapes in the path of the ray. Your callback function
     * controls whether you get the closest point, any point, or n-points.
     * @note The callback function may receive shapes in any order
     * @param worldId The world to cast the ray against
     * @param origin The start point of the ray
     * @param translation The translation of the ray from the start point to the end point
     * @param filter Contains bit flags to filter unwanted shapes from the results
     * @param fcn A user implemented callback function
     * @param context A user context that is passed along to the callback function
     * @return traversal performance counters
     */
    public static void b2World_CastRay(b2WorldId worldId, b2Vec2 origin, b2Vec2 translation, b2QueryFilter filter, ClosureObject<b2CastResultCallbackFcn> fcn, VoidPointer context, b2TreeStats _retPar) {
        b2World_CastRay_internal(worldId.getPointer(), origin.getPointer(), translation.getPointer(), filter.getPointer(), fcn.getPointer(), context.getPointer(), _retPar.getPointer());
    }

    public static native long b2World_CastRay_internal(long worldId, long origin, long translation, long filter, long fcn, long context, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2TreeStats* _ret = (b2TreeStats*) (_retPar == 0 ? malloc(sizeof(b2TreeStats)) : (void*)_retPar);
    	*_ret = b2World_CastRay(*(b2WorldId*)worldId, *(b2Pos*)origin, *(b2Vec2*)translation, *(b2QueryFilter*)filter, (b2CastResultCallbackFcn *)fcn, (void *)context);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Cast a ray into the world to collect the closest hit. This is a convenience function. Ignores
     * initial overlap. This is less general than b2World_CastRay() and does not allow for custom
     * filtering.
     */
    public static b2RayResult b2World_CastRayClosest(b2WorldId worldId, b2Vec2 origin, b2Vec2 translation, b2QueryFilter filter) {
        return new b2RayResult(b2World_CastRayClosest_internal(worldId.getPointer(), origin.getPointer(), translation.getPointer(), filter.getPointer(), 0), true);
    }

    /**
     * Cast a ray into the world to collect the closest hit. This is a convenience function. Ignores
     * initial overlap. This is less general than b2World_CastRay() and does not allow for custom
     * filtering.
     */
    public static void b2World_CastRayClosest(b2WorldId worldId, b2Vec2 origin, b2Vec2 translation, b2QueryFilter filter, b2RayResult _retPar) {
        b2World_CastRayClosest_internal(worldId.getPointer(), origin.getPointer(), translation.getPointer(), filter.getPointer(), _retPar.getPointer());
    }

    public static native long b2World_CastRayClosest_internal(long worldId, long origin, long translation, long filter, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2RayResult* _ret = (b2RayResult*) (_retPar == 0 ? malloc(sizeof(b2RayResult)) : (void*)_retPar);
    	*_ret = b2World_CastRayClosest(*(b2WorldId*)worldId, *(b2Pos*)origin, *(b2Vec2*)translation, *(b2QueryFilter*)filter);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Cast a shape through the world. Similar to a ray cast except that a shape is cast instead of a
     * point. The proxy points are relative to the origin. Callback points are world positions.
     * @see Box2d#b2World_CastRay
     */
    public static b2TreeStats b2World_CastShape(b2WorldId worldId, b2Vec2 origin, b2ShapeProxy.b2ShapeProxyPointer proxy, b2Vec2 translation, b2QueryFilter filter, ClosureObject<b2CastResultCallbackFcn> fcn, VoidPointer context) {
        return new b2TreeStats(b2World_CastShape_internal(worldId.getPointer(), origin.getPointer(), proxy.getPointer(), translation.getPointer(), filter.getPointer(), fcn.getPointer(), context.getPointer(), 0), true);
    }

    /**
     * Cast a shape through the world. Similar to a ray cast except that a shape is cast instead of a
     * point. The proxy points are relative to the origin. Callback points are world positions.
     * @see Box2d#b2World_CastRay
     */
    public static void b2World_CastShape(b2WorldId worldId, b2Vec2 origin, b2ShapeProxy.b2ShapeProxyPointer proxy, b2Vec2 translation, b2QueryFilter filter, ClosureObject<b2CastResultCallbackFcn> fcn, VoidPointer context, b2TreeStats _retPar) {
        b2World_CastShape_internal(worldId.getPointer(), origin.getPointer(), proxy.getPointer(), translation.getPointer(), filter.getPointer(), fcn.getPointer(), context.getPointer(), _retPar.getPointer());
    }

    public static native long b2World_CastShape_internal(long worldId, long origin, long proxy, long translation, long filter, long fcn, long context, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2TreeStats* _ret = (b2TreeStats*) (_retPar == 0 ? malloc(sizeof(b2TreeStats)) : (void*)_retPar);
    	*_ret = b2World_CastShape(*(b2WorldId*)worldId, *(b2Pos*)origin, (const b2ShapeProxy *)proxy, *(b2Vec2*)translation, *(b2QueryFilter*)filter, (b2CastResultCallbackFcn *)fcn, (void *)context);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Cast a capsule mover through the world. This is a special shape cast that handles sliding along
     * other shapes while reducing clipping. The mover capsule is relative to the origin. Near the
     * origin pass b2Pos_zero and a world capsule. Returns the translation fraction at the first hit.
     */
    public static float b2World_CastMover(b2WorldId worldId, b2Vec2 origin, b2Capsule.b2CapsulePointer mover, b2Vec2 translation, b2QueryFilter filter) {
        return b2World_CastMover_internal(worldId.getPointer(), origin.getPointer(), mover.getPointer(), translation.getPointer(), filter.getPointer());
    }

    public static native float b2World_CastMover_internal(long worldId, long origin, long mover, long translation, long filter);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2World_CastMover(*(b2WorldId*)worldId, *(b2Pos*)origin, (const b2Capsule *)mover, *(b2Vec2*)translation, *(b2QueryFilter*)filter);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Collide a capsule mover with the world, gathering collision planes that can be fed to
     * b2SolvePlanes. Useful for kinematic character movement. The mover capsule and the resulting
     * planes are relative to the origin.
     */
    public static void b2World_CollideMover(b2WorldId worldId, b2Vec2 origin, b2Capsule.b2CapsulePointer mover, b2QueryFilter filter, ClosureObject<b2PlaneResultCallbackFcn> fcn, VoidPointer context) {
        b2World_CollideMover_internal(worldId.getPointer(), origin.getPointer(), mover.getPointer(), filter.getPointer(), fcn.getPointer(), context.getPointer());
    }

    public static native void b2World_CollideMover_internal(long worldId, long origin, long mover, long filter, long fcn, long context);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2World_CollideMover(*(b2WorldId*)worldId, *(b2Pos*)origin, (const b2Capsule *)mover, *(b2QueryFilter*)filter, (b2PlaneResultCallbackFcn *)fcn, (void *)context);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Enable/disable sleep. If your application does not need sleeping, you can gain some performance
     * by disabling sleep completely at the world level.
     * @see b2WorldDef
     */
    public static void b2World_EnableSleeping(b2WorldId worldId, boolean flag) {
        b2World_EnableSleeping_internal(worldId.getPointer(), flag);
    }

    public static native void b2World_EnableSleeping_internal(long worldId, boolean flag);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, flag, 1, return);
    	b2World_EnableSleeping(*(b2WorldId*)worldId, (bool)flag);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Is body sleeping enabled?
     */
    public static boolean b2World_IsSleepingEnabled(b2WorldId worldId) {
        return b2World_IsSleepingEnabled_internal(worldId.getPointer());
    }

    public static native boolean b2World_IsSleepingEnabled_internal(long worldId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2World_IsSleepingEnabled(*(b2WorldId*)worldId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Enable/disable continuous collision between dynamic and static bodies. Generally you should keep
     * continuous collision enabled to prevent fast moving objects from going through static objects.
     * The performance gain from disabling continuous collision is minor.
     * @see b2WorldDef
     */
    public static void b2World_EnableContinuous(b2WorldId worldId, boolean flag) {
        b2World_EnableContinuous_internal(worldId.getPointer(), flag);
    }

    public static native void b2World_EnableContinuous_internal(long worldId, boolean flag);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, flag, 1, return);
    	b2World_EnableContinuous(*(b2WorldId*)worldId, (bool)flag);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Is continuous collision enabled?
     */
    public static boolean b2World_IsContinuousEnabled(b2WorldId worldId) {
        return b2World_IsContinuousEnabled_internal(worldId.getPointer());
    }

    public static native boolean b2World_IsContinuousEnabled_internal(long worldId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2World_IsContinuousEnabled(*(b2WorldId*)worldId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Adjust the restitution threshold. It is recommended not to make this value very small because it
     * will prevent bodies from sleeping. Usually in meters per second.
     * @see b2WorldDef
     */
    public static void b2World_SetRestitutionThreshold(b2WorldId worldId, float value) {
        b2World_SetRestitutionThreshold_internal(worldId.getPointer(), value);
    }

    public static native void b2World_SetRestitutionThreshold_internal(long worldId, float value);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2World_SetRestitutionThreshold(*(b2WorldId*)worldId, (float)value);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the restitution speed threshold. Usually in meters per second.
     */
    public static float b2World_GetRestitutionThreshold(b2WorldId worldId) {
        return b2World_GetRestitutionThreshold_internal(worldId.getPointer());
    }

    public static native float b2World_GetRestitutionThreshold_internal(long worldId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2World_GetRestitutionThreshold(*(b2WorldId*)worldId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the number of iterations used by the restitution solver.
     * @see B2_MAX_RESTITUTION_ITERATIONS
     */
    public static void b2World_SetRestitutionIterations(b2WorldId worldId, int iterations) {
        b2World_SetRestitutionIterations_internal(worldId.getPointer(), iterations);
    }

    public static native void b2World_SetRestitutionIterations_internal(long worldId, int iterations);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, iterations, 1, return);
    	b2World_SetRestitutionIterations(*(b2WorldId*)worldId, (int)iterations);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the number of iterations used by the restitution solver.
     */
    public static int b2World_GetRestitutionIterations(b2WorldId worldId) {
        return b2World_GetRestitutionIterations_internal(worldId.getPointer());
    }

    public static native int b2World_GetRestitutionIterations_internal(long worldId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jint)b2World_GetRestitutionIterations(*(b2WorldId*)worldId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Enable/disable restitution propagation.
     * @see b2WorldDef::enableRestitutionPropagation
     */
    public static void b2World_EnableRestitutionPropagation(b2WorldId worldId, boolean flag) {
        b2World_EnableRestitutionPropagation_internal(worldId.getPointer(), flag);
    }

    public static native void b2World_EnableRestitutionPropagation_internal(long worldId, boolean flag);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, flag, 1, return);
    	b2World_EnableRestitutionPropagation(*(b2WorldId*)worldId, (bool)flag);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Is restitution propagation enabled?
     */
    public static boolean b2World_IsRestitutionPropagationEnabled(b2WorldId worldId) {
        return b2World_IsRestitutionPropagationEnabled_internal(worldId.getPointer());
    }

    public static native boolean b2World_IsRestitutionPropagationEnabled_internal(long worldId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2World_IsRestitutionPropagationEnabled(*(b2WorldId*)worldId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Adjust the hit event threshold. This controls the collision speed needed to generate a
     * b2ContactHitEvent. Usually in meters per second.
     * @see b2WorldDef::hitEventThreshold
     */
    public static void b2World_SetHitEventThreshold(b2WorldId worldId, float value) {
        b2World_SetHitEventThreshold_internal(worldId.getPointer(), value);
    }

    public static native void b2World_SetHitEventThreshold_internal(long worldId, float value);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2World_SetHitEventThreshold(*(b2WorldId*)worldId, (float)value);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the hit event speed threshold. Usually in meters per second.
     */
    public static float b2World_GetHitEventThreshold(b2WorldId worldId) {
        return b2World_GetHitEventThreshold_internal(worldId.getPointer());
    }

    public static native float b2World_GetHitEventThreshold_internal(long worldId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2World_GetHitEventThreshold(*(b2WorldId*)worldId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Register the custom filter callback. This is optional.
     */
    public static void b2World_SetCustomFilterCallback(b2WorldId worldId, ClosureObject<b2CustomFilterCallbackFcn> fcn, VoidPointer context) {
        b2World_SetCustomFilterCallback_internal(worldId.getPointer(), fcn.getPointer(), context.getPointer());
    }

    public static native void b2World_SetCustomFilterCallback_internal(long worldId, long fcn, long context);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2World_SetCustomFilterCallback(*(b2WorldId*)worldId, (b2CustomFilterCallbackFcn *)fcn, (void *)context);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Register the pre-solve and pre-continuous callbacks. This is optional.
     */
    public static void b2World_SetPreSolveCallback(b2WorldId worldId, ClosureObject<b2PreSolveCallbackFcn> preSolveFcn, ClosureObject<b2PreContinuousCallbackFcn> preContinuousFcn, VoidPointer context) {
        b2World_SetPreSolveCallback_internal(worldId.getPointer(), preSolveFcn.getPointer(), preContinuousFcn.getPointer(), context.getPointer());
    }

    public static native void b2World_SetPreSolveCallback_internal(long worldId, long preSolveFcn, long preContinuousFcn, long context);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2World_SetPreSolveCallback(*(b2WorldId*)worldId, (b2PreSolveCallbackFcn *)preSolveFcn, (b2PreContinuousCallbackFcn *)preContinuousFcn, (void *)context);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Set the gravity vector for the entire world. Box2D has no concept of an up direction and this is
     * left as a decision for the application. Usually in m/s^2.
     * @see b2WorldDef
     */
    public static void b2World_SetGravity(b2WorldId worldId, b2Vec2 gravity) {
        b2World_SetGravity_internal(worldId.getPointer(), gravity.getPointer());
    }

    public static native void b2World_SetGravity_internal(long worldId, long gravity);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2World_SetGravity(*(b2WorldId*)worldId, *(b2Vec2*)gravity);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the gravity vector
     */
    public static b2Vec2 b2World_GetGravity(b2WorldId worldId) {
        return new b2Vec2(b2World_GetGravity_internal(worldId.getPointer(), 0), true);
    }

    /**
     * Get the gravity vector
     */
    public static void b2World_GetGravity(b2WorldId worldId, b2Vec2 _retPar) {
        b2World_GetGravity_internal(worldId.getPointer(), _retPar.getPointer());
    }

    public static native long b2World_GetGravity_internal(long worldId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2World_GetGravity(*(b2WorldId*)worldId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Apply a radial explosion
     * @param worldId The world id
     * @param explosionDef The explosion definition
     */
    public static void b2World_Explode(b2WorldId worldId, b2ExplosionDef.b2ExplosionDefPointer explosionDef) {
        b2World_Explode_internal(worldId.getPointer(), explosionDef.getPointer());
    }

    public static native void b2World_Explode_internal(long worldId, long explosionDef);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2World_Explode(*(b2WorldId*)worldId, (const b2ExplosionDef *)explosionDef);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Adjust contact tuning parameters
     * @param worldId The world id
     * @param hertz The contact stiffness (cycles per second)
     * @param dampingRatio The contact bounciness with 1 being critical damping (non-dimensional)
     * @param pushSpeed The maximum contact constraint push out speed (meters per second)
     * @note Advanced feature
     */
    public static void b2World_SetContactTuning(b2WorldId worldId, float hertz, float dampingRatio, float pushSpeed) {
        b2World_SetContactTuning_internal(worldId.getPointer(), hertz, dampingRatio, pushSpeed);
    }

    public static native void b2World_SetContactTuning_internal(long worldId, float hertz, float dampingRatio, float pushSpeed);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2World_SetContactTuning(*(b2WorldId*)worldId, (float)hertz, (float)dampingRatio, (float)pushSpeed);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the contact tuning.
     */
    public static void b2World_GetContactTuning(b2WorldId worldId, FloatPointer hertz, FloatPointer dampingRatio, FloatPointer pushSpeed) {
        b2World_GetContactTuning_internal(worldId.getPointer(), hertz.getPointer(), dampingRatio.getPointer(), pushSpeed.getPointer());
    }

    public static native void b2World_GetContactTuning_internal(long worldId, long hertz, long dampingRatio, long pushSpeed);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2World_GetContactTuning(*(b2WorldId*)worldId, (float *)hertz, (float *)dampingRatio, (float *)pushSpeed);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Set the contact point recycling distance. Setting this to zero disables contact point recycling.
     * Usually in meters.
     */
    public static void b2World_SetContactRecycleDistance(b2WorldId worldId, float recycleDistance) {
        b2World_SetContactRecycleDistance_internal(worldId.getPointer(), recycleDistance);
    }

    public static native void b2World_SetContactRecycleDistance_internal(long worldId, float recycleDistance);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2World_SetContactRecycleDistance(*(b2WorldId*)worldId, (float)recycleDistance);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the contact point recycling distance. Usually in meters.
     */
    public static float b2World_GetContactRecycleDistance(b2WorldId worldId) {
        return b2World_GetContactRecycleDistance_internal(worldId.getPointer());
    }

    public static native float b2World_GetContactRecycleDistance_internal(long worldId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2World_GetContactRecycleDistance(*(b2WorldId*)worldId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the maximum linear speed. Usually in m/s.
     */
    public static void b2World_SetMaxLinearSpeed(b2WorldId worldId, float maximumLinearSpeed) {
        b2World_SetMaxLinearSpeed_internal(worldId.getPointer(), maximumLinearSpeed);
    }

    public static native void b2World_SetMaxLinearSpeed_internal(long worldId, float maximumLinearSpeed);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2World_SetMaxLinearSpeed(*(b2WorldId*)worldId, (float)maximumLinearSpeed);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the maximum linear speed. Usually in m/s.
     */
    public static float b2World_GetMaxLinearSpeed(b2WorldId worldId) {
        return b2World_GetMaxLinearSpeed_internal(worldId.getPointer());
    }

    public static native float b2World_GetMaxLinearSpeed_internal(long worldId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2World_GetMaxLinearSpeed(*(b2WorldId*)worldId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Enable/disable constraint warm starting. Advanced feature for testing. Disabling warm starting
     * greatly reduces stability and provides no performance gain.
     */
    public static void b2World_EnableWarmStarting(b2WorldId worldId, boolean flag) {
        b2World_EnableWarmStarting_internal(worldId.getPointer(), flag);
    }

    public static native void b2World_EnableWarmStarting_internal(long worldId, boolean flag);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, flag, 1, return);
    	b2World_EnableWarmStarting(*(b2WorldId*)worldId, (bool)flag);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Is constraint warm starting enabled?
     */
    public static boolean b2World_IsWarmStartingEnabled(b2WorldId worldId) {
        return b2World_IsWarmStartingEnabled_internal(worldId.getPointer());
    }

    public static native boolean b2World_IsWarmStartingEnabled_internal(long worldId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2World_IsWarmStartingEnabled(*(b2WorldId*)worldId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Force SSE2 to be used even when AVX2 is available. This is for testing.
     */
    public static void b2World_EnableSSE2Fallback(b2WorldId worldId, boolean flag) {
        b2World_EnableSSE2Fallback_internal(worldId.getPointer(), flag);
    }

    public static native void b2World_EnableSSE2Fallback_internal(long worldId, boolean flag);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, flag, 1, return);
    	b2World_EnableSSE2Fallback(*(b2WorldId*)worldId, (bool)flag);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the number of awake bodies.
     */
    public static int b2World_GetAwakeBodyCount(b2WorldId worldId) {
        return b2World_GetAwakeBodyCount_internal(worldId.getPointer());
    }

    public static native int b2World_GetAwakeBodyCount_internal(long worldId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jint)b2World_GetAwakeBodyCount(*(b2WorldId*)worldId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the current world performance profile
     */
    public static b2Profile b2World_GetProfile(b2WorldId worldId) {
        return new b2Profile(b2World_GetProfile_internal(worldId.getPointer(), 0), true);
    }

    /**
     * Get the current world performance profile
     */
    public static void b2World_GetProfile(b2WorldId worldId, b2Profile _retPar) {
        b2World_GetProfile_internal(worldId.getPointer(), _retPar.getPointer());
    }

    public static native long b2World_GetProfile_internal(long worldId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Profile* _ret = (b2Profile*) (_retPar == 0 ? malloc(sizeof(b2Profile)) : (void*)_retPar);
    	*_ret = b2World_GetProfile(*(b2WorldId*)worldId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get world counters and sizes
     */
    public static b2Counters b2World_GetCounters(b2WorldId worldId) {
        return new b2Counters(b2World_GetCounters_internal(worldId.getPointer(), 0), true);
    }

    /**
     * Get world counters and sizes
     */
    public static void b2World_GetCounters(b2WorldId worldId, b2Counters _retPar) {
        b2World_GetCounters_internal(worldId.getPointer(), _retPar.getPointer());
    }

    public static native long b2World_GetCounters_internal(long worldId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Counters* _ret = (b2Counters*) (_retPar == 0 ? malloc(sizeof(b2Counters)) : (void*)_retPar);
    	*_ret = b2World_GetCounters(*(b2WorldId*)worldId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get max capacity. This can be used with b2WorldDef to avoid run-time allocations and copies
     */
    public static b2Capacity b2World_GetMaxCapacity(b2WorldId worldId) {
        return new b2Capacity(b2World_GetMaxCapacity_internal(worldId.getPointer(), 0), true);
    }

    /**
     * Get max capacity. This can be used with b2WorldDef to avoid run-time allocations and copies
     */
    public static void b2World_GetMaxCapacity(b2WorldId worldId, b2Capacity _retPar) {
        b2World_GetMaxCapacity_internal(worldId.getPointer(), _retPar.getPointer());
    }

    public static native long b2World_GetMaxCapacity_internal(long worldId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Capacity* _ret = (b2Capacity*) (_retPar == 0 ? malloc(sizeof(b2Capacity)) : (void*)_retPar);
    	*_ret = b2World_GetMaxCapacity(*(b2WorldId*)worldId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the user data pointer.
     */
    public static void b2World_SetUserData(b2WorldId worldId, VoidPointer userData) {
        b2World_SetUserData_internal(worldId.getPointer(), userData.getPointer());
    }

    public static native void b2World_SetUserData_internal(long worldId, long userData);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2World_SetUserData(*(b2WorldId*)worldId, (void *)userData);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the user data pointer.
     */
    public static VoidPointer b2World_GetUserData(b2WorldId worldId) {
        return new VoidPointer(b2World_GetUserData_internal(worldId.getPointer()), false);
    }

    /**
     * Get the user data pointer.
     */
    public static void b2World_GetUserData(b2WorldId worldId, VoidPointer _retPar) {
        _retPar.setPointer(b2World_GetUserData_internal(worldId.getPointer()));
    }

    public static native long b2World_GetUserData_internal(long worldId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jlong)b2World_GetUserData(*(b2WorldId*)worldId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the friction callback. Passing NULL resets to default.
     */
    public static void b2World_SetFrictionCallback(b2WorldId worldId, ClosureObject<b2FrictionCallbackFcn> callback) {
        b2World_SetFrictionCallback_internal(worldId.getPointer(), callback.getPointer());
    }

    public static native void b2World_SetFrictionCallback_internal(long worldId, long callback);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2World_SetFrictionCallback(*(b2WorldId*)worldId, (b2FrictionCallbackFcn *)callback);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Set the restitution callback. Passing NULL resets to default.
     */
    public static void b2World_SetRestitutionCallback(b2WorldId worldId, ClosureObject<b2RestitutionCallbackFcn> callback) {
        b2World_SetRestitutionCallback_internal(worldId.getPointer(), callback.getPointer());
    }

    public static native void b2World_SetRestitutionCallback_internal(long worldId, long callback);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2World_SetRestitutionCallback(*(b2WorldId*)worldId, (b2RestitutionCallbackFcn *)callback);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Set the worker count. Must be in the range [1, B2_MAX_WORKERS]
     */
    public static void b2World_SetWorkerCount(b2WorldId worldId, int count) {
        b2World_SetWorkerCount_internal(worldId.getPointer(), count);
    }

    public static native void b2World_SetWorkerCount_internal(long worldId, int count);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, count, 1, return);
    	b2World_SetWorkerCount(*(b2WorldId*)worldId, (int)count);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the worker count.
     */
    public static int b2World_GetWorkerCount(b2WorldId worldId) {
        return b2World_GetWorkerCount_internal(worldId.getPointer());
    }

    public static native int b2World_GetWorkerCount_internal(long worldId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jint)b2World_GetWorkerCount(*(b2WorldId*)worldId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Dump memory stats to box2d_memory.txt
     */
    public static void b2World_DumpMemoryStats(b2WorldId worldId) {
        b2World_DumpMemoryStats_internal(worldId.getPointer());
    }

    public static native void b2World_DumpMemoryStats_internal(long worldId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2World_DumpMemoryStats(*(b2WorldId*)worldId);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * This is for internal testing
     */
    public static void b2World_RebuildStaticTree(b2WorldId worldId) {
        b2World_RebuildStaticTree_internal(worldId.getPointer());
    }

    public static native void b2World_RebuildStaticTree_internal(long worldId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2World_RebuildStaticTree(*(b2WorldId*)worldId);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Compute a hash of the simulation state. Use this to detect desyncs, for example in rollback
     * resimulation.
     */
    public static long b2World_GetStateHash(b2WorldId worldId) {
        return b2World_GetStateHash_internal(worldId.getPointer());
    }

    public static native long b2World_GetStateHash_internal(long worldId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jlong)b2World_GetStateHash(*(b2WorldId*)worldId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Create a recording buffer. The buffer grows on demand. @p byteCapacity pre-sizes it to avoid
     * reallocations during a known-length session. Pass 0 for a small default.
     * @return A recording handle, freed with b2DestroyRecording
     */
    public static b2Recording.b2RecordingPointer b2CreateRecording(int byteCapacity) {
        return new b2Recording.b2RecordingPointer(b2CreateRecording_internal(byteCapacity), false);
    }

    /**
     * Create a recording buffer. The buffer grows on demand. @p byteCapacity pre-sizes it to avoid
     * reallocations during a known-length session. Pass 0 for a small default.
     * @return A recording handle, freed with b2DestroyRecording
     */
    public static void b2CreateRecording(int byteCapacity, b2Recording.b2RecordingPointer _retPar) {
        _retPar.setPointer(b2CreateRecording_internal(byteCapacity));
    }

    public static native long b2CreateRecording_internal(int byteCapacity);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, byteCapacity, 0, return 0);
    	return (jlong)b2CreateRecording((int)byteCapacity);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Destroy a recording buffer and free its memory.
     */
    public static void b2DestroyRecording(b2Recording.b2RecordingPointer recording) {
        b2DestroyRecording_internal(recording.getPointer());
    }

    public static native void b2DestroyRecording_internal(long recording);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2DestroyRecording((b2Recording *)recording);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get a pointer to the recorded bytes, for saving to a file or transmitting. Valid until the next
     * recording call or b2DestroyRecording.
     */
    public static UBytePointer b2Recording_GetData(b2Recording.b2RecordingPointer recording) {
        return new UBytePointer(b2Recording_GetData_internal(recording.getPointer()), false);
    }

    /**
     * Get a pointer to the recorded bytes, for saving to a file or transmitting. Valid until the next
     * recording call or b2DestroyRecording.
     */
    public static void b2Recording_GetData(b2Recording.b2RecordingPointer recording, UBytePointer _retPar) {
        _retPar.setPointer(b2Recording_GetData_internal(recording.getPointer()));
    }

    public static native long b2Recording_GetData_internal(long recording);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jlong)b2Recording_GetData((const b2Recording *)recording);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the number of recorded bytes.
     */
    public static int b2Recording_GetSize(b2Recording.b2RecordingPointer recording) {
        return b2Recording_GetSize_internal(recording.getPointer());
    }

    public static native int b2Recording_GetSize_internal(long recording);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jint)b2Recording_GetSize((const b2Recording *)recording);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Begin recording the world into @p recording. Serializes a snapshot of the current world as the
     * seed, then logs every mutating call. Call at a step boundary, before or after creating bodies.
     * Start before the first step to capture the whole session. No effect if already recording or if
     * the world is locked.
     * @param worldId The world to record
     * @param recording A recording buffer from b2CreateRecording
     */
    public static void b2World_StartRecording(b2WorldId worldId, b2Recording.b2RecordingPointer recording) {
        b2World_StartRecording_internal(worldId.getPointer(), recording.getPointer());
    }

    public static native void b2World_StartRecording_internal(long worldId, long recording);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2World_StartRecording(*(b2WorldId*)worldId, (b2Recording *)recording);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Stop recording. The recording buffer keeps its bytes. Save and destroy it yourself.
     * @param worldId The world being recorded
     */
    public static void b2World_StopRecording(b2WorldId worldId) {
        b2World_StopRecording_internal(worldId.getPointer());
    }

    public static native void b2World_StopRecording_internal(long worldId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2World_StopRecording(*(b2WorldId*)worldId);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Save a recording buffer to a file. Convenience wrapper over your own file I/O.
     * @return false if the file could not be written
     */
    public static boolean b2Recording_SaveToFile(b2Recording.b2RecordingPointer recording, BytePointer path) {
        return b2Recording_SaveToFile_internal(recording.getPointer(), path.getPointer());
    }

    public static native boolean b2Recording_SaveToFile_internal(long recording, long path);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2Recording_SaveToFile((const b2Recording *)recording, (const char *)path);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Load a recording from a file into a new recording buffer. Convenience wrapper over your own file
     * I/O. Destroy the result with b2DestroyRecording.
     * @return NULL if the file is missing or unreadable
     */
    public static b2Recording.b2RecordingPointer b2CreateRecordingFromFile(BytePointer path) {
        return new b2Recording.b2RecordingPointer(b2CreateRecordingFromFile_internal(path.getPointer()), false);
    }

    /**
     * Load a recording from a file into a new recording buffer. Convenience wrapper over your own file
     * I/O. Destroy the result with b2DestroyRecording.
     * @return NULL if the file is missing or unreadable
     */
    public static void b2CreateRecordingFromFile(BytePointer path, b2Recording.b2RecordingPointer _retPar) {
        _retPar.setPointer(b2CreateRecordingFromFile_internal(path.getPointer()));
    }

    public static native long b2CreateRecordingFromFile_internal(long path);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jlong)b2CreateRecordingFromFile((const char *)path);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Write a snapshot of the world's simulation state into a caller-owned buffer. Call once with
     * image == NULL to get the required size, then again with a buffer of at least that size. Must be
     * called at a step boundary.
     * @param worldId The world to snapshot
     * @param image Destination buffer, or NULL to query the size
     * @param capacity Size of image in bytes, ignored when querying
     * @return The number of bytes the snapshot needs. If it exceeds capacity nothing is written.
     *         Returns 0 if the world is mid-step.
     */
    public static int b2World_GetSnapshot(b2WorldId worldId, UBytePointer image, int capacity) {
        return b2World_GetSnapshot_internal(worldId.getPointer(), image.getPointer(), capacity);
    }

    public static native int b2World_GetSnapshot_internal(long worldId, long image, int capacity);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, capacity, 2, return 0);
    	return (jint)b2World_GetSnapshot(*(b2WorldId*)worldId, (uint8_t *)image, (int)capacity);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Restore a world's simulation state from a snapshot image. The b2WorldId and ids held from this
     * same world stay valid for objects that existed at the snapshot instant. Callbacks and threading
     * configuration are preserved. User data on shapes, bodies, and joints is nulled.
     * @param worldId The world to restore into
     * @param image A snapshot image produced by b2World_GetSnapshot
     * @param size Size of image in bytes
     * @return true on success. On a rejected image (bad magic, version, or layout) the world is left
     *         unchanged. A corrupt payload detected after the rebuild begins returns false and leaves
     *         the world unusable, so the caller must destroy it.
     */
    public static boolean b2World_RestoreFromSnapshot(b2WorldId worldId, UBytePointer image, int size) {
        return b2World_RestoreFromSnapshot_internal(worldId.getPointer(), image.getPointer(), size);
    }

    public static native boolean b2World_RestoreFromSnapshot_internal(long worldId, long image, int size);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, size, 2, return 0);
    	return (jboolean)b2World_RestoreFromSnapshot(*(b2WorldId*)worldId, (const uint8_t *)image, (int)size);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Create a new world from a snapshot image. This is mainly useful for replay. Callbacks are reset
     * to default.
     * @param image A snapshot image produced by b2World_GetSnapshot
     * @param size Size of image in bytes
     * @param workerCount Worker count for the new world. 0 uses the serial single-worker fallback.
     * @return The new world id, or b2_nullWorldId on failure.
     */
    public static b2WorldId b2CreateWorldFromSnapshot(UBytePointer image, int size, int workerCount) {
        return new b2WorldId(b2CreateWorldFromSnapshot_internal(image.getPointer(), size, workerCount, 0), true);
    }

    /**
     * Create a new world from a snapshot image. This is mainly useful for replay. Callbacks are reset
     * to default.
     * @param image A snapshot image produced by b2World_GetSnapshot
     * @param size Size of image in bytes
     * @param workerCount Worker count for the new world. 0 uses the serial single-worker fallback.
     * @return The new world id, or b2_nullWorldId on failure.
     */
    public static void b2CreateWorldFromSnapshot(UBytePointer image, int size, int workerCount, b2WorldId _retPar) {
        b2CreateWorldFromSnapshot_internal(image.getPointer(), size, workerCount, _retPar.getPointer());
    }

    public static native long b2CreateWorldFromSnapshot_internal(long image, int size, int workerCount, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, workerCount, 2, return 0);
    	CHECK_AND_THROW_C_TYPE(env, int, size, 1, return 0);
    	b2WorldId* _ret = (b2WorldId*) (_retPar == 0 ? malloc(sizeof(b2WorldId)) : (void*)_retPar);
    	*_ret = b2CreateWorldFromSnapshot((const uint8_t *)image, (int)size, (int)workerCount);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Create a rigid body given a definition. No reference to the definition is retained. So you can
     * create the definition on the stack and pass it as a pointer.
     * @code{.c}
     * b2BodyDef bodyDef = b2DefaultBodyDef();
     * b2BodyId myBodyId = b2CreateBody(myWorldId, &bodyDef);
     * @endcode
     * @warning This function is locked during callbacks.
     */
    public static b2BodyId b2CreateBody(b2WorldId worldId, b2BodyDef.b2BodyDefPointer def) {
        return new b2BodyId(b2CreateBody_internal(worldId.getPointer(), def.getPointer(), 0), true);
    }

    /**
     * Create a rigid body given a definition. No reference to the definition is retained. So you can
     * create the definition on the stack and pass it as a pointer.
     * @code{.c}
     * b2BodyDef bodyDef = b2DefaultBodyDef();
     * b2BodyId myBodyId = b2CreateBody(myWorldId, &bodyDef);
     * @endcode
     * @warning This function is locked during callbacks.
     */
    public static void b2CreateBody(b2WorldId worldId, b2BodyDef.b2BodyDefPointer def, b2BodyId _retPar) {
        b2CreateBody_internal(worldId.getPointer(), def.getPointer(), _retPar.getPointer());
    }

    public static native long b2CreateBody_internal(long worldId, long def, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2BodyId* _ret = (b2BodyId*) (_retPar == 0 ? malloc(sizeof(b2BodyId)) : (void*)_retPar);
    	*_ret = b2CreateBody(*(b2WorldId*)worldId, (const b2BodyDef *)def);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Destroy a rigid body given an id. This destroys all shapes and joints attached to the body. Do
     * not keep references to the associated shapes and joints.
     */
    public static void b2DestroyBody(b2BodyId bodyId) {
        b2DestroyBody_internal(bodyId.getPointer());
    }

    public static native void b2DestroyBody_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2DestroyBody(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Body identifier validation. A valid body exists in a world and is non-null. This can be used to
     * detect orphaned ids. Provides validation for up to 64K allocations.
     */
    public static boolean b2Body_IsValid(b2BodyId id) {
        return b2Body_IsValid_internal(id.getPointer());
    }

    public static native boolean b2Body_IsValid_internal(long id);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2Body_IsValid(*(b2BodyId*)id);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the body type: static, kinematic, or dynamic
     */
    public static b2BodyType b2Body_GetType(b2BodyId bodyId) {
        return b2BodyType.getByIndex((int) b2Body_GetType_internal(bodyId.getPointer()));
    }

    public static native int b2Body_GetType_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jint)b2Body_GetType(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Change the body type. This is an expensive operation. This automatically updates the mass
     * properties regardless of the automatic mass setting.
     */
    public static void b2Body_SetType(b2BodyId bodyId, b2BodyType type) {
        b2Body_SetType_internal(bodyId.getPointer(), type.getIndex());
    }

    public static native void b2Body_SetType_internal(long bodyId, int type);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Body_SetType(*(b2BodyId*)bodyId, (b2BodyType)type);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Set the body name. See B2_NAME_LENGTH.
     */
    public static void b2Body_SetName(b2BodyId bodyId, BytePointer name) {
        b2Body_SetName_internal(bodyId.getPointer(), name.getPointer());
    }

    public static native void b2Body_SetName_internal(long bodyId, long name);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Body_SetName(*(b2BodyId*)bodyId, (const char *)name);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the body name.
     */
    public static BytePointer b2Body_GetName(b2BodyId bodyId) {
        return new BytePointer(b2Body_GetName_internal(bodyId.getPointer()), false);
    }

    /**
     * Get the body name.
     */
    public static void b2Body_GetName(b2BodyId bodyId, BytePointer _retPar) {
        _retPar.setPointer(b2Body_GetName_internal(bodyId.getPointer()));
    }

    public static native long b2Body_GetName_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jlong)b2Body_GetName(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the user data for a body
     */
    public static void b2Body_SetUserData(b2BodyId bodyId, VoidPointer userData) {
        b2Body_SetUserData_internal(bodyId.getPointer(), userData.getPointer());
    }

    public static native void b2Body_SetUserData_internal(long bodyId, long userData);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Body_SetUserData(*(b2BodyId*)bodyId, (void *)userData);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the user data stored in a body
     */
    public static VoidPointer b2Body_GetUserData(b2BodyId bodyId) {
        return new VoidPointer(b2Body_GetUserData_internal(bodyId.getPointer()), false);
    }

    /**
     * Get the user data stored in a body
     */
    public static void b2Body_GetUserData(b2BodyId bodyId, VoidPointer _retPar) {
        _retPar.setPointer(b2Body_GetUserData_internal(bodyId.getPointer()));
    }

    public static native long b2Body_GetUserData_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jlong)b2Body_GetUserData(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the world position of a body. This is the location of the body origin.
     */
    public static b2Vec2 b2Body_GetPosition(b2BodyId bodyId) {
        return new b2Vec2(b2Body_GetPosition_internal(bodyId.getPointer(), 0), true);
    }

    /**
     * Get the world position of a body. This is the location of the body origin.
     */
    public static void b2Body_GetPosition(b2BodyId bodyId, b2Vec2 _retPar) {
        b2Body_GetPosition_internal(bodyId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Body_GetPosition_internal(long bodyId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Pos* _ret = (b2Pos*) (_retPar == 0 ? malloc(sizeof(b2Pos)) : (void*)_retPar);
    	*_ret = b2Body_GetPosition(*(b2BodyId*)bodyId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the world rotation of a body as a cosine/sine pair (complex number)
     */
    public static b2Rot b2Body_GetRotation(b2BodyId bodyId) {
        return new b2Rot(b2Body_GetRotation_internal(bodyId.getPointer(), 0), true);
    }

    /**
     * Get the world rotation of a body as a cosine/sine pair (complex number)
     */
    public static void b2Body_GetRotation(b2BodyId bodyId, b2Rot _retPar) {
        b2Body_GetRotation_internal(bodyId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Body_GetRotation_internal(long bodyId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Rot* _ret = (b2Rot*) (_retPar == 0 ? malloc(sizeof(b2Rot)) : (void*)_retPar);
    	*_ret = b2Body_GetRotation(*(b2BodyId*)bodyId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the world transform of a body.
     */
    public static b2Transform b2Body_GetTransform(b2BodyId bodyId) {
        return new b2Transform(b2Body_GetTransform_internal(bodyId.getPointer(), 0), true);
    }

    /**
     * Get the world transform of a body.
     */
    public static void b2Body_GetTransform(b2BodyId bodyId, b2Transform _retPar) {
        b2Body_GetTransform_internal(bodyId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Body_GetTransform_internal(long bodyId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2WorldTransform* _ret = (b2WorldTransform*) (_retPar == 0 ? malloc(sizeof(b2WorldTransform)) : (void*)_retPar);
    	*_ret = b2Body_GetTransform(*(b2BodyId*)bodyId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the world transform of a body. This acts as a teleport and is fairly expensive.
     * @note Generally you should create a body with the intended transform.
     * @see b2BodyDef::position and b2BodyDef::rotation
     */
    public static void b2Body_SetTransform(b2BodyId bodyId, b2Vec2 position, b2Rot rotation) {
        b2Body_SetTransform_internal(bodyId.getPointer(), position.getPointer(), rotation.getPointer());
    }

    public static native void b2Body_SetTransform_internal(long bodyId, long position, long rotation);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Body_SetTransform(*(b2BodyId*)bodyId, *(b2Pos*)position, *(b2Rot*)rotation);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get a local point on a body given a world point
     */
    public static b2Vec2 b2Body_GetLocalPoint(b2BodyId bodyId, b2Vec2 worldPoint) {
        return new b2Vec2(b2Body_GetLocalPoint_internal(bodyId.getPointer(), worldPoint.getPointer(), 0), true);
    }

    /**
     * Get a local point on a body given a world point
     */
    public static void b2Body_GetLocalPoint(b2BodyId bodyId, b2Vec2 worldPoint, b2Vec2 _retPar) {
        b2Body_GetLocalPoint_internal(bodyId.getPointer(), worldPoint.getPointer(), _retPar.getPointer());
    }

    public static native long b2Body_GetLocalPoint_internal(long bodyId, long worldPoint, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2Body_GetLocalPoint(*(b2BodyId*)bodyId, *(b2Pos*)worldPoint);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get a world point on a body given a local point
     */
    public static b2Vec2 b2Body_GetWorldPoint(b2BodyId bodyId, b2Vec2 localPoint) {
        return new b2Vec2(b2Body_GetWorldPoint_internal(bodyId.getPointer(), localPoint.getPointer(), 0), true);
    }

    /**
     * Get a world point on a body given a local point
     */
    public static void b2Body_GetWorldPoint(b2BodyId bodyId, b2Vec2 localPoint, b2Vec2 _retPar) {
        b2Body_GetWorldPoint_internal(bodyId.getPointer(), localPoint.getPointer(), _retPar.getPointer());
    }

    public static native long b2Body_GetWorldPoint_internal(long bodyId, long localPoint, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Pos* _ret = (b2Pos*) (_retPar == 0 ? malloc(sizeof(b2Pos)) : (void*)_retPar);
    	*_ret = b2Body_GetWorldPoint(*(b2BodyId*)bodyId, *(b2Vec2*)localPoint);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get a local vector on a body given a world vector
     */
    public static b2Vec2 b2Body_GetLocalVector(b2BodyId bodyId, b2Vec2 worldVector) {
        return new b2Vec2(b2Body_GetLocalVector_internal(bodyId.getPointer(), worldVector.getPointer(), 0), true);
    }

    /**
     * Get a local vector on a body given a world vector
     */
    public static void b2Body_GetLocalVector(b2BodyId bodyId, b2Vec2 worldVector, b2Vec2 _retPar) {
        b2Body_GetLocalVector_internal(bodyId.getPointer(), worldVector.getPointer(), _retPar.getPointer());
    }

    public static native long b2Body_GetLocalVector_internal(long bodyId, long worldVector, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2Body_GetLocalVector(*(b2BodyId*)bodyId, *(b2Vec2*)worldVector);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get a world vector on a body given a local vector
     */
    public static b2Vec2 b2Body_GetWorldVector(b2BodyId bodyId, b2Vec2 localVector) {
        return new b2Vec2(b2Body_GetWorldVector_internal(bodyId.getPointer(), localVector.getPointer(), 0), true);
    }

    /**
     * Get a world vector on a body given a local vector
     */
    public static void b2Body_GetWorldVector(b2BodyId bodyId, b2Vec2 localVector, b2Vec2 _retPar) {
        b2Body_GetWorldVector_internal(bodyId.getPointer(), localVector.getPointer(), _retPar.getPointer());
    }

    public static native long b2Body_GetWorldVector_internal(long bodyId, long localVector, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2Body_GetWorldVector(*(b2BodyId*)bodyId, *(b2Vec2*)localVector);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the linear velocity of a body's center of mass. Usually in meters per second.
     */
    public static b2Vec2 b2Body_GetLinearVelocity(b2BodyId bodyId) {
        return new b2Vec2(b2Body_GetLinearVelocity_internal(bodyId.getPointer(), 0), true);
    }

    /**
     * Get the linear velocity of a body's center of mass. Usually in meters per second.
     */
    public static void b2Body_GetLinearVelocity(b2BodyId bodyId, b2Vec2 _retPar) {
        b2Body_GetLinearVelocity_internal(bodyId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Body_GetLinearVelocity_internal(long bodyId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2Body_GetLinearVelocity(*(b2BodyId*)bodyId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the angular velocity of a body in radians per second
     */
    public static float b2Body_GetAngularVelocity(b2BodyId bodyId) {
        return b2Body_GetAngularVelocity_internal(bodyId.getPointer());
    }

    public static native float b2Body_GetAngularVelocity_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Body_GetAngularVelocity(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the linear velocity of a body. Usually in meters per second.
     */
    public static void b2Body_SetLinearVelocity(b2BodyId bodyId, b2Vec2 linearVelocity) {
        b2Body_SetLinearVelocity_internal(bodyId.getPointer(), linearVelocity.getPointer());
    }

    public static native void b2Body_SetLinearVelocity_internal(long bodyId, long linearVelocity);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Body_SetLinearVelocity(*(b2BodyId*)bodyId, *(b2Vec2*)linearVelocity);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Set the angular velocity of a body in radians per second
     */
    public static void b2Body_SetAngularVelocity(b2BodyId bodyId, float angularVelocity) {
        b2Body_SetAngularVelocity_internal(bodyId.getPointer(), angularVelocity);
    }

    public static native void b2Body_SetAngularVelocity_internal(long bodyId, float angularVelocity);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Body_SetAngularVelocity(*(b2BodyId*)bodyId, (float)angularVelocity);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Set the velocity to reach the given transform after a given time step. The result will be close
     * but may not be exact. This is meant for kinematic bodies. The target is not applied if the
     * velocity would be below the sleep threshold and the body is currently asleep.
     * @param bodyId The body id
     * @param target The target transform for the body
     * @param timeStep The time step of the next call to b2World_Step
     * @param wake Option to wake the body or not
     */
    public static void b2Body_SetTargetTransform(b2BodyId bodyId, b2Transform target, float timeStep, boolean wake) {
        b2Body_SetTargetTransform_internal(bodyId.getPointer(), target.getPointer(), timeStep, wake);
    }

    public static native void b2Body_SetTargetTransform_internal(long bodyId, long target, float timeStep, boolean wake);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, wake, 3, return);
    	b2Body_SetTargetTransform(*(b2BodyId*)bodyId, *(b2WorldTransform*)target, (float)timeStep, (bool)wake);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the linear velocity of a local point attached to a body. Usually in meters per second.
     */
    public static b2Vec2 b2Body_GetLocalPointVelocity(b2BodyId bodyId, b2Vec2 localPoint) {
        return new b2Vec2(b2Body_GetLocalPointVelocity_internal(bodyId.getPointer(), localPoint.getPointer(), 0), true);
    }

    /**
     * Get the linear velocity of a local point attached to a body. Usually in meters per second.
     */
    public static void b2Body_GetLocalPointVelocity(b2BodyId bodyId, b2Vec2 localPoint, b2Vec2 _retPar) {
        b2Body_GetLocalPointVelocity_internal(bodyId.getPointer(), localPoint.getPointer(), _retPar.getPointer());
    }

    public static native long b2Body_GetLocalPointVelocity_internal(long bodyId, long localPoint, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2Body_GetLocalPointVelocity(*(b2BodyId*)bodyId, *(b2Vec2*)localPoint);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the linear velocity of a world point attached to a body. Usually in meters per second.
     */
    public static b2Vec2 b2Body_GetWorldPointVelocity(b2BodyId bodyId, b2Vec2 worldPoint) {
        return new b2Vec2(b2Body_GetWorldPointVelocity_internal(bodyId.getPointer(), worldPoint.getPointer(), 0), true);
    }

    /**
     * Get the linear velocity of a world point attached to a body. Usually in meters per second.
     */
    public static void b2Body_GetWorldPointVelocity(b2BodyId bodyId, b2Vec2 worldPoint, b2Vec2 _retPar) {
        b2Body_GetWorldPointVelocity_internal(bodyId.getPointer(), worldPoint.getPointer(), _retPar.getPointer());
    }

    public static native long b2Body_GetWorldPointVelocity_internal(long bodyId, long worldPoint, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2Body_GetWorldPointVelocity(*(b2BodyId*)bodyId, *(b2Pos*)worldPoint);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Apply a force at a world point. If the force is not applied at the center of mass, it will
     * generate a torque and affect the angular velocity. This optionally wakes up the body. The force
     * is ignored if the body is not awake.
     * @param bodyId The body id
     * @param force The world force vector, usually in newtons (N)
     * @param point The world position of the point of application
     * @param wake Option to wake up the body
     */
    public static void b2Body_ApplyForce(b2BodyId bodyId, b2Vec2 force, b2Vec2 point, boolean wake) {
        b2Body_ApplyForce_internal(bodyId.getPointer(), force.getPointer(), point.getPointer(), wake);
    }

    public static native void b2Body_ApplyForce_internal(long bodyId, long force, long point, boolean wake);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, wake, 3, return);
    	b2Body_ApplyForce(*(b2BodyId*)bodyId, *(b2Vec2*)force, *(b2Pos*)point, (bool)wake);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Apply a force to the center of mass. This optionally wakes up the body. The force is ignored if
     * the body is not awake.
     * @param bodyId The body id
     * @param force the world force vector, usually in newtons (N).
     * @param wake also wake up the body
     */
    public static void b2Body_ApplyForceToCenter(b2BodyId bodyId, b2Vec2 force, boolean wake) {
        b2Body_ApplyForceToCenter_internal(bodyId.getPointer(), force.getPointer(), wake);
    }

    public static native void b2Body_ApplyForceToCenter_internal(long bodyId, long force, boolean wake);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, wake, 2, return);
    	b2Body_ApplyForceToCenter(*(b2BodyId*)bodyId, *(b2Vec2*)force, (bool)wake);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Apply a torque. This affects the angular velocity without affecting the linear velocity. This
     * optionally wakes the body. The torque is ignored if the body is not awake.
     * @param bodyId The body id
     * @param torque about the z-axis (out of the screen), usually in N*m.
     * @param wake also wake up the body
     */
    public static void b2Body_ApplyTorque(b2BodyId bodyId, float torque, boolean wake) {
        b2Body_ApplyTorque_internal(bodyId.getPointer(), torque, wake);
    }

    public static native void b2Body_ApplyTorque_internal(long bodyId, float torque, boolean wake);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, wake, 2, return);
    	b2Body_ApplyTorque(*(b2BodyId*)bodyId, (float)torque, (bool)wake);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Clear the force and torque on this body. Forces and torques are automatically cleared after each
     * world step. So this only needs to be called if the application wants to remove the effect of
     * previous calls to apply forces and torques before the world step is called.
     * @param bodyId The body id
     */
    public static void b2Body_ClearForces(b2BodyId bodyId) {
        b2Body_ClearForces_internal(bodyId.getPointer());
    }

    public static native void b2Body_ClearForces_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Body_ClearForces(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Apply an impulse at a point. This immediately modifies the velocity. It also modifies the
     * angular velocity if the point of application is not at the center of mass. This optionally wakes
     * the body. The impulse is ignored if the body is not awake.
     * @param bodyId The body id
     * @param impulse the world impulse vector, usually in N*s or kg*m/s.
     * @param point the world position of the point of application.
     * @param wake also wake up the body
     * @warning This should be used for one-shot impulses. If you need a steady force, use a force
     * instead, which will work better with the sub-stepping solver.
     */
    public static void b2Body_ApplyLinearImpulse(b2BodyId bodyId, b2Vec2 impulse, b2Vec2 point, boolean wake) {
        b2Body_ApplyLinearImpulse_internal(bodyId.getPointer(), impulse.getPointer(), point.getPointer(), wake);
    }

    public static native void b2Body_ApplyLinearImpulse_internal(long bodyId, long impulse, long point, boolean wake);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, wake, 3, return);
    	b2Body_ApplyLinearImpulse(*(b2BodyId*)bodyId, *(b2Vec2*)impulse, *(b2Pos*)point, (bool)wake);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Apply an impulse to the center of mass. This immediately modifies the velocity. The impulse is
     * ignored if the body is not awake. This optionally wakes the body.
     * @param bodyId The body id
     * @param impulse the world impulse vector, usually in N*s or kg*m/s.
     * @param wake also wake up the body
     * @warning This should be used for one-shot impulses. If you need a steady force, use a force
     * instead, which will work better with the sub-stepping solver.
     */
    public static void b2Body_ApplyLinearImpulseToCenter(b2BodyId bodyId, b2Vec2 impulse, boolean wake) {
        b2Body_ApplyLinearImpulseToCenter_internal(bodyId.getPointer(), impulse.getPointer(), wake);
    }

    public static native void b2Body_ApplyLinearImpulseToCenter_internal(long bodyId, long impulse, boolean wake);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, wake, 2, return);
    	b2Body_ApplyLinearImpulseToCenter(*(b2BodyId*)bodyId, *(b2Vec2*)impulse, (bool)wake);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Apply an angular impulse. The impulse is ignored if the body is not awake. This optionally wakes
     * the body.
     * @param bodyId The body id
     * @param impulse the angular impulse, usually in units of kg*m*m/s
     * @param wake also wake up the body
     * @warning This should be used for one-shot impulses. If you need a steady torque, use a torque
     * instead, which will work better with the sub-stepping solver.
     */
    public static void b2Body_ApplyAngularImpulse(b2BodyId bodyId, float impulse, boolean wake) {
        b2Body_ApplyAngularImpulse_internal(bodyId.getPointer(), impulse, wake);
    }

    public static native void b2Body_ApplyAngularImpulse_internal(long bodyId, float impulse, boolean wake);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, wake, 2, return);
    	b2Body_ApplyAngularImpulse(*(b2BodyId*)bodyId, (float)impulse, (bool)wake);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the mass of the body, usually in kilograms
     */
    public static float b2Body_GetMass(b2BodyId bodyId) {
        return b2Body_GetMass_internal(bodyId.getPointer());
    }

    public static native float b2Body_GetMass_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Body_GetMass(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the rotational inertia of the body, usually in kg*m^2
     */
    public static float b2Body_GetRotationalInertia(b2BodyId bodyId) {
        return b2Body_GetRotationalInertia_internal(bodyId.getPointer());
    }

    public static native float b2Body_GetRotationalInertia_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Body_GetRotationalInertia(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the center of mass position of the body in local space.
     */
    public static b2Vec2 b2Body_GetLocalCenter(b2BodyId bodyId) {
        return new b2Vec2(b2Body_GetLocalCenter_internal(bodyId.getPointer(), 0), true);
    }

    /**
     * Get the center of mass position of the body in local space.
     */
    public static void b2Body_GetLocalCenter(b2BodyId bodyId, b2Vec2 _retPar) {
        b2Body_GetLocalCenter_internal(bodyId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Body_GetLocalCenter_internal(long bodyId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2Body_GetLocalCenter(*(b2BodyId*)bodyId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the center of mass position of the body in world space.
     */
    public static b2Vec2 b2Body_GetWorldCenter(b2BodyId bodyId) {
        return new b2Vec2(b2Body_GetWorldCenter_internal(bodyId.getPointer(), 0), true);
    }

    /**
     * Get the center of mass position of the body in world space.
     */
    public static void b2Body_GetWorldCenter(b2BodyId bodyId, b2Vec2 _retPar) {
        b2Body_GetWorldCenter_internal(bodyId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Body_GetWorldCenter_internal(long bodyId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Pos* _ret = (b2Pos*) (_retPar == 0 ? malloc(sizeof(b2Pos)) : (void*)_retPar);
    	*_ret = b2Body_GetWorldCenter(*(b2BodyId*)bodyId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Override the body's mass properties. Normally this is computed automatically using the shape
     * geometry and density. This information is lost if a shape is added or removed or if the body
     * type changes. If motion locks are used to fix rotation then the rotational inertia value is
     * ignored and rotational inertia remains fixed at zero.
     */
    public static void b2Body_SetMassData(b2BodyId bodyId, b2MassData massData) {
        b2Body_SetMassData_internal(bodyId.getPointer(), massData.getPointer());
    }

    public static native void b2Body_SetMassData_internal(long bodyId, long massData);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Body_SetMassData(*(b2BodyId*)bodyId, *(b2MassData*)massData);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the mass data for a body
     */
    public static b2MassData b2Body_GetMassData(b2BodyId bodyId) {
        return new b2MassData(b2Body_GetMassData_internal(bodyId.getPointer(), 0), true);
    }

    /**
     * Get the mass data for a body
     */
    public static void b2Body_GetMassData(b2BodyId bodyId, b2MassData _retPar) {
        b2Body_GetMassData_internal(bodyId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Body_GetMassData_internal(long bodyId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2MassData* _ret = (b2MassData*) (_retPar == 0 ? malloc(sizeof(b2MassData)) : (void*)_retPar);
    	*_ret = b2Body_GetMassData(*(b2BodyId*)bodyId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * This updates the mass properties to the sum of the mass properties of the shapes. This normally
     * does not need to be called unless you called b2Body_SetMassData to override the mass and you
     * later want to reset the mass. You may also use this when automatic mass computation has been
     * disabled. You should call this regardless of body type. Note that sensor shapes may have mass.
     */
    public static void b2Body_UpdateMassFromShapes(b2BodyId bodyId) {
        b2Body_UpdateMassFromShapes_internal(bodyId.getPointer());
    }

    public static native void b2Body_UpdateMassFromShapes_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Body_UpdateMassFromShapes(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Adjust the linear damping. Normally this is set in b2BodyDef before creation.
     */
    public static void b2Body_SetLinearDamping(b2BodyId bodyId, float linearDamping) {
        b2Body_SetLinearDamping_internal(bodyId.getPointer(), linearDamping);
    }

    public static native void b2Body_SetLinearDamping_internal(long bodyId, float linearDamping);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Body_SetLinearDamping(*(b2BodyId*)bodyId, (float)linearDamping);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the current linear damping.
     */
    public static float b2Body_GetLinearDamping(b2BodyId bodyId) {
        return b2Body_GetLinearDamping_internal(bodyId.getPointer());
    }

    public static native float b2Body_GetLinearDamping_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Body_GetLinearDamping(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Adjust the angular damping. Normally this is set in b2BodyDef before creation.
     */
    public static void b2Body_SetAngularDamping(b2BodyId bodyId, float angularDamping) {
        b2Body_SetAngularDamping_internal(bodyId.getPointer(), angularDamping);
    }

    public static native void b2Body_SetAngularDamping_internal(long bodyId, float angularDamping);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Body_SetAngularDamping(*(b2BodyId*)bodyId, (float)angularDamping);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the current angular damping.
     */
    public static float b2Body_GetAngularDamping(b2BodyId bodyId) {
        return b2Body_GetAngularDamping_internal(bodyId.getPointer());
    }

    public static native float b2Body_GetAngularDamping_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Body_GetAngularDamping(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Adjust the gravity scale. Normally this is set in b2BodyDef before creation.
     * @see b2BodyDef::gravityScale
     */
    public static void b2Body_SetGravityScale(b2BodyId bodyId, float gravityScale) {
        b2Body_SetGravityScale_internal(bodyId.getPointer(), gravityScale);
    }

    public static native void b2Body_SetGravityScale_internal(long bodyId, float gravityScale);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Body_SetGravityScale(*(b2BodyId*)bodyId, (float)gravityScale);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the current gravity scale
     */
    public static float b2Body_GetGravityScale(b2BodyId bodyId) {
        return b2Body_GetGravityScale_internal(bodyId.getPointer());
    }

    public static native float b2Body_GetGravityScale_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Body_GetGravityScale(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * @return true if this body is awake
     */
    public static boolean b2Body_IsAwake(b2BodyId bodyId) {
        return b2Body_IsAwake_internal(bodyId.getPointer());
    }

    public static native boolean b2Body_IsAwake_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2Body_IsAwake(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Wake a body from sleep. This wakes the entire island the body is touching.
     * @warning Putting a body to sleep will put the entire island of bodies touching this body to
     * sleep, which can be expensive and possibly unintuitive.
     */
    public static void b2Body_SetAwake(b2BodyId bodyId, boolean awake) {
        b2Body_SetAwake_internal(bodyId.getPointer(), awake);
    }

    public static native void b2Body_SetAwake_internal(long bodyId, boolean awake);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, awake, 1, return);
    	b2Body_SetAwake(*(b2BodyId*)bodyId, (bool)awake);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Wake bodies touching this body. Works for static bodies.
     */
    public static void b2Body_WakeTouching(b2BodyId bodyId) {
        b2Body_WakeTouching_internal(bodyId.getPointer());
    }

    public static native void b2Body_WakeTouching_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Body_WakeTouching(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Enable or disable sleeping for this body. If sleeping is disabled the body will wake (and the
     * entire island).
     */
    public static void b2Body_EnableSleeping(b2BodyId bodyId, boolean enableSleep) {
        b2Body_EnableSleeping_internal(bodyId.getPointer(), enableSleep);
    }

    public static native void b2Body_EnableSleeping_internal(long bodyId, boolean enableSleep);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, enableSleep, 1, return);
    	b2Body_EnableSleeping(*(b2BodyId*)bodyId, (bool)enableSleep);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Returns true if sleeping is enabled for this body
     */
    public static boolean b2Body_IsSleepingEnabled(b2BodyId bodyId) {
        return b2Body_IsSleepingEnabled_internal(bodyId.getPointer());
    }

    public static native boolean b2Body_IsSleepingEnabled_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2Body_IsSleepingEnabled(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the sleep threshold, usually in meters per second
     */
    public static void b2Body_SetSleepThreshold(b2BodyId bodyId, float sleepThreshold) {
        b2Body_SetSleepThreshold_internal(bodyId.getPointer(), sleepThreshold);
    }

    public static native void b2Body_SetSleepThreshold_internal(long bodyId, float sleepThreshold);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Body_SetSleepThreshold(*(b2BodyId*)bodyId, (float)sleepThreshold);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the sleep threshold, usually in meters per second.
     */
    public static float b2Body_GetSleepThreshold(b2BodyId bodyId) {
        return b2Body_GetSleepThreshold_internal(bodyId.getPointer());
    }

    public static native float b2Body_GetSleepThreshold_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Body_GetSleepThreshold(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the continuous collision safety factor. Smaller is safer but can lead to hitching.
     * Recommended range [0.01, 0.5]. Non-dimensional.
     */
    public static void b2Body_SetSafetyFactor(b2BodyId bodyId, float safetyFactor) {
        b2Body_SetSafetyFactor_internal(bodyId.getPointer(), safetyFactor);
    }

    public static native void b2Body_SetSafetyFactor_internal(long bodyId, float safetyFactor);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Body_SetSafetyFactor(*(b2BodyId*)bodyId, (float)safetyFactor);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the continuous collision safety factor. Non-dimensional.
     */
    public static float b2Body_GetSafetyFactor(b2BodyId bodyId) {
        return b2Body_GetSafetyFactor_internal(bodyId.getPointer());
    }

    public static native float b2Body_GetSafetyFactor_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Body_GetSafetyFactor(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Returns true if this body is enabled
     */
    public static boolean b2Body_IsEnabled(b2BodyId bodyId) {
        return b2Body_IsEnabled_internal(bodyId.getPointer());
    }

    public static native boolean b2Body_IsEnabled_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2Body_IsEnabled(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Disable a body by removing it completely from the simulation. This is expensive.
     */
    public static void b2Body_Disable(b2BodyId bodyId) {
        b2Body_Disable_internal(bodyId.getPointer());
    }

    public static native void b2Body_Disable_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Body_Disable(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Enable a body by adding it to the simulation. This is expensive.
     */
    public static void b2Body_Enable(b2BodyId bodyId) {
        b2Body_Enable_internal(bodyId.getPointer());
    }

    public static native void b2Body_Enable_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Body_Enable(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Set the motion locks on this body. This causes mass properties to be recomputed because fixed
     * rotation sets the rotational inertia to zero.
     */
    public static void b2Body_SetMotionLocks(b2BodyId bodyId, b2MotionLocks locks) {
        b2Body_SetMotionLocks_internal(bodyId.getPointer(), locks.getPointer());
    }

    public static native void b2Body_SetMotionLocks_internal(long bodyId, long locks);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Body_SetMotionLocks(*(b2BodyId*)bodyId, *(b2MotionLocks*)locks);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the motion locks for this body.
     */
    public static b2MotionLocks b2Body_GetMotionLocks(b2BodyId bodyId) {
        return new b2MotionLocks(b2Body_GetMotionLocks_internal(bodyId.getPointer(), 0), true);
    }

    /**
     * Get the motion locks for this body.
     */
    public static void b2Body_GetMotionLocks(b2BodyId bodyId, b2MotionLocks _retPar) {
        b2Body_GetMotionLocks_internal(bodyId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Body_GetMotionLocks_internal(long bodyId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2MotionLocks* _ret = (b2MotionLocks*) (_retPar == 0 ? malloc(sizeof(b2MotionLocks)) : (void*)_retPar);
    	*_ret = b2Body_GetMotionLocks(*(b2BodyId*)bodyId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set this body to be a bullet. A bullet does continuous collision detection against dynamic
     * and kinematic bodies (but not other bullets). This only works on dynamic bodies.
     */
    public static void b2Body_SetBullet(b2BodyId bodyId, boolean flag) {
        b2Body_SetBullet_internal(bodyId.getPointer(), flag);
    }

    public static native void b2Body_SetBullet_internal(long bodyId, boolean flag);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, flag, 1, return);
    	b2Body_SetBullet(*(b2BodyId*)bodyId, (bool)flag);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Is this body a bullet?
     */
    public static boolean b2Body_IsBullet(b2BodyId bodyId) {
        return b2Body_IsBullet_internal(bodyId.getPointer());
    }

    public static native boolean b2Body_IsBullet_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2Body_IsBullet(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Enable or disable contact recycling for this body. Contact recycling is a performance
     * optimization that reuses contact manifolds when bodies move slightly. Disabling it can avoid
     * ghost collisions
     * on characters at the cost of higher per-step work. Existing contacts retain their prior setting;
     * only contacts created after this call see the new value.
     * @see b2BodyDef::enableContactRecycling
     */
    public static void b2Body_EnableContactRecycling(b2BodyId bodyId, boolean flag) {
        b2Body_EnableContactRecycling_internal(bodyId.getPointer(), flag);
    }

    public static native void b2Body_EnableContactRecycling_internal(long bodyId, boolean flag);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, flag, 1, return);
    	b2Body_EnableContactRecycling(*(b2BodyId*)bodyId, (bool)flag);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Is contact recycling enabled on this body?
     */
    public static boolean b2Body_IsContactRecyclingEnabled(b2BodyId bodyId) {
        return b2Body_IsContactRecyclingEnabled_internal(bodyId.getPointer());
    }

    public static native boolean b2Body_IsContactRecyclingEnabled_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2Body_IsContactRecyclingEnabled(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Enable/disable contact events on all shapes.
     * @see b2ShapeDef::enableContactEvents
     * @warning changing this at runtime may cause mismatched begin/end touch events
     */
    public static void b2Body_EnableContactEvents(b2BodyId bodyId, boolean flag) {
        b2Body_EnableContactEvents_internal(bodyId.getPointer(), flag);
    }

    public static native void b2Body_EnableContactEvents_internal(long bodyId, boolean flag);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, flag, 1, return);
    	b2Body_EnableContactEvents(*(b2BodyId*)bodyId, (bool)flag);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Enable/disable hit events on all shapes
     * @see b2ShapeDef::enableHitEvents
     */
    public static void b2Body_EnableHitEvents(b2BodyId bodyId, boolean flag) {
        b2Body_EnableHitEvents_internal(bodyId.getPointer(), flag);
    }

    public static native void b2Body_EnableHitEvents_internal(long bodyId, boolean flag);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, flag, 1, return);
    	b2Body_EnableHitEvents(*(b2BodyId*)bodyId, (bool)flag);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the world that owns this body
     */
    public static b2WorldId b2Body_GetWorld(b2BodyId bodyId) {
        return new b2WorldId(b2Body_GetWorld_internal(bodyId.getPointer(), 0), true);
    }

    /**
     * Get the world that owns this body
     */
    public static void b2Body_GetWorld(b2BodyId bodyId, b2WorldId _retPar) {
        b2Body_GetWorld_internal(bodyId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Body_GetWorld_internal(long bodyId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2WorldId* _ret = (b2WorldId*) (_retPar == 0 ? malloc(sizeof(b2WorldId)) : (void*)_retPar);
    	*_ret = b2Body_GetWorld(*(b2BodyId*)bodyId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the number of shapes on this body
     */
    public static int b2Body_GetShapeCount(b2BodyId bodyId) {
        return b2Body_GetShapeCount_internal(bodyId.getPointer());
    }

    public static native int b2Body_GetShapeCount_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jint)b2Body_GetShapeCount(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the shape ids for all shapes on this body, up to the provided capacity.
     * @returns the number of shape ids stored in the user array
     */
    public static int b2Body_GetShapes(b2BodyId bodyId, b2ShapeId.b2ShapeIdPointer shapeArray, int capacity) {
        return b2Body_GetShapes_internal(bodyId.getPointer(), shapeArray.getPointer(), capacity);
    }

    public static native int b2Body_GetShapes_internal(long bodyId, long shapeArray, int capacity);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, capacity, 2, return 0);
    	return (jint)b2Body_GetShapes(*(b2BodyId*)bodyId, (b2ShapeId *)shapeArray, (int)capacity);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the number of joints on this body
     */
    public static int b2Body_GetJointCount(b2BodyId bodyId) {
        return b2Body_GetJointCount_internal(bodyId.getPointer());
    }

    public static native int b2Body_GetJointCount_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jint)b2Body_GetJointCount(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the joint ids for all joints on this body, up to the provided capacity
     * @returns the number of joint ids stored in the user array
     */
    public static int b2Body_GetJoints(b2BodyId bodyId, b2JointId.b2JointIdPointer jointArray, int capacity) {
        return b2Body_GetJoints_internal(bodyId.getPointer(), jointArray.getPointer(), capacity);
    }

    public static native int b2Body_GetJoints_internal(long bodyId, long jointArray, int capacity);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, capacity, 2, return 0);
    	return (jint)b2Body_GetJoints(*(b2BodyId*)bodyId, (b2JointId *)jointArray, (int)capacity);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the maximum capacity required for retrieving all the touching contacts on a body
     */
    public static int b2Body_GetContactCapacity(b2BodyId bodyId) {
        return b2Body_GetContactCapacity_internal(bodyId.getPointer());
    }

    public static native int b2Body_GetContactCapacity_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jint)b2Body_GetContactCapacity(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the touching contact data for a body.
     * @note Box2D uses speculative collision so some contact points may be separated.
     * @returns the number of elements filled in the provided array
     * @warning do not ignore the return value, it specifies the valid number of elements
     */
    public static int b2Body_GetContactData(b2BodyId bodyId, b2ContactData.b2ContactDataPointer contactData, int capacity) {
        return b2Body_GetContactData_internal(bodyId.getPointer(), contactData.getPointer(), capacity);
    }

    public static native int b2Body_GetContactData_internal(long bodyId, long contactData, int capacity);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, capacity, 2, return 0);
    	return (jint)b2Body_GetContactData(*(b2BodyId*)bodyId, (b2ContactData *)contactData, (int)capacity);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the current world AABB that contains all the attached shapes. Note that this may not
     * encompass the body origin. If there are no shapes attached then the returned AABB is empty and
     * centered on the body origin.
     */
    public static b2AABB b2Body_ComputeBounds(b2BodyId bodyId) {
        return new b2AABB(b2Body_ComputeBounds_internal(bodyId.getPointer(), 0), true);
    }

    /**
     * Get the current world AABB that contains all the attached shapes. Note that this may not
     * encompass the body origin. If there are no shapes attached then the returned AABB is empty and
     * centered on the body origin.
     */
    public static void b2Body_ComputeBounds(b2BodyId bodyId, b2AABB _retPar) {
        b2Body_ComputeBounds_internal(bodyId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Body_ComputeBounds_internal(long bodyId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2AABB* _ret = (b2AABB*) (_retPar == 0 ? malloc(sizeof(b2AABB)) : (void*)_retPar);
    	*_ret = b2Body_ComputeBounds(*(b2BodyId*)bodyId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * The minimum distance from any point on the body shapes to the center of mass.
     */
    public static float b2Body_GetMinExtent(b2BodyId bodyId) {
        return b2Body_GetMinExtent_internal(bodyId.getPointer());
    }

    public static native float b2Body_GetMinExtent_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Body_GetMinExtent(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * The maximum distance from any point on the body shapes to the center of mass.
     */
    public static float b2Body_GetMaxExtent(b2BodyId bodyId) {
        return b2Body_GetMaxExtent_internal(bodyId.getPointer());
    }

    public static native float b2Body_GetMaxExtent_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Body_GetMaxExtent(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * The maximum distance from any point on the body shapes to the body origin. Conservative.
     */
    public static float b2Body_GetMaxExtentFromOrigin(b2BodyId bodyId) {
        return b2Body_GetMaxExtentFromOrigin_internal(bodyId.getPointer());
    }

    public static native float b2Body_GetMaxExtentFromOrigin_internal(long bodyId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Body_GetMaxExtentFromOrigin(*(b2BodyId*)bodyId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Create a circle shape and attach it to a body. The shape definition and geometry are fully
     * cloned. Contacts are not created until the next time step.
     * @return the shape id for accessing the shape
     */
    public static b2ShapeId b2CreateCircleShape(b2BodyId bodyId, b2ShapeDef.b2ShapeDefPointer def, b2Circle.b2CirclePointer circle) {
        return new b2ShapeId(b2CreateCircleShape_internal(bodyId.getPointer(), def.getPointer(), circle.getPointer(), 0), true);
    }

    /**
     * Create a circle shape and attach it to a body. The shape definition and geometry are fully
     * cloned. Contacts are not created until the next time step.
     * @return the shape id for accessing the shape
     */
    public static void b2CreateCircleShape(b2BodyId bodyId, b2ShapeDef.b2ShapeDefPointer def, b2Circle.b2CirclePointer circle, b2ShapeId _retPar) {
        b2CreateCircleShape_internal(bodyId.getPointer(), def.getPointer(), circle.getPointer(), _retPar.getPointer());
    }

    public static native long b2CreateCircleShape_internal(long bodyId, long def, long circle, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2ShapeId* _ret = (b2ShapeId*) (_retPar == 0 ? malloc(sizeof(b2ShapeId)) : (void*)_retPar);
    	*_ret = b2CreateCircleShape(*(b2BodyId*)bodyId, (const b2ShapeDef *)def, (const b2Circle *)circle);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Create a line segment shape and attach it to a body. The shape definition and geometry are fully
     * cloned. Contacts are not created until the next time step.
     * @return the shape id or b2_nullShapeId if the segment is too short.
     */
    public static b2ShapeId b2CreateSegmentShape(b2BodyId bodyId, b2ShapeDef.b2ShapeDefPointer def, b2Segment.b2SegmentPointer segment) {
        return new b2ShapeId(b2CreateSegmentShape_internal(bodyId.getPointer(), def.getPointer(), segment.getPointer(), 0), true);
    }

    /**
     * Create a line segment shape and attach it to a body. The shape definition and geometry are fully
     * cloned. Contacts are not created until the next time step.
     * @return the shape id or b2_nullShapeId if the segment is too short.
     */
    public static void b2CreateSegmentShape(b2BodyId bodyId, b2ShapeDef.b2ShapeDefPointer def, b2Segment.b2SegmentPointer segment, b2ShapeId _retPar) {
        b2CreateSegmentShape_internal(bodyId.getPointer(), def.getPointer(), segment.getPointer(), _retPar.getPointer());
    }

    public static native long b2CreateSegmentShape_internal(long bodyId, long def, long segment, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2ShapeId* _ret = (b2ShapeId*) (_retPar == 0 ? malloc(sizeof(b2ShapeId)) : (void*)_retPar);
    	*_ret = b2CreateSegmentShape(*(b2BodyId*)bodyId, (const b2ShapeDef *)def, (const b2Segment *)segment);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Create a chain segment shape and attach it to a body. The shape definition and geometry are
     * fully cloned. The segment is not owned by any chain shape (b2Shape_GetParentChain returns
     * b2_nullChainId). Contacts are not created until the next time step. The chainId on the segment
     * is ignored. This uses more memory than using a chain shape, so I don't recommend using this.
     * @return the shape id, or b2_nullShapeId if the segment is too short.
     */
    public static b2ShapeId b2CreateChainSegmentShape(b2BodyId bodyId, b2ShapeDef.b2ShapeDefPointer def, b2ChainSegment.b2ChainSegmentPointer chainSegment) {
        return new b2ShapeId(b2CreateChainSegmentShape_internal(bodyId.getPointer(), def.getPointer(), chainSegment.getPointer(), 0), true);
    }

    /**
     * Create a chain segment shape and attach it to a body. The shape definition and geometry are
     * fully cloned. The segment is not owned by any chain shape (b2Shape_GetParentChain returns
     * b2_nullChainId). Contacts are not created until the next time step. The chainId on the segment
     * is ignored. This uses more memory than using a chain shape, so I don't recommend using this.
     * @return the shape id, or b2_nullShapeId if the segment is too short.
     */
    public static void b2CreateChainSegmentShape(b2BodyId bodyId, b2ShapeDef.b2ShapeDefPointer def, b2ChainSegment.b2ChainSegmentPointer chainSegment, b2ShapeId _retPar) {
        b2CreateChainSegmentShape_internal(bodyId.getPointer(), def.getPointer(), chainSegment.getPointer(), _retPar.getPointer());
    }

    public static native long b2CreateChainSegmentShape_internal(long bodyId, long def, long chainSegment, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2ShapeId* _ret = (b2ShapeId*) (_retPar == 0 ? malloc(sizeof(b2ShapeId)) : (void*)_retPar);
    	*_ret = b2CreateChainSegmentShape(*(b2BodyId*)bodyId, (const b2ShapeDef *)def, (const b2ChainSegment *)chainSegment);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Create a capsule shape and attach it to a body. The shape definition and geometry are fully
     * cloned. Contacts are not created until the next time step.
     * @return the shape id for accessing the shape, this will be b2_nullShapeId if the length is too
     * small.
     */
    public static b2ShapeId b2CreateCapsuleShape(b2BodyId bodyId, b2ShapeDef.b2ShapeDefPointer def, b2Capsule.b2CapsulePointer capsule) {
        return new b2ShapeId(b2CreateCapsuleShape_internal(bodyId.getPointer(), def.getPointer(), capsule.getPointer(), 0), true);
    }

    /**
     * Create a capsule shape and attach it to a body. The shape definition and geometry are fully
     * cloned. Contacts are not created until the next time step.
     * @return the shape id for accessing the shape, this will be b2_nullShapeId if the length is too
     * small.
     */
    public static void b2CreateCapsuleShape(b2BodyId bodyId, b2ShapeDef.b2ShapeDefPointer def, b2Capsule.b2CapsulePointer capsule, b2ShapeId _retPar) {
        b2CreateCapsuleShape_internal(bodyId.getPointer(), def.getPointer(), capsule.getPointer(), _retPar.getPointer());
    }

    public static native long b2CreateCapsuleShape_internal(long bodyId, long def, long capsule, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2ShapeId* _ret = (b2ShapeId*) (_retPar == 0 ? malloc(sizeof(b2ShapeId)) : (void*)_retPar);
    	*_ret = b2CreateCapsuleShape(*(b2BodyId*)bodyId, (const b2ShapeDef *)def, (const b2Capsule *)capsule);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Create a polygon shape and attach it to a body. The shape definition and geometry are fully
     * cloned. Contacts are not created until the next time step.
     * @return the shape id for accessing the shape
     */
    public static b2ShapeId b2CreatePolygonShape(b2BodyId bodyId, b2ShapeDef.b2ShapeDefPointer def, b2Polygon.b2PolygonPointer polygon) {
        return new b2ShapeId(b2CreatePolygonShape_internal(bodyId.getPointer(), def.getPointer(), polygon.getPointer(), 0), true);
    }

    /**
     * Create a polygon shape and attach it to a body. The shape definition and geometry are fully
     * cloned. Contacts are not created until the next time step.
     * @return the shape id for accessing the shape
     */
    public static void b2CreatePolygonShape(b2BodyId bodyId, b2ShapeDef.b2ShapeDefPointer def, b2Polygon.b2PolygonPointer polygon, b2ShapeId _retPar) {
        b2CreatePolygonShape_internal(bodyId.getPointer(), def.getPointer(), polygon.getPointer(), _retPar.getPointer());
    }

    public static native long b2CreatePolygonShape_internal(long bodyId, long def, long polygon, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2ShapeId* _ret = (b2ShapeId*) (_retPar == 0 ? malloc(sizeof(b2ShapeId)) : (void*)_retPar);
    	*_ret = b2CreatePolygonShape(*(b2BodyId*)bodyId, (const b2ShapeDef *)def, (const b2Polygon *)polygon);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Destroy a shape. You may defer the body mass update which can improve performance if several
     * shapes on a body are destroyed at once.
     * @see Box2d#b2Body_UpdateMassFromShapes
     */
    public static void b2DestroyShape(b2ShapeId shapeId, boolean updateBodyMass) {
        b2DestroyShape_internal(shapeId.getPointer(), updateBodyMass);
    }

    public static native void b2DestroyShape_internal(long shapeId, boolean updateBodyMass);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, updateBodyMass, 1, return);
    	b2DestroyShape(*(b2ShapeId*)shapeId, (bool)updateBodyMass);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Shape identifier validation. Provides validation for up to 64K allocations.
     */
    public static boolean b2Shape_IsValid(b2ShapeId id) {
        return b2Shape_IsValid_internal(id.getPointer());
    }

    public static native boolean b2Shape_IsValid_internal(long id);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2Shape_IsValid(*(b2ShapeId*)id);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the type of a shape
     */
    public static b2ShapeType b2Shape_GetType(b2ShapeId shapeId) {
        return b2ShapeType.getByIndex((int) b2Shape_GetType_internal(shapeId.getPointer()));
    }

    public static native int b2Shape_GetType_internal(long shapeId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jint)b2Shape_GetType(*(b2ShapeId*)shapeId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the id of the body that a shape is attached to
     */
    public static b2BodyId b2Shape_GetBody(b2ShapeId shapeId) {
        return new b2BodyId(b2Shape_GetBody_internal(shapeId.getPointer(), 0), true);
    }

    /**
     * Get the id of the body that a shape is attached to
     */
    public static void b2Shape_GetBody(b2ShapeId shapeId, b2BodyId _retPar) {
        b2Shape_GetBody_internal(shapeId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Shape_GetBody_internal(long shapeId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2BodyId* _ret = (b2BodyId*) (_retPar == 0 ? malloc(sizeof(b2BodyId)) : (void*)_retPar);
    	*_ret = b2Shape_GetBody(*(b2ShapeId*)shapeId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the world that owns this shape
     */
    public static b2WorldId b2Shape_GetWorld(b2ShapeId shapeId) {
        return new b2WorldId(b2Shape_GetWorld_internal(shapeId.getPointer(), 0), true);
    }

    /**
     * Get the world that owns this shape
     */
    public static void b2Shape_GetWorld(b2ShapeId shapeId, b2WorldId _retPar) {
        b2Shape_GetWorld_internal(shapeId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Shape_GetWorld_internal(long shapeId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2WorldId* _ret = (b2WorldId*) (_retPar == 0 ? malloc(sizeof(b2WorldId)) : (void*)_retPar);
    	*_ret = b2Shape_GetWorld(*(b2ShapeId*)shapeId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Returns true if the shape is a sensor. It is not possible to change a shape from sensor to solid
     * dynamically because this breaks the contract for sensor events.
     */
    public static boolean b2Shape_IsSensor(b2ShapeId shapeId) {
        return b2Shape_IsSensor_internal(shapeId.getPointer());
    }

    public static native boolean b2Shape_IsSensor_internal(long shapeId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2Shape_IsSensor(*(b2ShapeId*)shapeId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the user data for a shape
     */
    public static void b2Shape_SetUserData(b2ShapeId shapeId, VoidPointer userData) {
        b2Shape_SetUserData_internal(shapeId.getPointer(), userData.getPointer());
    }

    public static native void b2Shape_SetUserData_internal(long shapeId, long userData);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Shape_SetUserData(*(b2ShapeId*)shapeId, (void *)userData);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the user data for a shape. This is useful when you get a shape id from an event or query.
     */
    public static VoidPointer b2Shape_GetUserData(b2ShapeId shapeId) {
        return new VoidPointer(b2Shape_GetUserData_internal(shapeId.getPointer()), false);
    }

    /**
     * Get the user data for a shape. This is useful when you get a shape id from an event or query.
     */
    public static void b2Shape_GetUserData(b2ShapeId shapeId, VoidPointer _retPar) {
        _retPar.setPointer(b2Shape_GetUserData_internal(shapeId.getPointer()));
    }

    public static native long b2Shape_GetUserData_internal(long shapeId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jlong)b2Shape_GetUserData(*(b2ShapeId*)shapeId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the mass density of a shape, usually in kg/m^2. This will optionally update the mass
     * properties on the parent body.
     * @see b2ShapeDef::density, b2Body_UpdateMassFromShapes
     */
    public static void b2Shape_SetDensity(b2ShapeId shapeId, float density, boolean updateBodyMass) {
        b2Shape_SetDensity_internal(shapeId.getPointer(), density, updateBodyMass);
    }

    public static native void b2Shape_SetDensity_internal(long shapeId, float density, boolean updateBodyMass);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, updateBodyMass, 2, return);
    	b2Shape_SetDensity(*(b2ShapeId*)shapeId, (float)density, (bool)updateBodyMass);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the density of a shape, usually in kg/m^2
     */
    public static float b2Shape_GetDensity(b2ShapeId shapeId) {
        return b2Shape_GetDensity_internal(shapeId.getPointer());
    }

    public static native float b2Shape_GetDensity_internal(long shapeId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Shape_GetDensity(*(b2ShapeId*)shapeId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the friction on a shape
     */
    public static void b2Shape_SetFriction(b2ShapeId shapeId, float friction) {
        b2Shape_SetFriction_internal(shapeId.getPointer(), friction);
    }

    public static native void b2Shape_SetFriction_internal(long shapeId, float friction);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Shape_SetFriction(*(b2ShapeId*)shapeId, (float)friction);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the friction of a shape
     */
    public static float b2Shape_GetFriction(b2ShapeId shapeId) {
        return b2Shape_GetFriction_internal(shapeId.getPointer());
    }

    public static native float b2Shape_GetFriction_internal(long shapeId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Shape_GetFriction(*(b2ShapeId*)shapeId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the shape restitution (bounciness)
     */
    public static void b2Shape_SetRestitution(b2ShapeId shapeId, float restitution) {
        b2Shape_SetRestitution_internal(shapeId.getPointer(), restitution);
    }

    public static native void b2Shape_SetRestitution_internal(long shapeId, float restitution);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Shape_SetRestitution(*(b2ShapeId*)shapeId, (float)restitution);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the shape restitution
     */
    public static float b2Shape_GetRestitution(b2ShapeId shapeId) {
        return b2Shape_GetRestitution_internal(shapeId.getPointer());
    }

    public static native float b2Shape_GetRestitution_internal(long shapeId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Shape_GetRestitution(*(b2ShapeId*)shapeId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the user material identifier
     */
    public static void b2Shape_SetUserMaterial(b2ShapeId shapeId, long material) {
        b2Shape_SetUserMaterial_internal(shapeId.getPointer(), material);
    }

    public static native void b2Shape_SetUserMaterial_internal(long shapeId, long material);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, uint64_t, material, 1, return);
    	b2Shape_SetUserMaterial(*(b2ShapeId*)shapeId, (uint64_t)material);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the user material identifier
     */
    public static long b2Shape_GetUserMaterial(b2ShapeId shapeId) {
        return b2Shape_GetUserMaterial_internal(shapeId.getPointer());
    }

    public static native long b2Shape_GetUserMaterial_internal(long shapeId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jlong)b2Shape_GetUserMaterial(*(b2ShapeId*)shapeId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the shape surface material
     */
    public static void b2Shape_SetSurfaceMaterial(b2ShapeId shapeId, b2SurfaceMaterial.b2SurfaceMaterialPointer surfaceMaterial) {
        b2Shape_SetSurfaceMaterial_internal(shapeId.getPointer(), surfaceMaterial.getPointer());
    }

    public static native void b2Shape_SetSurfaceMaterial_internal(long shapeId, long surfaceMaterial);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Shape_SetSurfaceMaterial(*(b2ShapeId*)shapeId, (const b2SurfaceMaterial *)surfaceMaterial);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the shape surface material
     */
    public static b2SurfaceMaterial b2Shape_GetSurfaceMaterial(b2ShapeId shapeId) {
        return new b2SurfaceMaterial(b2Shape_GetSurfaceMaterial_internal(shapeId.getPointer(), 0), true);
    }

    /**
     * Get the shape surface material
     */
    public static void b2Shape_GetSurfaceMaterial(b2ShapeId shapeId, b2SurfaceMaterial _retPar) {
        b2Shape_GetSurfaceMaterial_internal(shapeId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Shape_GetSurfaceMaterial_internal(long shapeId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2SurfaceMaterial* _ret = (b2SurfaceMaterial*) (_retPar == 0 ? malloc(sizeof(b2SurfaceMaterial)) : (void*)_retPar);
    	*_ret = b2Shape_GetSurfaceMaterial(*(b2ShapeId*)shapeId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the shape filter
     */
    public static b2Filter b2Shape_GetFilter(b2ShapeId shapeId) {
        return new b2Filter(b2Shape_GetFilter_internal(shapeId.getPointer(), 0), true);
    }

    /**
     * Get the shape filter
     */
    public static void b2Shape_GetFilter(b2ShapeId shapeId, b2Filter _retPar) {
        b2Shape_GetFilter_internal(shapeId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Shape_GetFilter_internal(long shapeId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Filter* _ret = (b2Filter*) (_retPar == 0 ? malloc(sizeof(b2Filter)) : (void*)_retPar);
    	*_ret = b2Shape_GetFilter(*(b2ShapeId*)shapeId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the current filter. This is almost as expensive as recreating the shape. This may cause
     * contacts to be immediately destroyed. However contacts are not created until the next world
     * step. Sensor overlap state is also not updated until the next world step.
     * @see b2ShapeDef::filter
     */
    public static void b2Shape_SetFilter(b2ShapeId shapeId, b2Filter filter) {
        b2Shape_SetFilter_internal(shapeId.getPointer(), filter.getPointer());
    }

    public static native void b2Shape_SetFilter_internal(long shapeId, long filter);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Shape_SetFilter(*(b2ShapeId*)shapeId, *(b2Filter*)filter);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Enable sensor events for this shape.
     * @see b2ShapeDef::enableSensorEvents
     */
    public static void b2Shape_EnableSensorEvents(b2ShapeId shapeId, boolean flag) {
        b2Shape_EnableSensorEvents_internal(shapeId.getPointer(), flag);
    }

    public static native void b2Shape_EnableSensorEvents_internal(long shapeId, boolean flag);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, flag, 1, return);
    	b2Shape_EnableSensorEvents(*(b2ShapeId*)shapeId, (bool)flag);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Returns true if sensor events are enabled.
     */
    public static boolean b2Shape_AreSensorEventsEnabled(b2ShapeId shapeId) {
        return b2Shape_AreSensorEventsEnabled_internal(shapeId.getPointer());
    }

    public static native boolean b2Shape_AreSensorEventsEnabled_internal(long shapeId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2Shape_AreSensorEventsEnabled(*(b2ShapeId*)shapeId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Enable contact events for this shape. Only applies to kinematic and dynamic bodies. Ignored for
     * sensors.
     * @see b2ShapeDef::enableContactEvents
     * @warning changing this at run-time may lead to lost begin/end events
     */
    public static void b2Shape_EnableContactEvents(b2ShapeId shapeId, boolean flag) {
        b2Shape_EnableContactEvents_internal(shapeId.getPointer(), flag);
    }

    public static native void b2Shape_EnableContactEvents_internal(long shapeId, boolean flag);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, flag, 1, return);
    	b2Shape_EnableContactEvents(*(b2ShapeId*)shapeId, (bool)flag);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Returns true if contact events are enabled
     */
    public static boolean b2Shape_AreContactEventsEnabled(b2ShapeId shapeId) {
        return b2Shape_AreContactEventsEnabled_internal(shapeId.getPointer());
    }

    public static native boolean b2Shape_AreContactEventsEnabled_internal(long shapeId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2Shape_AreContactEventsEnabled(*(b2ShapeId*)shapeId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Enable pre-solve contact events for this shape. Only applies to dynamic bodies. These are
     * expensive and must be carefully handled due to multithreading. Ignored for sensors.
     * @see b2PreSolveCallbackFcn
     */
    public static void b2Shape_EnablePreSolveEvents(b2ShapeId shapeId, boolean flag) {
        b2Shape_EnablePreSolveEvents_internal(shapeId.getPointer(), flag);
    }

    public static native void b2Shape_EnablePreSolveEvents_internal(long shapeId, boolean flag);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, flag, 1, return);
    	b2Shape_EnablePreSolveEvents(*(b2ShapeId*)shapeId, (bool)flag);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Returns true if pre-solve events are enabled
     */
    public static boolean b2Shape_ArePreSolveEventsEnabled(b2ShapeId shapeId) {
        return b2Shape_ArePreSolveEventsEnabled_internal(shapeId.getPointer());
    }

    public static native boolean b2Shape_ArePreSolveEventsEnabled_internal(long shapeId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2Shape_ArePreSolveEventsEnabled(*(b2ShapeId*)shapeId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Enable contact hit events for this shape. Ignored for sensors.
     * @see b2WorldDef::hitEventThreshold
     */
    public static void b2Shape_EnableHitEvents(b2ShapeId shapeId, boolean flag) {
        b2Shape_EnableHitEvents_internal(shapeId.getPointer(), flag);
    }

    public static native void b2Shape_EnableHitEvents_internal(long shapeId, boolean flag);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, flag, 1, return);
    	b2Shape_EnableHitEvents(*(b2ShapeId*)shapeId, (bool)flag);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Returns true if hit events are enabled
     */
    public static boolean b2Shape_AreHitEventsEnabled(b2ShapeId shapeId) {
        return b2Shape_AreHitEventsEnabled_internal(shapeId.getPointer());
    }

    public static native boolean b2Shape_AreHitEventsEnabled_internal(long shapeId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2Shape_AreHitEventsEnabled(*(b2ShapeId*)shapeId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Test a world point for overlap with a shape
     */
    public static boolean b2Shape_TestPoint(b2ShapeId shapeId, b2Vec2 point) {
        return b2Shape_TestPoint_internal(shapeId.getPointer(), point.getPointer());
    }

    public static native boolean b2Shape_TestPoint_internal(long shapeId, long point);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2Shape_TestPoint(*(b2ShapeId*)shapeId, *(b2Pos*)point);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Ray cast a single shape. The ray starts at the origin and extends by the translation. The output
     * point is a world position.
     */
    public static b2CastOutput b2Shape_CastRay(b2ShapeId shapeId, b2Vec2 origin, b2Vec2 translation) {
        return new b2CastOutput(b2Shape_CastRay_internal(shapeId.getPointer(), origin.getPointer(), translation.getPointer(), 0), true);
    }

    /**
     * Ray cast a single shape. The ray starts at the origin and extends by the translation. The output
     * point is a world position.
     */
    public static void b2Shape_CastRay(b2ShapeId shapeId, b2Vec2 origin, b2Vec2 translation, b2CastOutput _retPar) {
        b2Shape_CastRay_internal(shapeId.getPointer(), origin.getPointer(), translation.getPointer(), _retPar.getPointer());
    }

    public static native long b2Shape_CastRay_internal(long shapeId, long origin, long translation, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2WorldCastOutput* _ret = (b2WorldCastOutput*) (_retPar == 0 ? malloc(sizeof(b2WorldCastOutput)) : (void*)_retPar);
    	*_ret = b2Shape_CastRay(*(b2ShapeId*)shapeId, *(b2Pos*)origin, *(b2Vec2*)translation);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get a copy of the shape's circle. Asserts the type is correct.
     */
    public static b2Circle b2Shape_GetCircle(b2ShapeId shapeId) {
        return new b2Circle(b2Shape_GetCircle_internal(shapeId.getPointer(), 0), true);
    }

    /**
     * Get a copy of the shape's circle. Asserts the type is correct.
     */
    public static void b2Shape_GetCircle(b2ShapeId shapeId, b2Circle _retPar) {
        b2Shape_GetCircle_internal(shapeId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Shape_GetCircle_internal(long shapeId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Circle* _ret = (b2Circle*) (_retPar == 0 ? malloc(sizeof(b2Circle)) : (void*)_retPar);
    	*_ret = b2Shape_GetCircle(*(b2ShapeId*)shapeId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get a copy of the shape's line segment. Asserts the type is correct.
     */
    public static b2Segment b2Shape_GetSegment(b2ShapeId shapeId) {
        return new b2Segment(b2Shape_GetSegment_internal(shapeId.getPointer(), 0), true);
    }

    /**
     * Get a copy of the shape's line segment. Asserts the type is correct.
     */
    public static void b2Shape_GetSegment(b2ShapeId shapeId, b2Segment _retPar) {
        b2Shape_GetSegment_internal(shapeId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Shape_GetSegment_internal(long shapeId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Segment* _ret = (b2Segment*) (_retPar == 0 ? malloc(sizeof(b2Segment)) : (void*)_retPar);
    	*_ret = b2Shape_GetSegment(*(b2ShapeId*)shapeId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get a copy of the shape's chain segment. These come from chain shapes. Asserts the type is
     * correct.
     */
    public static b2ChainSegment b2Shape_GetChainSegment(b2ShapeId shapeId) {
        return new b2ChainSegment(b2Shape_GetChainSegment_internal(shapeId.getPointer(), 0), true);
    }

    /**
     * Get a copy of the shape's chain segment. These come from chain shapes. Asserts the type is
     * correct.
     */
    public static void b2Shape_GetChainSegment(b2ShapeId shapeId, b2ChainSegment _retPar) {
        b2Shape_GetChainSegment_internal(shapeId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Shape_GetChainSegment_internal(long shapeId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2ChainSegment* _ret = (b2ChainSegment*) (_retPar == 0 ? malloc(sizeof(b2ChainSegment)) : (void*)_retPar);
    	*_ret = b2Shape_GetChainSegment(*(b2ShapeId*)shapeId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get a copy of the shape's capsule. Asserts the type is correct.
     */
    public static b2Capsule b2Shape_GetCapsule(b2ShapeId shapeId) {
        return new b2Capsule(b2Shape_GetCapsule_internal(shapeId.getPointer(), 0), true);
    }

    /**
     * Get a copy of the shape's capsule. Asserts the type is correct.
     */
    public static void b2Shape_GetCapsule(b2ShapeId shapeId, b2Capsule _retPar) {
        b2Shape_GetCapsule_internal(shapeId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Shape_GetCapsule_internal(long shapeId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Capsule* _ret = (b2Capsule*) (_retPar == 0 ? malloc(sizeof(b2Capsule)) : (void*)_retPar);
    	*_ret = b2Shape_GetCapsule(*(b2ShapeId*)shapeId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get a copy of the shape's convex polygon. Asserts the type is correct.
     */
    public static b2Polygon b2Shape_GetPolygon(b2ShapeId shapeId) {
        return new b2Polygon(b2Shape_GetPolygon_internal(shapeId.getPointer(), 0), true);
    }

    /**
     * Get a copy of the shape's convex polygon. Asserts the type is correct.
     */
    public static void b2Shape_GetPolygon(b2ShapeId shapeId, b2Polygon _retPar) {
        b2Shape_GetPolygon_internal(shapeId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Shape_GetPolygon_internal(long shapeId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Polygon* _ret = (b2Polygon*) (_retPar == 0 ? malloc(sizeof(b2Polygon)) : (void*)_retPar);
    	*_ret = b2Shape_GetPolygon(*(b2ShapeId*)shapeId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Allows you to change a shape to be a circle or update the current circle. This does not modify
     * the mass properties.
     * @see Box2d#b2Body_UpdateMassFromShapes
     */
    public static void b2Shape_SetCircle(b2ShapeId shapeId, b2Circle.b2CirclePointer circle) {
        b2Shape_SetCircle_internal(shapeId.getPointer(), circle.getPointer());
    }

    public static native void b2Shape_SetCircle_internal(long shapeId, long circle);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Shape_SetCircle(*(b2ShapeId*)shapeId, (const b2Circle *)circle);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Allows you to change a shape to be a capsule or update the current capsule. This does not modify
     * the mass properties.
     * @see Box2d#b2Body_UpdateMassFromShapes
     */
    public static void b2Shape_SetCapsule(b2ShapeId shapeId, b2Capsule.b2CapsulePointer capsule) {
        b2Shape_SetCapsule_internal(shapeId.getPointer(), capsule.getPointer());
    }

    public static native void b2Shape_SetCapsule_internal(long shapeId, long capsule);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Shape_SetCapsule(*(b2ShapeId*)shapeId, (const b2Capsule *)capsule);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Allows you to change a shape to be a segment or update the current segment.
     */
    public static void b2Shape_SetSegment(b2ShapeId shapeId, b2Segment.b2SegmentPointer segment) {
        b2Shape_SetSegment_internal(shapeId.getPointer(), segment.getPointer());
    }

    public static native void b2Shape_SetSegment_internal(long shapeId, long segment);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Shape_SetSegment(*(b2ShapeId*)shapeId, (const b2Segment *)segment);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Allows you to change a shape to be a polygon or update the current polygon. This does not modify
     * the mass properties.
     * @see Box2d#b2Body_UpdateMassFromShapes
     */
    public static void b2Shape_SetPolygon(b2ShapeId shapeId, b2Polygon.b2PolygonPointer polygon) {
        b2Shape_SetPolygon_internal(shapeId.getPointer(), polygon.getPointer());
    }

    public static native void b2Shape_SetPolygon_internal(long shapeId, long polygon);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Shape_SetPolygon(*(b2ShapeId*)shapeId, (const b2Polygon *)polygon);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Allows you to change a shape to be a loose chain segment or update the current chain segment.
     * The resulting shape does not belong to a chain shape. Asserts if the shape is already a chain
     * segment owned by a chain shape (chainId != B2_NULL_INDEX).
     */
    public static void b2Shape_SetChainSegment(b2ShapeId shapeId, b2ChainSegment.b2ChainSegmentPointer chainSegment) {
        b2Shape_SetChainSegment_internal(shapeId.getPointer(), chainSegment.getPointer());
    }

    public static native void b2Shape_SetChainSegment_internal(long shapeId, long chainSegment);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Shape_SetChainSegment(*(b2ShapeId*)shapeId, (const b2ChainSegment *)chainSegment);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the parent chain id if the shape type is a chain segment, otherwise returns b2_nullChainId.
     */
    public static b2ChainId b2Shape_GetParentChain(b2ShapeId shapeId) {
        return new b2ChainId(b2Shape_GetParentChain_internal(shapeId.getPointer(), 0), true);
    }

    /**
     * Get the parent chain id if the shape type is a chain segment, otherwise returns b2_nullChainId.
     */
    public static void b2Shape_GetParentChain(b2ShapeId shapeId, b2ChainId _retPar) {
        b2Shape_GetParentChain_internal(shapeId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Shape_GetParentChain_internal(long shapeId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2ChainId* _ret = (b2ChainId*) (_retPar == 0 ? malloc(sizeof(b2ChainId)) : (void*)_retPar);
    	*_ret = b2Shape_GetParentChain(*(b2ShapeId*)shapeId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the maximum capacity required for retrieving all the touching contacts on a shape
     */
    public static int b2Shape_GetContactCapacity(b2ShapeId shapeId) {
        return b2Shape_GetContactCapacity_internal(shapeId.getPointer());
    }

    public static native int b2Shape_GetContactCapacity_internal(long shapeId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jint)b2Shape_GetContactCapacity(*(b2ShapeId*)shapeId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the touching contact data for a shape. The provided shapeId will be either shapeIdA or
     * shapeIdB on the contact data.
     * @note Box2D uses speculative collision so some contact points may be separated.
     * @returns the number of elements filled in the provided array
     * @warning do not ignore the return value, it specifies the valid number of elements
     */
    public static int b2Shape_GetContactData(b2ShapeId shapeId, b2ContactData.b2ContactDataPointer contactData, int capacity) {
        return b2Shape_GetContactData_internal(shapeId.getPointer(), contactData.getPointer(), capacity);
    }

    public static native int b2Shape_GetContactData_internal(long shapeId, long contactData, int capacity);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, capacity, 2, return 0);
    	return (jint)b2Shape_GetContactData(*(b2ShapeId*)shapeId, (b2ContactData *)contactData, (int)capacity);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the maximum capacity required for retrieving all the overlapped shapes on a sensor shape.
     * This returns 0 if the provided shape is not a sensor.
     * @param shapeId the id of a sensor shape
     * @returns the required capacity to get all the overlaps in b2Shape_GetSensorData
     */
    public static int b2Shape_GetSensorCapacity(b2ShapeId shapeId) {
        return b2Shape_GetSensorCapacity_internal(shapeId.getPointer());
    }

    public static native int b2Shape_GetSensorCapacity_internal(long shapeId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jint)b2Shape_GetSensorCapacity(*(b2ShapeId*)shapeId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the overlap data for a sensor shape computed during the previous world step.
     * @param shapeId the id of a sensor shape
     * @param visitorIds a user allocated array that is filled with the overlapping shapes (visitors)
     * @param capacity the capacity of visitorIds
     * @returns the number of elements filled in the provided array
     * @warning do not ignore the return value, it specifies the valid number of elements
     * @warning overlaps may contain destroyed shapes so use b2Shape_IsValid to confirm each overlap
     */
    public static int b2Shape_GetSensorData(b2ShapeId shapeId, b2ShapeId.b2ShapeIdPointer visitorIds, int capacity) {
        return b2Shape_GetSensorData_internal(shapeId.getPointer(), visitorIds.getPointer(), capacity);
    }

    public static native int b2Shape_GetSensorData_internal(long shapeId, long visitorIds, int capacity);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, capacity, 2, return 0);
    	return (jint)b2Shape_GetSensorData(*(b2ShapeId*)shapeId, (b2ShapeId *)visitorIds, (int)capacity);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the current world AABB
     */
    public static b2AABB b2Shape_GetBounds(b2ShapeId shapeId) {
        return new b2AABB(b2Shape_GetBounds_internal(shapeId.getPointer(), 0), true);
    }

    /**
     * Get the current world AABB
     */
    public static void b2Shape_GetBounds(b2ShapeId shapeId, b2AABB _retPar) {
        b2Shape_GetBounds_internal(shapeId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Shape_GetBounds_internal(long shapeId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2AABB* _ret = (b2AABB*) (_retPar == 0 ? malloc(sizeof(b2AABB)) : (void*)_retPar);
    	*_ret = b2Shape_GetBounds(*(b2ShapeId*)shapeId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Compute the mass data for a shape
     */
    public static b2MassData b2Shape_ComputeMassData(b2ShapeId shapeId) {
        return new b2MassData(b2Shape_ComputeMassData_internal(shapeId.getPointer(), 0), true);
    }

    /**
     * Compute the mass data for a shape
     */
    public static void b2Shape_ComputeMassData(b2ShapeId shapeId, b2MassData _retPar) {
        b2Shape_ComputeMassData_internal(shapeId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Shape_ComputeMassData_internal(long shapeId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2MassData* _ret = (b2MassData*) (_retPar == 0 ? malloc(sizeof(b2MassData)) : (void*)_retPar);
    	*_ret = b2Shape_ComputeMassData(*(b2ShapeId*)shapeId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the closest point on a shape to a target point. Target and result are world positions.
     */
    public static b2Vec2 b2Shape_GetClosestPoint(b2ShapeId shapeId, b2Vec2 target) {
        return new b2Vec2(b2Shape_GetClosestPoint_internal(shapeId.getPointer(), target.getPointer(), 0), true);
    }

    /**
     * Get the closest point on a shape to a target point. Target and result are world positions.
     */
    public static void b2Shape_GetClosestPoint(b2ShapeId shapeId, b2Vec2 target, b2Vec2 _retPar) {
        b2Shape_GetClosestPoint_internal(shapeId.getPointer(), target.getPointer(), _retPar.getPointer());
    }

    public static native long b2Shape_GetClosestPoint_internal(long shapeId, long target, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Pos* _ret = (b2Pos*) (_retPar == 0 ? malloc(sizeof(b2Pos)) : (void*)_retPar);
    	*_ret = b2Shape_GetClosestPoint(*(b2ShapeId*)shapeId, *(b2Pos*)target);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Apply a wind force to the body for this shape using the density of air. This considers the
     * projected area of the shape in the wind direction. This also considers the relative velocity of
     * the shape.
     * @param shapeId the shape id
     * @param wind the wind velocity in world space
     * @param drag the drag coefficient, the force that opposes the relative velocity
     * @param lift the lift coefficient, the force that is perpendicular to the relative velocity
     * @param wake should this wake the body
     */
    public static void b2Shape_ApplyWind(b2ShapeId shapeId, b2Vec2 wind, float drag, float lift, boolean wake) {
        b2Shape_ApplyWind_internal(shapeId.getPointer(), wind.getPointer(), drag, lift, wake);
    }

    public static native void b2Shape_ApplyWind_internal(long shapeId, long wind, float drag, float lift, boolean wake);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, wake, 4, return);
    	b2Shape_ApplyWind(*(b2ShapeId*)shapeId, *(b2Vec2*)wind, (float)drag, (float)lift, (bool)wake);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Create a chain shape
     * @see b2ChainDef for details
     */
    public static b2ChainId b2CreateChain(b2BodyId bodyId, b2ChainDef.b2ChainDefPointer def) {
        return new b2ChainId(b2CreateChain_internal(bodyId.getPointer(), def.getPointer(), 0), true);
    }

    /**
     * Create a chain shape
     * @see b2ChainDef for details
     */
    public static void b2CreateChain(b2BodyId bodyId, b2ChainDef.b2ChainDefPointer def, b2ChainId _retPar) {
        b2CreateChain_internal(bodyId.getPointer(), def.getPointer(), _retPar.getPointer());
    }

    public static native long b2CreateChain_internal(long bodyId, long def, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2ChainId* _ret = (b2ChainId*) (_retPar == 0 ? malloc(sizeof(b2ChainId)) : (void*)_retPar);
    	*_ret = b2CreateChain(*(b2BodyId*)bodyId, (const b2ChainDef *)def);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Destroy a chain shape
     */
    public static void b2DestroyChain(b2ChainId chainId) {
        b2DestroyChain_internal(chainId.getPointer());
    }

    public static native void b2DestroyChain_internal(long chainId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2DestroyChain(*(b2ChainId*)chainId);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the world that owns this chain shape
     */
    public static b2WorldId b2Chain_GetWorld(b2ChainId chainId) {
        return new b2WorldId(b2Chain_GetWorld_internal(chainId.getPointer(), 0), true);
    }

    /**
     * Get the world that owns this chain shape
     */
    public static void b2Chain_GetWorld(b2ChainId chainId, b2WorldId _retPar) {
        b2Chain_GetWorld_internal(chainId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Chain_GetWorld_internal(long chainId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2WorldId* _ret = (b2WorldId*) (_retPar == 0 ? malloc(sizeof(b2WorldId)) : (void*)_retPar);
    	*_ret = b2Chain_GetWorld(*(b2ChainId*)chainId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the number of segments on this chain
     */
    public static int b2Chain_GetSegmentCount(b2ChainId chainId) {
        return b2Chain_GetSegmentCount_internal(chainId.getPointer());
    }

    public static native int b2Chain_GetSegmentCount_internal(long chainId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jint)b2Chain_GetSegmentCount(*(b2ChainId*)chainId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Fill a user array with chain segment shape ids up to the specified capacity. Returns the actual
     * number of segments returned.
     */
    public static int b2Chain_GetSegments(b2ChainId chainId, b2ShapeId.b2ShapeIdPointer segmentArray, int capacity) {
        return b2Chain_GetSegments_internal(chainId.getPointer(), segmentArray.getPointer(), capacity);
    }

    public static native int b2Chain_GetSegments_internal(long chainId, long segmentArray, int capacity);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, capacity, 2, return 0);
    	return (jint)b2Chain_GetSegments(*(b2ChainId*)chainId, (b2ShapeId *)segmentArray, (int)capacity);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the chain material on all segments.
     */
    public static void b2Chain_SetAllSurfaceMaterials(b2ChainId chainId, b2SurfaceMaterial.b2SurfaceMaterialPointer material) {
        b2Chain_SetAllSurfaceMaterials_internal(chainId.getPointer(), material.getPointer());
    }

    public static native void b2Chain_SetAllSurfaceMaterials_internal(long chainId, long material);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Chain_SetAllSurfaceMaterials(*(b2ChainId*)chainId, (const b2SurfaceMaterial *)material);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Set a chain material by segment index.
     */
    public static void b2Chain_SetSurfaceMaterial(b2ChainId chainId, b2SurfaceMaterial.b2SurfaceMaterialPointer material, int segmentIndex) {
        b2Chain_SetSurfaceMaterial_internal(chainId.getPointer(), material.getPointer(), segmentIndex);
    }

    public static native void b2Chain_SetSurfaceMaterial_internal(long chainId, long material, int segmentIndex);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, segmentIndex, 2, return);
    	b2Chain_SetSurfaceMaterial(*(b2ChainId*)chainId, (const b2SurfaceMaterial *)material, (int)segmentIndex);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get a chain material by segment index.
     */
    public static b2SurfaceMaterial b2Chain_GetSurfaceMaterial(b2ChainId chainId, int segmentIndex) {
        return new b2SurfaceMaterial(b2Chain_GetSurfaceMaterial_internal(chainId.getPointer(), segmentIndex, 0), true);
    }

    /**
     * Get a chain material by segment index.
     */
    public static void b2Chain_GetSurfaceMaterial(b2ChainId chainId, int segmentIndex, b2SurfaceMaterial _retPar) {
        b2Chain_GetSurfaceMaterial_internal(chainId.getPointer(), segmentIndex, _retPar.getPointer());
    }

    public static native long b2Chain_GetSurfaceMaterial_internal(long chainId, int segmentIndex, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, segmentIndex, 1, return 0);
    	b2SurfaceMaterial* _ret = (b2SurfaceMaterial*) (_retPar == 0 ? malloc(sizeof(b2SurfaceMaterial)) : (void*)_retPar);
    	*_ret = b2Chain_GetSurfaceMaterial(*(b2ChainId*)chainId, (int)segmentIndex);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Chain identifier validation. Provides validation for up to 64K allocations.
     */
    public static boolean b2Chain_IsValid(b2ChainId id) {
        return b2Chain_IsValid_internal(id.getPointer());
    }

    public static native boolean b2Chain_IsValid_internal(long id);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2Chain_IsValid(*(b2ChainId*)id);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Destroy a joint.
     */
    public static void b2DestroyJoint(b2JointId jointId) {
        b2DestroyJoint_internal(jointId.getPointer());
    }

    public static native void b2DestroyJoint_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2DestroyJoint(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Joint identifier validation. Provides validation for up to 64K allocations.
     */
    public static boolean b2Joint_IsValid(b2JointId id) {
        return b2Joint_IsValid_internal(id.getPointer());
    }

    public static native boolean b2Joint_IsValid_internal(long id);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2Joint_IsValid(*(b2JointId*)id);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the joint type
     */
    public static b2JointType b2Joint_GetType(b2JointId jointId) {
        return b2JointType.getByIndex((int) b2Joint_GetType_internal(jointId.getPointer()));
    }

    public static native int b2Joint_GetType_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jint)b2Joint_GetType(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get body A id on a joint
     */
    public static b2BodyId b2Joint_GetBodyA(b2JointId jointId) {
        return new b2BodyId(b2Joint_GetBodyA_internal(jointId.getPointer(), 0), true);
    }

    /**
     * Get body A id on a joint
     */
    public static void b2Joint_GetBodyA(b2JointId jointId, b2BodyId _retPar) {
        b2Joint_GetBodyA_internal(jointId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Joint_GetBodyA_internal(long jointId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2BodyId* _ret = (b2BodyId*) (_retPar == 0 ? malloc(sizeof(b2BodyId)) : (void*)_retPar);
    	*_ret = b2Joint_GetBodyA(*(b2JointId*)jointId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get body B id on a joint
     */
    public static b2BodyId b2Joint_GetBodyB(b2JointId jointId) {
        return new b2BodyId(b2Joint_GetBodyB_internal(jointId.getPointer(), 0), true);
    }

    /**
     * Get body B id on a joint
     */
    public static void b2Joint_GetBodyB(b2JointId jointId, b2BodyId _retPar) {
        b2Joint_GetBodyB_internal(jointId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Joint_GetBodyB_internal(long jointId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2BodyId* _ret = (b2BodyId*) (_retPar == 0 ? malloc(sizeof(b2BodyId)) : (void*)_retPar);
    	*_ret = b2Joint_GetBodyB(*(b2JointId*)jointId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the world that owns this joint
     */
    public static b2WorldId b2Joint_GetWorld(b2JointId jointId) {
        return new b2WorldId(b2Joint_GetWorld_internal(jointId.getPointer(), 0), true);
    }

    /**
     * Get the world that owns this joint
     */
    public static void b2Joint_GetWorld(b2JointId jointId, b2WorldId _retPar) {
        b2Joint_GetWorld_internal(jointId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Joint_GetWorld_internal(long jointId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2WorldId* _ret = (b2WorldId*) (_retPar == 0 ? malloc(sizeof(b2WorldId)) : (void*)_retPar);
    	*_ret = b2Joint_GetWorld(*(b2JointId*)jointId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the local frame on bodyA
     */
    public static void b2Joint_SetLocalFrameA(b2JointId jointId, b2Transform localFrame) {
        b2Joint_SetLocalFrameA_internal(jointId.getPointer(), localFrame.getPointer());
    }

    public static native void b2Joint_SetLocalFrameA_internal(long jointId, long localFrame);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Joint_SetLocalFrameA(*(b2JointId*)jointId, *(b2Transform*)localFrame);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the local frame on bodyA
     */
    public static b2Transform b2Joint_GetLocalFrameA(b2JointId jointId) {
        return new b2Transform(b2Joint_GetLocalFrameA_internal(jointId.getPointer(), 0), true);
    }

    /**
     * Get the local frame on bodyA
     */
    public static void b2Joint_GetLocalFrameA(b2JointId jointId, b2Transform _retPar) {
        b2Joint_GetLocalFrameA_internal(jointId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Joint_GetLocalFrameA_internal(long jointId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Transform* _ret = (b2Transform*) (_retPar == 0 ? malloc(sizeof(b2Transform)) : (void*)_retPar);
    	*_ret = b2Joint_GetLocalFrameA(*(b2JointId*)jointId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the local frame on bodyB
     */
    public static void b2Joint_SetLocalFrameB(b2JointId jointId, b2Transform localFrame) {
        b2Joint_SetLocalFrameB_internal(jointId.getPointer(), localFrame.getPointer());
    }

    public static native void b2Joint_SetLocalFrameB_internal(long jointId, long localFrame);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Joint_SetLocalFrameB(*(b2JointId*)jointId, *(b2Transform*)localFrame);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the local frame on bodyB
     */
    public static b2Transform b2Joint_GetLocalFrameB(b2JointId jointId) {
        return new b2Transform(b2Joint_GetLocalFrameB_internal(jointId.getPointer(), 0), true);
    }

    /**
     * Get the local frame on bodyB
     */
    public static void b2Joint_GetLocalFrameB(b2JointId jointId, b2Transform _retPar) {
        b2Joint_GetLocalFrameB_internal(jointId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Joint_GetLocalFrameB_internal(long jointId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Transform* _ret = (b2Transform*) (_retPar == 0 ? malloc(sizeof(b2Transform)) : (void*)_retPar);
    	*_ret = b2Joint_GetLocalFrameB(*(b2JointId*)jointId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Toggle collision between connected bodies
     */
    public static void b2Joint_SetCollideConnected(b2JointId jointId, boolean shouldCollide) {
        b2Joint_SetCollideConnected_internal(jointId.getPointer(), shouldCollide);
    }

    public static native void b2Joint_SetCollideConnected_internal(long jointId, boolean shouldCollide);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, shouldCollide, 1, return);
    	b2Joint_SetCollideConnected(*(b2JointId*)jointId, (bool)shouldCollide);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Is collision allowed between connected bodies?
     */
    public static boolean b2Joint_GetCollideConnected(b2JointId jointId) {
        return b2Joint_GetCollideConnected_internal(jointId.getPointer());
    }

    public static native boolean b2Joint_GetCollideConnected_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2Joint_GetCollideConnected(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the user data on a joint
     */
    public static void b2Joint_SetUserData(b2JointId jointId, VoidPointer userData) {
        b2Joint_SetUserData_internal(jointId.getPointer(), userData.getPointer());
    }

    public static native void b2Joint_SetUserData_internal(long jointId, long userData);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Joint_SetUserData(*(b2JointId*)jointId, (void *)userData);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the user data on a joint
     */
    public static VoidPointer b2Joint_GetUserData(b2JointId jointId) {
        return new VoidPointer(b2Joint_GetUserData_internal(jointId.getPointer()), false);
    }

    /**
     * Get the user data on a joint
     */
    public static void b2Joint_GetUserData(b2JointId jointId, VoidPointer _retPar) {
        _retPar.setPointer(b2Joint_GetUserData_internal(jointId.getPointer()));
    }

    public static native long b2Joint_GetUserData_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jlong)b2Joint_GetUserData(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Wake the bodies connected to this joint
     */
    public static void b2Joint_WakeBodies(b2JointId jointId) {
        b2Joint_WakeBodies_internal(jointId.getPointer());
    }

    public static native void b2Joint_WakeBodies_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Joint_WakeBodies(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the current constraint force for this joint. Usually in Newtons.
     */
    public static b2Vec2 b2Joint_GetConstraintForce(b2JointId jointId) {
        return new b2Vec2(b2Joint_GetConstraintForce_internal(jointId.getPointer(), 0), true);
    }

    /**
     * Get the current constraint force for this joint. Usually in Newtons.
     */
    public static void b2Joint_GetConstraintForce(b2JointId jointId, b2Vec2 _retPar) {
        b2Joint_GetConstraintForce_internal(jointId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Joint_GetConstraintForce_internal(long jointId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2Joint_GetConstraintForce(*(b2JointId*)jointId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the current constraint torque for this joint. Usually in Newton * meters.
     */
    public static float b2Joint_GetConstraintTorque(b2JointId jointId) {
        return b2Joint_GetConstraintTorque_internal(jointId.getPointer());
    }

    public static native float b2Joint_GetConstraintTorque_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Joint_GetConstraintTorque(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the current linear separation error for this joint. Does not consider admissible movement.
     * Usually in meters.
     */
    public static float b2Joint_GetLinearSeparation(b2JointId jointId) {
        return b2Joint_GetLinearSeparation_internal(jointId.getPointer());
    }

    public static native float b2Joint_GetLinearSeparation_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Joint_GetLinearSeparation(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the current angular separation error for this joint. Does not consider admissible movement.
     * Radians.
     */
    public static float b2Joint_GetAngularSeparation(b2JointId jointId) {
        return b2Joint_GetAngularSeparation_internal(jointId.getPointer());
    }

    public static native float b2Joint_GetAngularSeparation_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Joint_GetAngularSeparation(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the joint constraint tuning. Advanced feature.
     * @param jointId the joint
     * @param hertz the stiffness in Hertz (cycles per second)
     * @param dampingRatio the non-dimensional damping ratio (one for critical damping)
     */
    public static void b2Joint_SetConstraintTuning(b2JointId jointId, float hertz, float dampingRatio) {
        b2Joint_SetConstraintTuning_internal(jointId.getPointer(), hertz, dampingRatio);
    }

    public static native void b2Joint_SetConstraintTuning_internal(long jointId, float hertz, float dampingRatio);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Joint_SetConstraintTuning(*(b2JointId*)jointId, (float)hertz, (float)dampingRatio);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the joint constraint tuning. Advanced feature.
     */
    public static void b2Joint_GetConstraintTuning(b2JointId jointId, FloatPointer hertz, FloatPointer dampingRatio) {
        b2Joint_GetConstraintTuning_internal(jointId.getPointer(), hertz.getPointer(), dampingRatio.getPointer());
    }

    public static native void b2Joint_GetConstraintTuning_internal(long jointId, long hertz, long dampingRatio);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Joint_GetConstraintTuning(*(b2JointId*)jointId, (float *)hertz, (float *)dampingRatio);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Set the force threshold for joint events (Newtons)
     */
    public static void b2Joint_SetForceThreshold(b2JointId jointId, float threshold) {
        b2Joint_SetForceThreshold_internal(jointId.getPointer(), threshold);
    }

    public static native void b2Joint_SetForceThreshold_internal(long jointId, float threshold);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Joint_SetForceThreshold(*(b2JointId*)jointId, (float)threshold);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the force threshold for joint events (Newtons)
     */
    public static float b2Joint_GetForceThreshold(b2JointId jointId) {
        return b2Joint_GetForceThreshold_internal(jointId.getPointer());
    }

    public static native float b2Joint_GetForceThreshold_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Joint_GetForceThreshold(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the torque threshold for joint events (N-m)
     */
    public static void b2Joint_SetTorqueThreshold(b2JointId jointId, float threshold) {
        b2Joint_SetTorqueThreshold_internal(jointId.getPointer(), threshold);
    }

    public static native void b2Joint_SetTorqueThreshold_internal(long jointId, float threshold);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Joint_SetTorqueThreshold(*(b2JointId*)jointId, (float)threshold);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the torque threshold for joint events (N-m)
     */
    public static float b2Joint_GetTorqueThreshold(b2JointId jointId) {
        return b2Joint_GetTorqueThreshold_internal(jointId.getPointer());
    }

    public static native float b2Joint_GetTorqueThreshold_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2Joint_GetTorqueThreshold(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Create a distance joint
     * @see b2DistanceJointDef for details
     */
    public static b2JointId b2CreateDistanceJoint(b2WorldId worldId, b2DistanceJointDef.b2DistanceJointDefPointer def) {
        return new b2JointId(b2CreateDistanceJoint_internal(worldId.getPointer(), def.getPointer(), 0), true);
    }

    /**
     * Create a distance joint
     * @see b2DistanceJointDef for details
     */
    public static void b2CreateDistanceJoint(b2WorldId worldId, b2DistanceJointDef.b2DistanceJointDefPointer def, b2JointId _retPar) {
        b2CreateDistanceJoint_internal(worldId.getPointer(), def.getPointer(), _retPar.getPointer());
    }

    public static native long b2CreateDistanceJoint_internal(long worldId, long def, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2JointId* _ret = (b2JointId*) (_retPar == 0 ? malloc(sizeof(b2JointId)) : (void*)_retPar);
    	*_ret = b2CreateDistanceJoint(*(b2WorldId*)worldId, (const b2DistanceJointDef *)def);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the rest length of a distance joint
     * @param jointId The id for a distance joint
     * @param length The new distance joint length
     */
    public static void b2DistanceJoint_SetRestLength(b2JointId jointId, float length) {
        b2DistanceJoint_SetRestLength_internal(jointId.getPointer(), length);
    }

    public static native void b2DistanceJoint_SetRestLength_internal(long jointId, float length);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2DistanceJoint_SetRestLength(*(b2JointId*)jointId, (float)length);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the rest length of a distance joint
     */
    public static float b2DistanceJoint_GetRestLength(b2JointId jointId) {
        return b2DistanceJoint_GetRestLength_internal(jointId.getPointer());
    }

    public static native float b2DistanceJoint_GetRestLength_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2DistanceJoint_GetRestLength(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Enable/disable the distance joint spring. When disabled the distance joint is rigid.
     */
    public static void b2DistanceJoint_EnableSpring(b2JointId jointId, boolean enableSpring) {
        b2DistanceJoint_EnableSpring_internal(jointId.getPointer(), enableSpring);
    }

    public static native void b2DistanceJoint_EnableSpring_internal(long jointId, boolean enableSpring);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, enableSpring, 1, return);
    	b2DistanceJoint_EnableSpring(*(b2JointId*)jointId, (bool)enableSpring);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Is the distance joint spring enabled?
     */
    public static boolean b2DistanceJoint_IsSpringEnabled(b2JointId jointId) {
        return b2DistanceJoint_IsSpringEnabled_internal(jointId.getPointer());
    }

    public static native boolean b2DistanceJoint_IsSpringEnabled_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2DistanceJoint_IsSpringEnabled(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the force range for the spring.
     */
    public static void b2DistanceJoint_SetSpringForceRange(b2JointId jointId, float lowerForce, float upperForce) {
        b2DistanceJoint_SetSpringForceRange_internal(jointId.getPointer(), lowerForce, upperForce);
    }

    public static native void b2DistanceJoint_SetSpringForceRange_internal(long jointId, float lowerForce, float upperForce);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2DistanceJoint_SetSpringForceRange(*(b2JointId*)jointId, (float)lowerForce, (float)upperForce);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the force range for the spring.
     */
    public static void b2DistanceJoint_GetSpringForceRange(b2JointId jointId, FloatPointer lowerForce, FloatPointer upperForce) {
        b2DistanceJoint_GetSpringForceRange_internal(jointId.getPointer(), lowerForce.getPointer(), upperForce.getPointer());
    }

    public static native void b2DistanceJoint_GetSpringForceRange_internal(long jointId, long lowerForce, long upperForce);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2DistanceJoint_GetSpringForceRange(*(b2JointId*)jointId, (float *)lowerForce, (float *)upperForce);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Set the spring stiffness in Hertz
     */
    public static void b2DistanceJoint_SetSpringHertz(b2JointId jointId, float hertz) {
        b2DistanceJoint_SetSpringHertz_internal(jointId.getPointer(), hertz);
    }

    public static native void b2DistanceJoint_SetSpringHertz_internal(long jointId, float hertz);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2DistanceJoint_SetSpringHertz(*(b2JointId*)jointId, (float)hertz);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Set the spring damping ratio, non-dimensional
     */
    public static void b2DistanceJoint_SetSpringDampingRatio(b2JointId jointId, float dampingRatio) {
        b2DistanceJoint_SetSpringDampingRatio_internal(jointId.getPointer(), dampingRatio);
    }

    public static native void b2DistanceJoint_SetSpringDampingRatio_internal(long jointId, float dampingRatio);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2DistanceJoint_SetSpringDampingRatio(*(b2JointId*)jointId, (float)dampingRatio);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the spring Hertz
     */
    public static float b2DistanceJoint_GetSpringHertz(b2JointId jointId) {
        return b2DistanceJoint_GetSpringHertz_internal(jointId.getPointer());
    }

    public static native float b2DistanceJoint_GetSpringHertz_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2DistanceJoint_GetSpringHertz(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the spring damping ratio
     */
    public static float b2DistanceJoint_GetSpringDampingRatio(b2JointId jointId) {
        return b2DistanceJoint_GetSpringDampingRatio_internal(jointId.getPointer());
    }

    public static native float b2DistanceJoint_GetSpringDampingRatio_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2DistanceJoint_GetSpringDampingRatio(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the current spring force.
     */
    public static float b2DistanceJoint_GetSpringForce(b2JointId jointId) {
        return b2DistanceJoint_GetSpringForce_internal(jointId.getPointer());
    }

    public static native float b2DistanceJoint_GetSpringForce_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2DistanceJoint_GetSpringForce(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Enable joint limit. The limit only works if the joint spring is enabled. Otherwise the joint is
     * rigid and the limit has no effect.
     */
    public static void b2DistanceJoint_EnableLimit(b2JointId jointId, boolean enableLimit) {
        b2DistanceJoint_EnableLimit_internal(jointId.getPointer(), enableLimit);
    }

    public static native void b2DistanceJoint_EnableLimit_internal(long jointId, boolean enableLimit);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, enableLimit, 1, return);
    	b2DistanceJoint_EnableLimit(*(b2JointId*)jointId, (bool)enableLimit);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Is the distance joint limit enabled?
     */
    public static boolean b2DistanceJoint_IsLimitEnabled(b2JointId jointId) {
        return b2DistanceJoint_IsLimitEnabled_internal(jointId.getPointer());
    }

    public static native boolean b2DistanceJoint_IsLimitEnabled_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2DistanceJoint_IsLimitEnabled(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the minimum and maximum length parameters of a distance joint
     */
    public static void b2DistanceJoint_SetLimits(b2JointId jointId, float minLength, float maxLength) {
        b2DistanceJoint_SetLimits_internal(jointId.getPointer(), minLength, maxLength);
    }

    public static native void b2DistanceJoint_SetLimits_internal(long jointId, float minLength, float maxLength);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2DistanceJoint_SetLimits(*(b2JointId*)jointId, (float)minLength, (float)maxLength);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the distance joint minimum length
     */
    public static float b2DistanceJoint_GetLowerLimit(b2JointId jointId) {
        return b2DistanceJoint_GetLowerLimit_internal(jointId.getPointer());
    }

    public static native float b2DistanceJoint_GetLowerLimit_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2DistanceJoint_GetLowerLimit(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the distance joint maximum length
     */
    public static float b2DistanceJoint_GetUpperLimit(b2JointId jointId) {
        return b2DistanceJoint_GetUpperLimit_internal(jointId.getPointer());
    }

    public static native float b2DistanceJoint_GetUpperLimit_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2DistanceJoint_GetUpperLimit(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the current length of a distance joint
     */
    public static float b2DistanceJoint_GetCurrentLength(b2JointId jointId) {
        return b2DistanceJoint_GetCurrentLength_internal(jointId.getPointer());
    }

    public static native float b2DistanceJoint_GetCurrentLength_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2DistanceJoint_GetCurrentLength(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Enable/disable the distance joint motor
     */
    public static void b2DistanceJoint_EnableMotor(b2JointId jointId, boolean enableMotor) {
        b2DistanceJoint_EnableMotor_internal(jointId.getPointer(), enableMotor);
    }

    public static native void b2DistanceJoint_EnableMotor_internal(long jointId, boolean enableMotor);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, enableMotor, 1, return);
    	b2DistanceJoint_EnableMotor(*(b2JointId*)jointId, (bool)enableMotor);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Is the distance joint motor enabled?
     */
    public static boolean b2DistanceJoint_IsMotorEnabled(b2JointId jointId) {
        return b2DistanceJoint_IsMotorEnabled_internal(jointId.getPointer());
    }

    public static native boolean b2DistanceJoint_IsMotorEnabled_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2DistanceJoint_IsMotorEnabled(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the distance joint motor speed, usually in meters per second
     */
    public static void b2DistanceJoint_SetTargetMotorSpeed(b2JointId jointId, float motorSpeed) {
        b2DistanceJoint_SetTargetMotorSpeed_internal(jointId.getPointer(), motorSpeed);
    }

    public static native void b2DistanceJoint_SetTargetMotorSpeed_internal(long jointId, float motorSpeed);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2DistanceJoint_SetTargetMotorSpeed(*(b2JointId*)jointId, (float)motorSpeed);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the distance joint motor speed, usually in meters per second
     */
    public static float b2DistanceJoint_GetTargetMotorSpeed(b2JointId jointId) {
        return b2DistanceJoint_GetTargetMotorSpeed_internal(jointId.getPointer());
    }

    public static native float b2DistanceJoint_GetTargetMotorSpeed_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2DistanceJoint_GetTargetMotorSpeed(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the distance joint maximum motor force, usually in newtons
     */
    public static void b2DistanceJoint_SetMaxMotorForce(b2JointId jointId, float force) {
        b2DistanceJoint_SetMaxMotorForce_internal(jointId.getPointer(), force);
    }

    public static native void b2DistanceJoint_SetMaxMotorForce_internal(long jointId, float force);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2DistanceJoint_SetMaxMotorForce(*(b2JointId*)jointId, (float)force);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the distance joint maximum motor force, usually in newtons
     */
    public static float b2DistanceJoint_GetMaxMotorForce(b2JointId jointId) {
        return b2DistanceJoint_GetMaxMotorForce_internal(jointId.getPointer());
    }

    public static native float b2DistanceJoint_GetMaxMotorForce_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2DistanceJoint_GetMaxMotorForce(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the distance joint current motor force, usually in newtons
     */
    public static float b2DistanceJoint_GetCurrentMotorForce(b2JointId jointId) {
        return b2DistanceJoint_GetCurrentMotorForce_internal(jointId.getPointer());
    }

    public static native float b2DistanceJoint_GetCurrentMotorForce_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2DistanceJoint_GetCurrentMotorForce(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Create a filter joint.
     * @see b2FilterJointDef for details
     */
    public static b2JointId b2CreateFilterJoint(b2WorldId worldId, b2FilterJointDef.b2FilterJointDefPointer def) {
        return new b2JointId(b2CreateFilterJoint_internal(worldId.getPointer(), def.getPointer(), 0), true);
    }

    /**
     * Create a filter joint.
     * @see b2FilterJointDef for details
     */
    public static void b2CreateFilterJoint(b2WorldId worldId, b2FilterJointDef.b2FilterJointDefPointer def, b2JointId _retPar) {
        b2CreateFilterJoint_internal(worldId.getPointer(), def.getPointer(), _retPar.getPointer());
    }

    public static native long b2CreateFilterJoint_internal(long worldId, long def, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2JointId* _ret = (b2JointId*) (_retPar == 0 ? malloc(sizeof(b2JointId)) : (void*)_retPar);
    	*_ret = b2CreateFilterJoint(*(b2WorldId*)worldId, (const b2FilterJointDef *)def);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Create a motor joint
     * @see b2MotorJointDef for details
     */
    public static b2JointId b2CreateMotorJoint(b2WorldId worldId, b2MotorJointDef.b2MotorJointDefPointer def) {
        return new b2JointId(b2CreateMotorJoint_internal(worldId.getPointer(), def.getPointer(), 0), true);
    }

    /**
     * Create a motor joint
     * @see b2MotorJointDef for details
     */
    public static void b2CreateMotorJoint(b2WorldId worldId, b2MotorJointDef.b2MotorJointDefPointer def, b2JointId _retPar) {
        b2CreateMotorJoint_internal(worldId.getPointer(), def.getPointer(), _retPar.getPointer());
    }

    public static native long b2CreateMotorJoint_internal(long worldId, long def, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2JointId* _ret = (b2JointId*) (_retPar == 0 ? malloc(sizeof(b2JointId)) : (void*)_retPar);
    	*_ret = b2CreateMotorJoint(*(b2WorldId*)worldId, (const b2MotorJointDef *)def);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the desired relative linear velocity in meters per second
     */
    public static void b2MotorJoint_SetLinearVelocity(b2JointId jointId, b2Vec2 velocity) {
        b2MotorJoint_SetLinearVelocity_internal(jointId.getPointer(), velocity.getPointer());
    }

    public static native void b2MotorJoint_SetLinearVelocity_internal(long jointId, long velocity);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2MotorJoint_SetLinearVelocity(*(b2JointId*)jointId, *(b2Vec2*)velocity);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the desired relative linear velocity in meters per second
     */
    public static b2Vec2 b2MotorJoint_GetLinearVelocity(b2JointId jointId) {
        return new b2Vec2(b2MotorJoint_GetLinearVelocity_internal(jointId.getPointer(), 0), true);
    }

    /**
     * Get the desired relative linear velocity in meters per second
     */
    public static void b2MotorJoint_GetLinearVelocity(b2JointId jointId, b2Vec2 _retPar) {
        b2MotorJoint_GetLinearVelocity_internal(jointId.getPointer(), _retPar.getPointer());
    }

    public static native long b2MotorJoint_GetLinearVelocity_internal(long jointId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2MotorJoint_GetLinearVelocity(*(b2JointId*)jointId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the desired relative angular velocity in radians per second
     */
    public static void b2MotorJoint_SetAngularVelocity(b2JointId jointId, float velocity) {
        b2MotorJoint_SetAngularVelocity_internal(jointId.getPointer(), velocity);
    }

    public static native void b2MotorJoint_SetAngularVelocity_internal(long jointId, float velocity);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2MotorJoint_SetAngularVelocity(*(b2JointId*)jointId, (float)velocity);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the desired relative angular velocity in radians per second
     */
    public static float b2MotorJoint_GetAngularVelocity(b2JointId jointId) {
        return b2MotorJoint_GetAngularVelocity_internal(jointId.getPointer());
    }

    public static native float b2MotorJoint_GetAngularVelocity_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2MotorJoint_GetAngularVelocity(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the motor joint maximum force, usually in newtons
     */
    public static void b2MotorJoint_SetMaxVelocityForce(b2JointId jointId, float maxForce) {
        b2MotorJoint_SetMaxVelocityForce_internal(jointId.getPointer(), maxForce);
    }

    public static native void b2MotorJoint_SetMaxVelocityForce_internal(long jointId, float maxForce);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2MotorJoint_SetMaxVelocityForce(*(b2JointId*)jointId, (float)maxForce);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the motor joint maximum force, usually in newtons
     */
    public static float b2MotorJoint_GetMaxVelocityForce(b2JointId jointId) {
        return b2MotorJoint_GetMaxVelocityForce_internal(jointId.getPointer());
    }

    public static native float b2MotorJoint_GetMaxVelocityForce_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2MotorJoint_GetMaxVelocityForce(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the motor joint maximum torque, usually in newton-meters
     */
    public static void b2MotorJoint_SetMaxVelocityTorque(b2JointId jointId, float maxTorque) {
        b2MotorJoint_SetMaxVelocityTorque_internal(jointId.getPointer(), maxTorque);
    }

    public static native void b2MotorJoint_SetMaxVelocityTorque_internal(long jointId, float maxTorque);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2MotorJoint_SetMaxVelocityTorque(*(b2JointId*)jointId, (float)maxTorque);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the motor joint maximum torque, usually in newton-meters
     */
    public static float b2MotorJoint_GetMaxVelocityTorque(b2JointId jointId) {
        return b2MotorJoint_GetMaxVelocityTorque_internal(jointId.getPointer());
    }

    public static native float b2MotorJoint_GetMaxVelocityTorque_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2MotorJoint_GetMaxVelocityTorque(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the spring linear hertz stiffness
     */
    public static void b2MotorJoint_SetLinearHertz(b2JointId jointId, float hertz) {
        b2MotorJoint_SetLinearHertz_internal(jointId.getPointer(), hertz);
    }

    public static native void b2MotorJoint_SetLinearHertz_internal(long jointId, float hertz);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2MotorJoint_SetLinearHertz(*(b2JointId*)jointId, (float)hertz);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the spring linear hertz stiffness
     */
    public static float b2MotorJoint_GetLinearHertz(b2JointId jointId) {
        return b2MotorJoint_GetLinearHertz_internal(jointId.getPointer());
    }

    public static native float b2MotorJoint_GetLinearHertz_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2MotorJoint_GetLinearHertz(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the spring linear damping ratio. Use 1.0 for critical damping.
     */
    public static void b2MotorJoint_SetLinearDampingRatio(b2JointId jointId, float damping) {
        b2MotorJoint_SetLinearDampingRatio_internal(jointId.getPointer(), damping);
    }

    public static native void b2MotorJoint_SetLinearDampingRatio_internal(long jointId, float damping);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2MotorJoint_SetLinearDampingRatio(*(b2JointId*)jointId, (float)damping);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the spring linear damping ratio.
     */
    public static float b2MotorJoint_GetLinearDampingRatio(b2JointId jointId) {
        return b2MotorJoint_GetLinearDampingRatio_internal(jointId.getPointer());
    }

    public static native float b2MotorJoint_GetLinearDampingRatio_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2MotorJoint_GetLinearDampingRatio(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the spring angular hertz stiffness
     */
    public static void b2MotorJoint_SetAngularHertz(b2JointId jointId, float hertz) {
        b2MotorJoint_SetAngularHertz_internal(jointId.getPointer(), hertz);
    }

    public static native void b2MotorJoint_SetAngularHertz_internal(long jointId, float hertz);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2MotorJoint_SetAngularHertz(*(b2JointId*)jointId, (float)hertz);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the spring angular hertz stiffness
     */
    public static float b2MotorJoint_GetAngularHertz(b2JointId jointId) {
        return b2MotorJoint_GetAngularHertz_internal(jointId.getPointer());
    }

    public static native float b2MotorJoint_GetAngularHertz_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2MotorJoint_GetAngularHertz(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the spring angular damping ratio. Use 1.0 for critical damping.
     */
    public static void b2MotorJoint_SetAngularDampingRatio(b2JointId jointId, float damping) {
        b2MotorJoint_SetAngularDampingRatio_internal(jointId.getPointer(), damping);
    }

    public static native void b2MotorJoint_SetAngularDampingRatio_internal(long jointId, float damping);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2MotorJoint_SetAngularDampingRatio(*(b2JointId*)jointId, (float)damping);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the spring angular damping ratio.
     */
    public static float b2MotorJoint_GetAngularDampingRatio(b2JointId jointId) {
        return b2MotorJoint_GetAngularDampingRatio_internal(jointId.getPointer());
    }

    public static native float b2MotorJoint_GetAngularDampingRatio_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2MotorJoint_GetAngularDampingRatio(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the maximum spring force in newtons.
     */
    public static void b2MotorJoint_SetMaxSpringForce(b2JointId jointId, float maxForce) {
        b2MotorJoint_SetMaxSpringForce_internal(jointId.getPointer(), maxForce);
    }

    public static native void b2MotorJoint_SetMaxSpringForce_internal(long jointId, float maxForce);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2MotorJoint_SetMaxSpringForce(*(b2JointId*)jointId, (float)maxForce);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the maximum spring force in newtons.
     */
    public static float b2MotorJoint_GetMaxSpringForce(b2JointId jointId) {
        return b2MotorJoint_GetMaxSpringForce_internal(jointId.getPointer());
    }

    public static native float b2MotorJoint_GetMaxSpringForce_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2MotorJoint_GetMaxSpringForce(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the maximum spring torque in newtons * meters
     */
    public static void b2MotorJoint_SetMaxSpringTorque(b2JointId jointId, float maxTorque) {
        b2MotorJoint_SetMaxSpringTorque_internal(jointId.getPointer(), maxTorque);
    }

    public static native void b2MotorJoint_SetMaxSpringTorque_internal(long jointId, float maxTorque);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2MotorJoint_SetMaxSpringTorque(*(b2JointId*)jointId, (float)maxTorque);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the maximum spring torque in newtons * meters
     */
    public static float b2MotorJoint_GetMaxSpringTorque(b2JointId jointId) {
        return b2MotorJoint_GetMaxSpringTorque_internal(jointId.getPointer());
    }

    public static native float b2MotorJoint_GetMaxSpringTorque_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2MotorJoint_GetMaxSpringTorque(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Create a mover joint
     * @see b2MoverJointDef for details
     */
    public static b2JointId b2CreateMoverJoint(b2WorldId worldId, b2MoverJointDef.b2MoverJointDefPointer def) {
        return new b2JointId(b2CreateMoverJoint_internal(worldId.getPointer(), def.getPointer(), 0), true);
    }

    /**
     * Create a mover joint
     * @see b2MoverJointDef for details
     */
    public static void b2CreateMoverJoint(b2WorldId worldId, b2MoverJointDef.b2MoverJointDefPointer def, b2JointId _retPar) {
        b2CreateMoverJoint_internal(worldId.getPointer(), def.getPointer(), _retPar.getPointer());
    }

    public static native long b2CreateMoverJoint_internal(long worldId, long def, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2JointId* _ret = (b2JointId*) (_retPar == 0 ? malloc(sizeof(b2JointId)) : (void*)_retPar);
    	*_ret = b2CreateMoverJoint(*(b2WorldId*)worldId, (const b2MoverJointDef *)def);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the desired relative linear velocity in meters per second
     */
    public static void b2MoverJoint_SetLinearVelocity(b2JointId jointId, b2Vec2 velocity) {
        b2MoverJoint_SetLinearVelocity_internal(jointId.getPointer(), velocity.getPointer());
    }

    public static native void b2MoverJoint_SetLinearVelocity_internal(long jointId, long velocity);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2MoverJoint_SetLinearVelocity(*(b2JointId*)jointId, *(b2Vec2*)velocity);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the desired relative linear velocity in meters per second
     */
    public static b2Vec2 b2MoverJoint_GetLinearVelocity(b2JointId jointId) {
        return new b2Vec2(b2MoverJoint_GetLinearVelocity_internal(jointId.getPointer(), 0), true);
    }

    /**
     * Get the desired relative linear velocity in meters per second
     */
    public static void b2MoverJoint_GetLinearVelocity(b2JointId jointId, b2Vec2 _retPar) {
        b2MoverJoint_GetLinearVelocity_internal(jointId.getPointer(), _retPar.getPointer());
    }

    public static native long b2MoverJoint_GetLinearVelocity_internal(long jointId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2MoverJoint_GetLinearVelocity(*(b2JointId*)jointId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the joint maximum force, usually in newtons
     */
    public static void b2MoverJoint_SetMaxVelocityForce(b2JointId jointId, b2Vec2 maxForce) {
        b2MoverJoint_SetMaxVelocityForce_internal(jointId.getPointer(), maxForce.getPointer());
    }

    public static native void b2MoverJoint_SetMaxVelocityForce_internal(long jointId, long maxForce);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2MoverJoint_SetMaxVelocityForce(*(b2JointId*)jointId, *(b2Vec2*)maxForce);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the joint maximum force, usually in newtons
     */
    public static b2Vec2 b2MoverJoint_GetMaxVelocityForce(b2JointId jointId) {
        return new b2Vec2(b2MoverJoint_GetMaxVelocityForce_internal(jointId.getPointer(), 0), true);
    }

    /**
     * Get the joint maximum force, usually in newtons
     */
    public static void b2MoverJoint_GetMaxVelocityForce(b2JointId jointId, b2Vec2 _retPar) {
        b2MoverJoint_GetMaxVelocityForce_internal(jointId.getPointer(), _retPar.getPointer());
    }

    public static native long b2MoverJoint_GetMaxVelocityForce_internal(long jointId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Vec2* _ret = (b2Vec2*) (_retPar == 0 ? malloc(sizeof(b2Vec2)) : (void*)_retPar);
    	*_ret = b2MoverJoint_GetMaxVelocityForce(*(b2JointId*)jointId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Create a pogo joint
     * @see b2PogoJointDef for details
     */
    public static b2JointId b2CreatePogoJoint(b2WorldId worldId, b2PogoJointDef.b2PogoJointDefPointer def) {
        return new b2JointId(b2CreatePogoJoint_internal(worldId.getPointer(), def.getPointer(), 0), true);
    }

    /**
     * Create a pogo joint
     * @see b2PogoJointDef for details
     */
    public static void b2CreatePogoJoint(b2WorldId worldId, b2PogoJointDef.b2PogoJointDefPointer def, b2JointId _retPar) {
        b2CreatePogoJoint_internal(worldId.getPointer(), def.getPointer(), _retPar.getPointer());
    }

    public static native long b2CreatePogoJoint_internal(long worldId, long def, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2JointId* _ret = (b2JointId*) (_retPar == 0 ? malloc(sizeof(b2JointId)) : (void*)_retPar);
    	*_ret = b2CreatePogoJoint(*(b2WorldId*)worldId, (const b2PogoJointDef *)def);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the rest length of a pogo joint
     * @param jointId The id for a pogo joint
     * @param length The new pogo joint length
     */
    public static void b2PogoJoint_SetRestLength(b2JointId jointId, float length) {
        b2PogoJoint_SetRestLength_internal(jointId.getPointer(), length);
    }

    public static native void b2PogoJoint_SetRestLength_internal(long jointId, float length);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2PogoJoint_SetRestLength(*(b2JointId*)jointId, (float)length);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the rest length of a pogo joint
     */
    public static float b2PogoJoint_GetRestLength(b2JointId jointId) {
        return b2PogoJoint_GetRestLength_internal(jointId.getPointer());
    }

    public static native float b2PogoJoint_GetRestLength_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2PogoJoint_GetRestLength(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the spring stiffness in Hertz
     */
    public static void b2PogoJoint_SetSpringHertz(b2JointId jointId, float hertz) {
        b2PogoJoint_SetSpringHertz_internal(jointId.getPointer(), hertz);
    }

    public static native void b2PogoJoint_SetSpringHertz_internal(long jointId, float hertz);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2PogoJoint_SetSpringHertz(*(b2JointId*)jointId, (float)hertz);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the spring Hertz
     */
    public static float b2PogoJoint_GetSpringHertz(b2JointId jointId) {
        return b2PogoJoint_GetSpringHertz_internal(jointId.getPointer());
    }

    public static native float b2PogoJoint_GetSpringHertz_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2PogoJoint_GetSpringHertz(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the spring damping ratio, non-dimensional
     */
    public static void b2PogoJoint_SetSpringDampingRatio(b2JointId jointId, float dampingRatio) {
        b2PogoJoint_SetSpringDampingRatio_internal(jointId.getPointer(), dampingRatio);
    }

    public static native void b2PogoJoint_SetSpringDampingRatio_internal(long jointId, float dampingRatio);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2PogoJoint_SetSpringDampingRatio(*(b2JointId*)jointId, (float)dampingRatio);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the spring damping ratio
     */
    public static float b2PogoJoint_GetSpringDampingRatio(b2JointId jointId) {
        return b2PogoJoint_GetSpringDampingRatio_internal(jointId.getPointer());
    }

    public static native float b2PogoJoint_GetSpringDampingRatio_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2PogoJoint_GetSpringDampingRatio(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the current length of the pogo.
     */
    public static float b2PogoJoint_GetCurrentLength(b2JointId jointId) {
        return b2PogoJoint_GetCurrentLength_internal(jointId.getPointer());
    }

    public static native float b2PogoJoint_GetCurrentLength_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2PogoJoint_GetCurrentLength(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the internal pogo velocity.
     */
    public static float b2PogoJoint_GetCurrentSpeed(b2JointId jointId) {
        return b2PogoJoint_GetCurrentSpeed_internal(jointId.getPointer());
    }

    public static native float b2PogoJoint_GetCurrentSpeed_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2PogoJoint_GetCurrentSpeed(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the internal pogo impulse.
     */
    public static float b2PogoJoint_GetImpulse(b2JointId jointId) {
        return b2PogoJoint_GetImpulse_internal(jointId.getPointer());
    }

    public static native float b2PogoJoint_GetImpulse_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2PogoJoint_GetImpulse(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Create a prismatic (slider) joint.
     * @see b2PrismaticJointDef for details
     */
    public static b2JointId b2CreatePrismaticJoint(b2WorldId worldId, b2PrismaticJointDef.b2PrismaticJointDefPointer def) {
        return new b2JointId(b2CreatePrismaticJoint_internal(worldId.getPointer(), def.getPointer(), 0), true);
    }

    /**
     * Create a prismatic (slider) joint.
     * @see b2PrismaticJointDef for details
     */
    public static void b2CreatePrismaticJoint(b2WorldId worldId, b2PrismaticJointDef.b2PrismaticJointDefPointer def, b2JointId _retPar) {
        b2CreatePrismaticJoint_internal(worldId.getPointer(), def.getPointer(), _retPar.getPointer());
    }

    public static native long b2CreatePrismaticJoint_internal(long worldId, long def, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2JointId* _ret = (b2JointId*) (_retPar == 0 ? malloc(sizeof(b2JointId)) : (void*)_retPar);
    	*_ret = b2CreatePrismaticJoint(*(b2WorldId*)worldId, (const b2PrismaticJointDef *)def);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Enable/disable the joint spring.
     */
    public static void b2PrismaticJoint_EnableSpring(b2JointId jointId, boolean enableSpring) {
        b2PrismaticJoint_EnableSpring_internal(jointId.getPointer(), enableSpring);
    }

    public static native void b2PrismaticJoint_EnableSpring_internal(long jointId, boolean enableSpring);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, enableSpring, 1, return);
    	b2PrismaticJoint_EnableSpring(*(b2JointId*)jointId, (bool)enableSpring);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Is the prismatic joint spring enabled or not?
     */
    public static boolean b2PrismaticJoint_IsSpringEnabled(b2JointId jointId) {
        return b2PrismaticJoint_IsSpringEnabled_internal(jointId.getPointer());
    }

    public static native boolean b2PrismaticJoint_IsSpringEnabled_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2PrismaticJoint_IsSpringEnabled(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the prismatic joint stiffness in Hertz. This should usually be less than a quarter of the
     * simulation rate. For example, if the simulation runs at 60Hz then the joint stiffness should be
     * 15Hz or less.
     */
    public static void b2PrismaticJoint_SetSpringHertz(b2JointId jointId, float hertz) {
        b2PrismaticJoint_SetSpringHertz_internal(jointId.getPointer(), hertz);
    }

    public static native void b2PrismaticJoint_SetSpringHertz_internal(long jointId, float hertz);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2PrismaticJoint_SetSpringHertz(*(b2JointId*)jointId, (float)hertz);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the prismatic joint stiffness in Hertz
     */
    public static float b2PrismaticJoint_GetSpringHertz(b2JointId jointId) {
        return b2PrismaticJoint_GetSpringHertz_internal(jointId.getPointer());
    }

    public static native float b2PrismaticJoint_GetSpringHertz_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2PrismaticJoint_GetSpringHertz(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the prismatic joint damping ratio (non-dimensional)
     */
    public static void b2PrismaticJoint_SetSpringDampingRatio(b2JointId jointId, float dampingRatio) {
        b2PrismaticJoint_SetSpringDampingRatio_internal(jointId.getPointer(), dampingRatio);
    }

    public static native void b2PrismaticJoint_SetSpringDampingRatio_internal(long jointId, float dampingRatio);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2PrismaticJoint_SetSpringDampingRatio(*(b2JointId*)jointId, (float)dampingRatio);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the prismatic spring damping ratio (non-dimensional)
     */
    public static float b2PrismaticJoint_GetSpringDampingRatio(b2JointId jointId) {
        return b2PrismaticJoint_GetSpringDampingRatio_internal(jointId.getPointer());
    }

    public static native float b2PrismaticJoint_GetSpringDampingRatio_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2PrismaticJoint_GetSpringDampingRatio(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the prismatic joint spring target translation, usually in meters
     */
    public static void b2PrismaticJoint_SetTargetTranslation(b2JointId jointId, float translation) {
        b2PrismaticJoint_SetTargetTranslation_internal(jointId.getPointer(), translation);
    }

    public static native void b2PrismaticJoint_SetTargetTranslation_internal(long jointId, float translation);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2PrismaticJoint_SetTargetTranslation(*(b2JointId*)jointId, (float)translation);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the prismatic joint spring target translation, usually in meters
     */
    public static float b2PrismaticJoint_GetTargetTranslation(b2JointId jointId) {
        return b2PrismaticJoint_GetTargetTranslation_internal(jointId.getPointer());
    }

    public static native float b2PrismaticJoint_GetTargetTranslation_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2PrismaticJoint_GetTargetTranslation(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Enable/disable a prismatic joint limit
     */
    public static void b2PrismaticJoint_EnableLimit(b2JointId jointId, boolean enableLimit) {
        b2PrismaticJoint_EnableLimit_internal(jointId.getPointer(), enableLimit);
    }

    public static native void b2PrismaticJoint_EnableLimit_internal(long jointId, boolean enableLimit);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, enableLimit, 1, return);
    	b2PrismaticJoint_EnableLimit(*(b2JointId*)jointId, (bool)enableLimit);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Is the prismatic joint limit enabled?
     */
    public static boolean b2PrismaticJoint_IsLimitEnabled(b2JointId jointId) {
        return b2PrismaticJoint_IsLimitEnabled_internal(jointId.getPointer());
    }

    public static native boolean b2PrismaticJoint_IsLimitEnabled_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2PrismaticJoint_IsLimitEnabled(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the prismatic joint lower limit
     */
    public static float b2PrismaticJoint_GetLowerLimit(b2JointId jointId) {
        return b2PrismaticJoint_GetLowerLimit_internal(jointId.getPointer());
    }

    public static native float b2PrismaticJoint_GetLowerLimit_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2PrismaticJoint_GetLowerLimit(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the prismatic joint upper limit
     */
    public static float b2PrismaticJoint_GetUpperLimit(b2JointId jointId) {
        return b2PrismaticJoint_GetUpperLimit_internal(jointId.getPointer());
    }

    public static native float b2PrismaticJoint_GetUpperLimit_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2PrismaticJoint_GetUpperLimit(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the prismatic joint limits
     */
    public static void b2PrismaticJoint_SetLimits(b2JointId jointId, float lower, float upper) {
        b2PrismaticJoint_SetLimits_internal(jointId.getPointer(), lower, upper);
    }

    public static native void b2PrismaticJoint_SetLimits_internal(long jointId, float lower, float upper);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2PrismaticJoint_SetLimits(*(b2JointId*)jointId, (float)lower, (float)upper);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Enable/disable a prismatic joint motor
     */
    public static void b2PrismaticJoint_EnableMotor(b2JointId jointId, boolean enableMotor) {
        b2PrismaticJoint_EnableMotor_internal(jointId.getPointer(), enableMotor);
    }

    public static native void b2PrismaticJoint_EnableMotor_internal(long jointId, boolean enableMotor);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, enableMotor, 1, return);
    	b2PrismaticJoint_EnableMotor(*(b2JointId*)jointId, (bool)enableMotor);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Is the prismatic joint motor enabled?
     */
    public static boolean b2PrismaticJoint_IsMotorEnabled(b2JointId jointId) {
        return b2PrismaticJoint_IsMotorEnabled_internal(jointId.getPointer());
    }

    public static native boolean b2PrismaticJoint_IsMotorEnabled_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2PrismaticJoint_IsMotorEnabled(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the prismatic joint motor speed, usually in meters per second
     */
    public static void b2PrismaticJoint_SetTargetMotorSpeed(b2JointId jointId, float motorSpeed) {
        b2PrismaticJoint_SetTargetMotorSpeed_internal(jointId.getPointer(), motorSpeed);
    }

    public static native void b2PrismaticJoint_SetTargetMotorSpeed_internal(long jointId, float motorSpeed);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2PrismaticJoint_SetTargetMotorSpeed(*(b2JointId*)jointId, (float)motorSpeed);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the prismatic joint motor speed, usually in meters per second
     */
    public static float b2PrismaticJoint_GetTargetMotorSpeed(b2JointId jointId) {
        return b2PrismaticJoint_GetTargetMotorSpeed_internal(jointId.getPointer());
    }

    public static native float b2PrismaticJoint_GetTargetMotorSpeed_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2PrismaticJoint_GetTargetMotorSpeed(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the prismatic joint maximum motor force, usually in newtons
     */
    public static void b2PrismaticJoint_SetMaxMotorForce(b2JointId jointId, float force) {
        b2PrismaticJoint_SetMaxMotorForce_internal(jointId.getPointer(), force);
    }

    public static native void b2PrismaticJoint_SetMaxMotorForce_internal(long jointId, float force);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2PrismaticJoint_SetMaxMotorForce(*(b2JointId*)jointId, (float)force);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the prismatic joint maximum motor force, usually in newtons
     */
    public static float b2PrismaticJoint_GetMaxMotorForce(b2JointId jointId) {
        return b2PrismaticJoint_GetMaxMotorForce_internal(jointId.getPointer());
    }

    public static native float b2PrismaticJoint_GetMaxMotorForce_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2PrismaticJoint_GetMaxMotorForce(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the current joint translation, usually in meters.
     */
    public static float b2PrismaticJoint_GetCurrentTranslation(b2JointId jointId) {
        return b2PrismaticJoint_GetCurrentTranslation_internal(jointId.getPointer());
    }

    public static native float b2PrismaticJoint_GetCurrentTranslation_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2PrismaticJoint_GetCurrentTranslation(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the current joint translation velocity, usually in meters per second.
     */
    public static float b2PrismaticJoint_GetCurrentSpeed(b2JointId jointId) {
        return b2PrismaticJoint_GetCurrentSpeed_internal(jointId.getPointer());
    }

    public static native float b2PrismaticJoint_GetCurrentSpeed_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2PrismaticJoint_GetCurrentSpeed(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the prismatic joint current motor force, usually in newtons
     */
    public static float b2PrismaticJoint_GetCurrentMotorForce(b2JointId jointId) {
        return b2PrismaticJoint_GetCurrentMotorForce_internal(jointId.getPointer());
    }

    public static native float b2PrismaticJoint_GetCurrentMotorForce_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2PrismaticJoint_GetCurrentMotorForce(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Create a revolute joint
     * @see b2RevoluteJointDef for details
     */
    public static b2JointId b2CreateRevoluteJoint(b2WorldId worldId, b2RevoluteJointDef.b2RevoluteJointDefPointer def) {
        return new b2JointId(b2CreateRevoluteJoint_internal(worldId.getPointer(), def.getPointer(), 0), true);
    }

    /**
     * Create a revolute joint
     * @see b2RevoluteJointDef for details
     */
    public static void b2CreateRevoluteJoint(b2WorldId worldId, b2RevoluteJointDef.b2RevoluteJointDefPointer def, b2JointId _retPar) {
        b2CreateRevoluteJoint_internal(worldId.getPointer(), def.getPointer(), _retPar.getPointer());
    }

    public static native long b2CreateRevoluteJoint_internal(long worldId, long def, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2JointId* _ret = (b2JointId*) (_retPar == 0 ? malloc(sizeof(b2JointId)) : (void*)_retPar);
    	*_ret = b2CreateRevoluteJoint(*(b2WorldId*)worldId, (const b2RevoluteJointDef *)def);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Enable/disable the revolute joint spring
     */
    public static void b2RevoluteJoint_EnableSpring(b2JointId jointId, boolean enableSpring) {
        b2RevoluteJoint_EnableSpring_internal(jointId.getPointer(), enableSpring);
    }

    public static native void b2RevoluteJoint_EnableSpring_internal(long jointId, boolean enableSpring);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, enableSpring, 1, return);
    	b2RevoluteJoint_EnableSpring(*(b2JointId*)jointId, (bool)enableSpring);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Is the revolute angular spring enabled?
     */
    public static boolean b2RevoluteJoint_IsSpringEnabled(b2JointId jointId) {
        return b2RevoluteJoint_IsSpringEnabled_internal(jointId.getPointer());
    }

    public static native boolean b2RevoluteJoint_IsSpringEnabled_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2RevoluteJoint_IsSpringEnabled(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the revolute joint spring stiffness in Hertz
     */
    public static void b2RevoluteJoint_SetSpringHertz(b2JointId jointId, float hertz) {
        b2RevoluteJoint_SetSpringHertz_internal(jointId.getPointer(), hertz);
    }

    public static native void b2RevoluteJoint_SetSpringHertz_internal(long jointId, float hertz);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2RevoluteJoint_SetSpringHertz(*(b2JointId*)jointId, (float)hertz);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the revolute joint spring stiffness in Hertz
     */
    public static float b2RevoluteJoint_GetSpringHertz(b2JointId jointId) {
        return b2RevoluteJoint_GetSpringHertz_internal(jointId.getPointer());
    }

    public static native float b2RevoluteJoint_GetSpringHertz_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2RevoluteJoint_GetSpringHertz(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the revolute joint spring damping ratio, non-dimensional
     */
    public static void b2RevoluteJoint_SetSpringDampingRatio(b2JointId jointId, float dampingRatio) {
        b2RevoluteJoint_SetSpringDampingRatio_internal(jointId.getPointer(), dampingRatio);
    }

    public static native void b2RevoluteJoint_SetSpringDampingRatio_internal(long jointId, float dampingRatio);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2RevoluteJoint_SetSpringDampingRatio(*(b2JointId*)jointId, (float)dampingRatio);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the revolute joint spring damping ratio, non-dimensional
     */
    public static float b2RevoluteJoint_GetSpringDampingRatio(b2JointId jointId) {
        return b2RevoluteJoint_GetSpringDampingRatio_internal(jointId.getPointer());
    }

    public static native float b2RevoluteJoint_GetSpringDampingRatio_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2RevoluteJoint_GetSpringDampingRatio(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the revolute joint spring target angle, radians
     */
    public static void b2RevoluteJoint_SetTargetAngle(b2JointId jointId, float angle) {
        b2RevoluteJoint_SetTargetAngle_internal(jointId.getPointer(), angle);
    }

    public static native void b2RevoluteJoint_SetTargetAngle_internal(long jointId, float angle);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2RevoluteJoint_SetTargetAngle(*(b2JointId*)jointId, (float)angle);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the revolute joint spring target angle, radians
     */
    public static float b2RevoluteJoint_GetTargetAngle(b2JointId jointId) {
        return b2RevoluteJoint_GetTargetAngle_internal(jointId.getPointer());
    }

    public static native float b2RevoluteJoint_GetTargetAngle_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2RevoluteJoint_GetTargetAngle(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Enable/disable the revolute joint limit
     */
    public static void b2RevoluteJoint_EnableLimit(b2JointId jointId, boolean enableLimit) {
        b2RevoluteJoint_EnableLimit_internal(jointId.getPointer(), enableLimit);
    }

    public static native void b2RevoluteJoint_EnableLimit_internal(long jointId, boolean enableLimit);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, enableLimit, 1, return);
    	b2RevoluteJoint_EnableLimit(*(b2JointId*)jointId, (bool)enableLimit);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Is the revolute joint limit enabled?
     */
    public static boolean b2RevoluteJoint_IsLimitEnabled(b2JointId jointId) {
        return b2RevoluteJoint_IsLimitEnabled_internal(jointId.getPointer());
    }

    public static native boolean b2RevoluteJoint_IsLimitEnabled_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2RevoluteJoint_IsLimitEnabled(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the revolute joint lower limit in radians
     */
    public static float b2RevoluteJoint_GetLowerLimit(b2JointId jointId) {
        return b2RevoluteJoint_GetLowerLimit_internal(jointId.getPointer());
    }

    public static native float b2RevoluteJoint_GetLowerLimit_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2RevoluteJoint_GetLowerLimit(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the revolute joint upper limit in radians
     */
    public static float b2RevoluteJoint_GetUpperLimit(b2JointId jointId) {
        return b2RevoluteJoint_GetUpperLimit_internal(jointId.getPointer());
    }

    public static native float b2RevoluteJoint_GetUpperLimit_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2RevoluteJoint_GetUpperLimit(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the revolute joint limits in radians. It is expected that lower <= upper and that -0.99 *
     * B2_PI <= lower && upper <= 0.99 * B2_PI.
     */
    public static void b2RevoluteJoint_SetLimits(b2JointId jointId, float lower, float upper) {
        b2RevoluteJoint_SetLimits_internal(jointId.getPointer(), lower, upper);
    }

    public static native void b2RevoluteJoint_SetLimits_internal(long jointId, float lower, float upper);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2RevoluteJoint_SetLimits(*(b2JointId*)jointId, (float)lower, (float)upper);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Enable/disable a revolute joint motor
     */
    public static void b2RevoluteJoint_EnableMotor(b2JointId jointId, boolean enableMotor) {
        b2RevoluteJoint_EnableMotor_internal(jointId.getPointer(), enableMotor);
    }

    public static native void b2RevoluteJoint_EnableMotor_internal(long jointId, boolean enableMotor);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, enableMotor, 1, return);
    	b2RevoluteJoint_EnableMotor(*(b2JointId*)jointId, (bool)enableMotor);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Is the revolute joint motor enabled?
     */
    public static boolean b2RevoluteJoint_IsMotorEnabled(b2JointId jointId) {
        return b2RevoluteJoint_IsMotorEnabled_internal(jointId.getPointer());
    }

    public static native boolean b2RevoluteJoint_IsMotorEnabled_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2RevoluteJoint_IsMotorEnabled(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the revolute joint motor speed in radians per second
     */
    public static void b2RevoluteJoint_SetTargetMotorSpeed(b2JointId jointId, float motorSpeed) {
        b2RevoluteJoint_SetTargetMotorSpeed_internal(jointId.getPointer(), motorSpeed);
    }

    public static native void b2RevoluteJoint_SetTargetMotorSpeed_internal(long jointId, float motorSpeed);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2RevoluteJoint_SetTargetMotorSpeed(*(b2JointId*)jointId, (float)motorSpeed);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the revolute joint motor speed in radians per second
     */
    public static float b2RevoluteJoint_GetTargetMotorSpeed(b2JointId jointId) {
        return b2RevoluteJoint_GetTargetMotorSpeed_internal(jointId.getPointer());
    }

    public static native float b2RevoluteJoint_GetTargetMotorSpeed_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2RevoluteJoint_GetTargetMotorSpeed(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the revolute joint maximum motor torque, usually in newton-meters
     */
    public static void b2RevoluteJoint_SetMaxMotorTorque(b2JointId jointId, float torque) {
        b2RevoluteJoint_SetMaxMotorTorque_internal(jointId.getPointer(), torque);
    }

    public static native void b2RevoluteJoint_SetMaxMotorTorque_internal(long jointId, float torque);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2RevoluteJoint_SetMaxMotorTorque(*(b2JointId*)jointId, (float)torque);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the revolute joint maximum motor torque, usually in newton-meters
     */
    public static float b2RevoluteJoint_GetMaxMotorTorque(b2JointId jointId) {
        return b2RevoluteJoint_GetMaxMotorTorque_internal(jointId.getPointer());
    }

    public static native float b2RevoluteJoint_GetMaxMotorTorque_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2RevoluteJoint_GetMaxMotorTorque(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the revolute joint current angle in radians. This is the relative rotation of the joint
     * frames.
     */
    public static float b2RevoluteJoint_GetCurrentAngle(b2JointId jointId) {
        return b2RevoluteJoint_GetCurrentAngle_internal(jointId.getPointer());
    }

    public static native float b2RevoluteJoint_GetCurrentAngle_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2RevoluteJoint_GetCurrentAngle(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the current revolute joint motor speed in radians per second
     */
    public static float b2RevoluteJoint_GetCurrentSpeed(b2JointId jointId) {
        return b2RevoluteJoint_GetCurrentSpeed_internal(jointId.getPointer());
    }

    public static native float b2RevoluteJoint_GetCurrentSpeed_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2RevoluteJoint_GetCurrentSpeed(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the revolute joint current motor torque, usually in newton-meters
     */
    public static float b2RevoluteJoint_GetCurrentMotorTorque(b2JointId jointId) {
        return b2RevoluteJoint_GetCurrentMotorTorque_internal(jointId.getPointer());
    }

    public static native float b2RevoluteJoint_GetCurrentMotorTorque_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2RevoluteJoint_GetCurrentMotorTorque(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Create a weld joint
     * @see b2WeldJointDef for details
     */
    public static b2JointId b2CreateWeldJoint(b2WorldId worldId, b2WeldJointDef.b2WeldJointDefPointer def) {
        return new b2JointId(b2CreateWeldJoint_internal(worldId.getPointer(), def.getPointer(), 0), true);
    }

    /**
     * Create a weld joint
     * @see b2WeldJointDef for details
     */
    public static void b2CreateWeldJoint(b2WorldId worldId, b2WeldJointDef.b2WeldJointDefPointer def, b2JointId _retPar) {
        b2CreateWeldJoint_internal(worldId.getPointer(), def.getPointer(), _retPar.getPointer());
    }

    public static native long b2CreateWeldJoint_internal(long worldId, long def, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2JointId* _ret = (b2JointId*) (_retPar == 0 ? malloc(sizeof(b2JointId)) : (void*)_retPar);
    	*_ret = b2CreateWeldJoint(*(b2WorldId*)worldId, (const b2WeldJointDef *)def);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the weld joint linear stiffness in Hertz. 0 is rigid.
     */
    public static void b2WeldJoint_SetLinearHertz(b2JointId jointId, float hertz) {
        b2WeldJoint_SetLinearHertz_internal(jointId.getPointer(), hertz);
    }

    public static native void b2WeldJoint_SetLinearHertz_internal(long jointId, float hertz);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2WeldJoint_SetLinearHertz(*(b2JointId*)jointId, (float)hertz);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the weld joint linear stiffness in Hertz
     */
    public static float b2WeldJoint_GetLinearHertz(b2JointId jointId) {
        return b2WeldJoint_GetLinearHertz_internal(jointId.getPointer());
    }

    public static native float b2WeldJoint_GetLinearHertz_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2WeldJoint_GetLinearHertz(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the weld joint linear damping ratio (non-dimensional)
     */
    public static void b2WeldJoint_SetLinearDampingRatio(b2JointId jointId, float dampingRatio) {
        b2WeldJoint_SetLinearDampingRatio_internal(jointId.getPointer(), dampingRatio);
    }

    public static native void b2WeldJoint_SetLinearDampingRatio_internal(long jointId, float dampingRatio);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2WeldJoint_SetLinearDampingRatio(*(b2JointId*)jointId, (float)dampingRatio);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the weld joint linear damping ratio (non-dimensional)
     */
    public static float b2WeldJoint_GetLinearDampingRatio(b2JointId jointId) {
        return b2WeldJoint_GetLinearDampingRatio_internal(jointId.getPointer());
    }

    public static native float b2WeldJoint_GetLinearDampingRatio_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2WeldJoint_GetLinearDampingRatio(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the weld joint angular stiffness in Hertz. 0 is rigid.
     */
    public static void b2WeldJoint_SetAngularHertz(b2JointId jointId, float hertz) {
        b2WeldJoint_SetAngularHertz_internal(jointId.getPointer(), hertz);
    }

    public static native void b2WeldJoint_SetAngularHertz_internal(long jointId, float hertz);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2WeldJoint_SetAngularHertz(*(b2JointId*)jointId, (float)hertz);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the weld joint angular stiffness in Hertz
     */
    public static float b2WeldJoint_GetAngularHertz(b2JointId jointId) {
        return b2WeldJoint_GetAngularHertz_internal(jointId.getPointer());
    }

    public static native float b2WeldJoint_GetAngularHertz_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2WeldJoint_GetAngularHertz(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set weld joint angular damping ratio, non-dimensional
     */
    public static void b2WeldJoint_SetAngularDampingRatio(b2JointId jointId, float dampingRatio) {
        b2WeldJoint_SetAngularDampingRatio_internal(jointId.getPointer(), dampingRatio);
    }

    public static native void b2WeldJoint_SetAngularDampingRatio_internal(long jointId, float dampingRatio);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2WeldJoint_SetAngularDampingRatio(*(b2JointId*)jointId, (float)dampingRatio);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the weld joint angular damping ratio, non-dimensional
     */
    public static float b2WeldJoint_GetAngularDampingRatio(b2JointId jointId) {
        return b2WeldJoint_GetAngularDampingRatio_internal(jointId.getPointer());
    }

    public static native float b2WeldJoint_GetAngularDampingRatio_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2WeldJoint_GetAngularDampingRatio(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Create a wheel joint
     * @see b2WheelJointDef for details
     */
    public static b2JointId b2CreateWheelJoint(b2WorldId worldId, b2WheelJointDef.b2WheelJointDefPointer def) {
        return new b2JointId(b2CreateWheelJoint_internal(worldId.getPointer(), def.getPointer(), 0), true);
    }

    /**
     * Create a wheel joint
     * @see b2WheelJointDef for details
     */
    public static void b2CreateWheelJoint(b2WorldId worldId, b2WheelJointDef.b2WheelJointDefPointer def, b2JointId _retPar) {
        b2CreateWheelJoint_internal(worldId.getPointer(), def.getPointer(), _retPar.getPointer());
    }

    public static native long b2CreateWheelJoint_internal(long worldId, long def, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2JointId* _ret = (b2JointId*) (_retPar == 0 ? malloc(sizeof(b2JointId)) : (void*)_retPar);
    	*_ret = b2CreateWheelJoint(*(b2WorldId*)worldId, (const b2WheelJointDef *)def);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Enable/disable the wheel joint spring
     */
    public static void b2WheelJoint_EnableSpring(b2JointId jointId, boolean enableSpring) {
        b2WheelJoint_EnableSpring_internal(jointId.getPointer(), enableSpring);
    }

    public static native void b2WheelJoint_EnableSpring_internal(long jointId, boolean enableSpring);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, enableSpring, 1, return);
    	b2WheelJoint_EnableSpring(*(b2JointId*)jointId, (bool)enableSpring);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Is the wheel joint spring enabled?
     */
    public static boolean b2WheelJoint_IsSpringEnabled(b2JointId jointId) {
        return b2WheelJoint_IsSpringEnabled_internal(jointId.getPointer());
    }

    public static native boolean b2WheelJoint_IsSpringEnabled_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2WheelJoint_IsSpringEnabled(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the wheel joint stiffness in Hertz
     */
    public static void b2WheelJoint_SetSpringHertz(b2JointId jointId, float hertz) {
        b2WheelJoint_SetSpringHertz_internal(jointId.getPointer(), hertz);
    }

    public static native void b2WheelJoint_SetSpringHertz_internal(long jointId, float hertz);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2WheelJoint_SetSpringHertz(*(b2JointId*)jointId, (float)hertz);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the wheel joint stiffness in Hertz
     */
    public static float b2WheelJoint_GetSpringHertz(b2JointId jointId) {
        return b2WheelJoint_GetSpringHertz_internal(jointId.getPointer());
    }

    public static native float b2WheelJoint_GetSpringHertz_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2WheelJoint_GetSpringHertz(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the wheel joint damping ratio, non-dimensional
     */
    public static void b2WheelJoint_SetSpringDampingRatio(b2JointId jointId, float dampingRatio) {
        b2WheelJoint_SetSpringDampingRatio_internal(jointId.getPointer(), dampingRatio);
    }

    public static native void b2WheelJoint_SetSpringDampingRatio_internal(long jointId, float dampingRatio);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2WheelJoint_SetSpringDampingRatio(*(b2JointId*)jointId, (float)dampingRatio);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the wheel joint damping ratio, non-dimensional
     */
    public static float b2WheelJoint_GetSpringDampingRatio(b2JointId jointId) {
        return b2WheelJoint_GetSpringDampingRatio_internal(jointId.getPointer());
    }

    public static native float b2WheelJoint_GetSpringDampingRatio_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2WheelJoint_GetSpringDampingRatio(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Enable/disable the wheel joint limit
     */
    public static void b2WheelJoint_EnableLimit(b2JointId jointId, boolean enableLimit) {
        b2WheelJoint_EnableLimit_internal(jointId.getPointer(), enableLimit);
    }

    public static native void b2WheelJoint_EnableLimit_internal(long jointId, boolean enableLimit);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, enableLimit, 1, return);
    	b2WheelJoint_EnableLimit(*(b2JointId*)jointId, (bool)enableLimit);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Is the wheel joint limit enabled?
     */
    public static boolean b2WheelJoint_IsLimitEnabled(b2JointId jointId) {
        return b2WheelJoint_IsLimitEnabled_internal(jointId.getPointer());
    }

    public static native boolean b2WheelJoint_IsLimitEnabled_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2WheelJoint_IsLimitEnabled(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the wheel joint lower limit
     */
    public static float b2WheelJoint_GetLowerLimit(b2JointId jointId) {
        return b2WheelJoint_GetLowerLimit_internal(jointId.getPointer());
    }

    public static native float b2WheelJoint_GetLowerLimit_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2WheelJoint_GetLowerLimit(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the wheel joint upper limit
     */
    public static float b2WheelJoint_GetUpperLimit(b2JointId jointId) {
        return b2WheelJoint_GetUpperLimit_internal(jointId.getPointer());
    }

    public static native float b2WheelJoint_GetUpperLimit_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2WheelJoint_GetUpperLimit(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the wheel joint limits
     */
    public static void b2WheelJoint_SetLimits(b2JointId jointId, float lower, float upper) {
        b2WheelJoint_SetLimits_internal(jointId.getPointer(), lower, upper);
    }

    public static native void b2WheelJoint_SetLimits_internal(long jointId, float lower, float upper);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2WheelJoint_SetLimits(*(b2JointId*)jointId, (float)lower, (float)upper);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Enable/disable the wheel joint motor
     */
    public static void b2WheelJoint_EnableMotor(b2JointId jointId, boolean enableMotor) {
        b2WheelJoint_EnableMotor_internal(jointId.getPointer(), enableMotor);
    }

    public static native void b2WheelJoint_EnableMotor_internal(long jointId, boolean enableMotor);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, bool, enableMotor, 1, return);
    	b2WheelJoint_EnableMotor(*(b2JointId*)jointId, (bool)enableMotor);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Is the wheel joint motor enabled?
     */
    public static boolean b2WheelJoint_IsMotorEnabled(b2JointId jointId) {
        return b2WheelJoint_IsMotorEnabled_internal(jointId.getPointer());
    }

    public static native boolean b2WheelJoint_IsMotorEnabled_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2WheelJoint_IsMotorEnabled(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the wheel joint motor speed in radians per second
     */
    public static void b2WheelJoint_SetTargetMotorSpeed(b2JointId jointId, float motorSpeed) {
        b2WheelJoint_SetTargetMotorSpeed_internal(jointId.getPointer(), motorSpeed);
    }

    public static native void b2WheelJoint_SetTargetMotorSpeed_internal(long jointId, float motorSpeed);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2WheelJoint_SetTargetMotorSpeed(*(b2JointId*)jointId, (float)motorSpeed);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the wheel joint motor speed in radians per second
     */
    public static float b2WheelJoint_GetTargetMotorSpeed(b2JointId jointId) {
        return b2WheelJoint_GetTargetMotorSpeed_internal(jointId.getPointer());
    }

    public static native float b2WheelJoint_GetTargetMotorSpeed_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2WheelJoint_GetTargetMotorSpeed(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Set the wheel joint maximum motor torque, usually in newton-meters
     */
    public static void b2WheelJoint_SetMaxMotorTorque(b2JointId jointId, float torque) {
        b2WheelJoint_SetMaxMotorTorque_internal(jointId.getPointer(), torque);
    }

    public static native void b2WheelJoint_SetMaxMotorTorque_internal(long jointId, float torque);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2WheelJoint_SetMaxMotorTorque(*(b2JointId*)jointId, (float)torque);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the wheel joint maximum motor torque, usually in newton-meters
     */
    public static float b2WheelJoint_GetMaxMotorTorque(b2JointId jointId) {
        return b2WheelJoint_GetMaxMotorTorque_internal(jointId.getPointer());
    }

    public static native float b2WheelJoint_GetMaxMotorTorque_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2WheelJoint_GetMaxMotorTorque(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the wheel joint current motor torque, usually in newton-meters
     */
    public static float b2WheelJoint_GetCurrentMotorTorque(b2JointId jointId) {
        return b2WheelJoint_GetCurrentMotorTorque_internal(jointId.getPointer());
    }

    public static native float b2WheelJoint_GetCurrentMotorTorque_internal(long jointId);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jfloat)b2WheelJoint_GetCurrentMotorTorque(*(b2JointId*)jointId);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Contact identifier validation. Provides validation for up to 2^32 allocations.
     */
    public static boolean b2Contact_IsValid(b2ContactId id) {
        return b2Contact_IsValid_internal(id.getPointer());
    }

    public static native boolean b2Contact_IsValid_internal(long id);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2Contact_IsValid(*(b2ContactId*)id);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the data for a contact. The manifold may have no points if the contact is not touching.
     */
    public static b2ContactData b2Contact_GetData(b2ContactId contactId) {
        return new b2ContactData(b2Contact_GetData_internal(contactId.getPointer(), 0), true);
    }

    /**
     * Get the data for a contact. The manifold may have no points if the contact is not touching.
     */
    public static void b2Contact_GetData(b2ContactId contactId, b2ContactData _retPar) {
        b2Contact_GetData_internal(contactId.getPointer(), _retPar.getPointer());
    }

    public static native long b2Contact_GetData_internal(long contactId, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2ContactData* _ret = (b2ContactData*) (_retPar == 0 ? malloc(sizeof(b2ContactData)) : (void*)_retPar);
    	*_ret = b2Contact_GetData(*(b2ContactId*)contactId);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Replay a recording by re-running the engine and asserting recorded ids and state match.
     * @param data Recorded bytes.
     * @param size Number of recorded bytes
     * @param workerCount Worker count to use for replay. 0 uses the serial single-worker fallback.
     * @return true if replay completed without divergence, false on any mismatch
     */
    public static boolean b2ValidateRecording(VoidPointer data, int size, int workerCount) {
        return b2ValidateRecording_internal(data.getPointer(), size, workerCount);
    }

    public static native boolean b2ValidateRecording_internal(long data, int size, int workerCount);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, workerCount, 2, return 0);
    	CHECK_AND_THROW_C_TYPE(env, int, size, 1, return 0);
    	return (jboolean)b2ValidateRecording((const void *)data, (int)size, (int)workerCount);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Open a recording for incremental playback and replay up to the first step. The player copies the
     * bytes, so you may free or destroy the source buffer immediately after this call.
     * @param data Recorded bytes
     * @param size Number of recorded bytes
     * @param workerCount Worker count for the replay world. 0 uses the serial single-worker fallback.
     * @return A player handle, or NULL if the recording is malformed
     */
    public static b2Replay.b2ReplayPointer b2CreateReplay(VoidPointer data, int size, int workerCount) {
        return new b2Replay.b2ReplayPointer(b2CreateReplay_internal(data.getPointer(), size, workerCount), false);
    }

    /**
     * Open a recording for incremental playback and replay up to the first step. The player copies the
     * bytes, so you may free or destroy the source buffer immediately after this call.
     * @param data Recorded bytes
     * @param size Number of recorded bytes
     * @param workerCount Worker count for the replay world. 0 uses the serial single-worker fallback.
     * @return A player handle, or NULL if the recording is malformed
     */
    public static void b2CreateReplay(VoidPointer data, int size, int workerCount, b2Replay.b2ReplayPointer _retPar) {
        _retPar.setPointer(b2CreateReplay_internal(data.getPointer(), size, workerCount));
    }

    public static native long b2CreateReplay_internal(long data, int size, int workerCount);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, workerCount, 2, return 0);
    	CHECK_AND_THROW_C_TYPE(env, int, size, 1, return 0);
    	return (jlong)b2CreateReplay((const void *)data, (int)size, (int)workerCount);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Close a player and free its replay world and file buffer.
     */
    public static void b2DestroyReplay(b2Replay.b2ReplayPointer player) {
        b2DestroyReplay_internal(player.getPointer());
    }

    public static native void b2DestroyReplay_internal(long player);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2DestroyReplay((b2Replay *)player);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Advance the replay by one recorded step.
     * @return true if a step executed, false once the end of the recording is reached
     */
    public static boolean b2Replay_StepFrame(b2Replay.b2ReplayPointer player) {
        return b2Replay_StepFrame_internal(player.getPointer());
    }

    public static native boolean b2Replay_StepFrame_internal(long player);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2Replay_StepFrame((b2Replay *)player);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the id of the replayed world.
     */
    public static b2WorldId b2Replay_GetWorldId(b2Replay.b2ReplayPointer player) {
        return new b2WorldId(b2Replay_GetWorldId_internal(player.getPointer(), 0), true);
    }

    /**
     * Get the id of the replayed world.
     */
    public static void b2Replay_GetWorldId(b2Replay.b2ReplayPointer player, b2WorldId _retPar) {
        b2Replay_GetWorldId_internal(player.getPointer(), _retPar.getPointer());
    }

    public static native long b2Replay_GetWorldId_internal(long player, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2WorldId* _ret = (b2WorldId*) (_retPar == 0 ? malloc(sizeof(b2WorldId)) : (void*)_retPar);
    	*_ret = b2Replay_GetWorldId((const b2Replay *)player);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Rewind the player to the first step, recreating the replay world from the file.
     */
    public static void b2Replay_Restart(b2Replay.b2ReplayPointer player) {
        b2Replay_Restart_internal(player.getPointer());
    }

    public static native void b2Replay_Restart_internal(long player);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2Replay_Restart((b2Replay *)player);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Seek to a recorded step. Seeking backward rewinds and re-runs from the nearest keyframe. Clamps
     * to the recording bounds.
     */
    public static void b2Replay_SeekFrame(b2Replay.b2ReplayPointer player, int targetFrame) {
        b2Replay_SeekFrame_internal(player.getPointer(), targetFrame);
    }

    public static native void b2Replay_SeekFrame_internal(long player, int targetFrame);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, targetFrame, 1, return);
    	b2Replay_SeekFrame((b2Replay *)player, (int)targetFrame);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the number of steps replayed so far.
     */
    public static int b2Replay_GetFrame(b2Replay.b2ReplayPointer player) {
        return b2Replay_GetFrame_internal(player.getPointer());
    }

    public static native int b2Replay_GetFrame_internal(long player);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jint)b2Replay_GetFrame((const b2Replay *)player);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get static metadata for the recording (frame count, recorded tuning, time).
     */
    public static b2ReplayInfo b2Replay_GetInfo(b2Replay.b2ReplayPointer player) {
        return new b2ReplayInfo(b2Replay_GetInfo_internal(player.getPointer(), 0), true);
    }

    /**
     * Get static metadata for the recording (frame count, recorded tuning, time).
     */
    public static void b2Replay_GetInfo(b2Replay.b2ReplayPointer player, b2ReplayInfo _retPar) {
        b2Replay_GetInfo_internal(player.getPointer(), _retPar.getPointer());
    }

    public static native long b2Replay_GetInfo_internal(long player, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	b2ReplayInfo* _ret = (b2ReplayInfo*) (_retPar == 0 ? malloc(sizeof(b2ReplayInfo)) : (void*)_retPar);
    	*_ret = b2Replay_GetInfo((const b2Replay *)player);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Returns true once the end of the recording has been reached.
     */
    public static boolean b2Replay_IsAtEnd(b2Replay.b2ReplayPointer player) {
        return b2Replay_IsAtEnd_internal(player.getPointer());
    }

    public static native boolean b2Replay_IsAtEnd_internal(long player);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2Replay_IsAtEnd((const b2Replay *)player);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Returns true if a recorded state hash failed to reproduce, meaning replay diverged.
     */
    public static boolean b2Replay_HasDiverged(b2Replay.b2ReplayPointer player) {
        return b2Replay_HasDiverged_internal(player.getPointer());
    }

    public static native boolean b2Replay_HasDiverged_internal(long player);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jboolean)b2Replay_HasDiverged((const b2Replay *)player);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the first step at which replay diverged, or -1 if it has not diverged.
     */
    public static int b2Replay_GetDivergeFrame(b2Replay.b2ReplayPointer player) {
        return b2Replay_GetDivergeFrame_internal(player.getPointer());
    }

    public static native int b2Replay_GetDivergeFrame_internal(long player);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jint)b2Replay_GetDivergeFrame((const b2Replay *)player);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Tune the keyframe ring used to speed up backward seeking. A keyframe is a periodic snapshot the
     * player restores from instead of replaying from the start, trading memory for seek speed.
     * @param player the recording player
     * @param budgetBytes Memory cap for the kept snapshots. The spacing widens to stay under it.
     * @param minIntervalFrames Finest spacing between keyframes, in frames.
     */
    public static void b2Replay_SetKeyframePolicy(b2Replay.b2ReplayPointer player, long budgetBytes, int minIntervalFrames) {
        b2Replay_SetKeyframePolicy_internal(player.getPointer(), budgetBytes, minIntervalFrames);
    }

    public static native void b2Replay_SetKeyframePolicy_internal(long player, long budgetBytes, int minIntervalFrames);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, minIntervalFrames, 2, return);
    	CHECK_AND_THROW_C_TYPE(env, size_t, budgetBytes, 1, return);
    	b2Replay_SetKeyframePolicy((b2Replay *)player, (size_t)budgetBytes, (int)minIntervalFrames);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the keyframe memory budget in bytes.
     */
    public static long b2Replay_GetKeyframeBudget(b2Replay.b2ReplayPointer player) {
        return b2Replay_GetKeyframeBudget_internal(player.getPointer());
    }

    public static native long b2Replay_GetKeyframeBudget_internal(long player);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jlong)b2Replay_GetKeyframeBudget((const b2Replay *)player);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the finest keyframe spacing in frames.
     */
    public static int b2Replay_GetKeyframeMinInterval(b2Replay.b2ReplayPointer player) {
        return b2Replay_GetKeyframeMinInterval_internal(player.getPointer());
    }

    public static native int b2Replay_GetKeyframeMinInterval_internal(long player);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jint)b2Replay_GetKeyframeMinInterval((const b2Replay *)player);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the current keyframe spacing in frames. Starts at the min interval and doubles as the ring
     * evicts to stay under budget, so it reflects the effective backward-seek granularity right now.
     */
    public static int b2Replay_GetKeyframeInterval(b2Replay.b2ReplayPointer player) {
        return b2Replay_GetKeyframeInterval_internal(player.getPointer());
    }

    public static native int b2Replay_GetKeyframeInterval_internal(long player);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jint)b2Replay_GetKeyframeInterval((const b2Replay *)player);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the memory currently held by keyframe snapshots, in bytes.
     */
    public static long b2Replay_GetKeyframeBytes(b2Replay.b2ReplayPointer player) {
        return b2Replay_GetKeyframeBytes_internal(player.getPointer());
    }

    public static native long b2Replay_GetKeyframeBytes_internal(long player);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jlong)b2Replay_GetKeyframeBytes((const b2Replay *)player);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Draw spatial queries recorded during the most recently replayed frame. Call after b2World_Draw
     * so queries are layered on top of the world.
     * @param player A valid player handle
     * @param draw Debug draw callbacks. NULL draw function pointers are skipped.
     * @param queryIndex Index into the frame's queries to draw, or -1 to draw all of them.
     */
    public static void b2Replay_DrawFrameQueries(b2Replay.b2ReplayPointer player, b2DebugDraw.b2DebugDrawPointer draw, int queryIndex) {
        b2Replay_DrawFrameQueries_internal(player.getPointer(), draw.getPointer(), queryIndex);
    }

    public static native void b2Replay_DrawFrameQueries_internal(long player, long draw, int queryIndex);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, queryIndex, 2, return);
    	b2Replay_DrawFrameQueries((b2Replay *)player, (b2DebugDraw *)draw, (int)queryIndex);
    	HANDLE_JAVA_EXCEPTION_END()
    */

    /**
     * Get the number of spatial queries recorded for the most recently replayed frame.
     */
    public static int b2Replay_GetFrameQueryCount(b2Replay.b2ReplayPointer player) {
        return b2Replay_GetFrameQueryCount_internal(player.getPointer());
    }

    public static native int b2Replay_GetFrameQueryCount_internal(long player);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jint)b2Replay_GetFrameQueryCount((const b2Replay *)player);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get a recorded query from the most recently replayed frame by index.
     */
    public static b2ReplayQueryInfo b2Replay_GetFrameQuery(b2Replay.b2ReplayPointer player, int index) {
        return new b2ReplayQueryInfo(b2Replay_GetFrameQuery_internal(player.getPointer(), index, 0), true);
    }

    /**
     * Get a recorded query from the most recently replayed frame by index.
     */
    public static void b2Replay_GetFrameQuery(b2Replay.b2ReplayPointer player, int index, b2ReplayQueryInfo _retPar) {
        b2Replay_GetFrameQuery_internal(player.getPointer(), index, _retPar.getPointer());
    }

    public static native long b2Replay_GetFrameQuery_internal(long player, int index, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, index, 1, return 0);
    	b2ReplayQueryInfo* _ret = (b2ReplayQueryInfo*) (_retPar == 0 ? malloc(sizeof(b2ReplayQueryInfo)) : (void*)_retPar);
    	*_ret = b2Replay_GetFrameQuery((const b2Replay *)player, (int)index);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get one result of a recorded query from the most recently replayed frame.
     */
    public static b2ReplayQueryHit b2Replay_GetFrameQueryHit(b2Replay.b2ReplayPointer player, int queryIndex, int hitIndex) {
        return new b2ReplayQueryHit(b2Replay_GetFrameQueryHit_internal(player.getPointer(), queryIndex, hitIndex, 0), true);
    }

    /**
     * Get one result of a recorded query from the most recently replayed frame.
     */
    public static void b2Replay_GetFrameQueryHit(b2Replay.b2ReplayPointer player, int queryIndex, int hitIndex, b2ReplayQueryHit _retPar) {
        b2Replay_GetFrameQueryHit_internal(player.getPointer(), queryIndex, hitIndex, _retPar.getPointer());
    }

    public static native long b2Replay_GetFrameQueryHit_internal(long player, int queryIndex, int hitIndex, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, hitIndex, 2, return 0);
    	CHECK_AND_THROW_C_TYPE(env, int, queryIndex, 1, return 0);
    	b2ReplayQueryHit* _ret = (b2ReplayQueryHit*) (_retPar == 0 ? malloc(sizeof(b2ReplayQueryHit)) : (void*)_retPar);
    	*_ret = b2Replay_GetFrameQueryHit((const b2Replay *)player, (int)queryIndex, (int)hitIndex);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get the number of body slots tracked for the outliner. This is the creation-order span and
     * includes holes for destroyed bodies, so it only grows as the replay advances.
     */
    public static int b2Replay_GetBodyCount(b2Replay.b2ReplayPointer player) {
        return b2Replay_GetBodyCount_internal(player.getPointer());
    }

    public static native int b2Replay_GetBodyCount_internal(long player);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	return (jint)b2Replay_GetBodyCount((const b2Replay *)player);
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    /**
     * Get a tracked body by creation ordinal. Returns b2_nullBodyId for a destroyed slot, an ordinal
     * not yet reached at the current frame, or an out-of-range index. Validate with b2Body_IsValid.
     */
    public static b2BodyId b2Replay_GetBodyId(b2Replay.b2ReplayPointer player, int index) {
        return new b2BodyId(b2Replay_GetBodyId_internal(player.getPointer(), index, 0), true);
    }

    /**
     * Get a tracked body by creation ordinal. Returns b2_nullBodyId for a destroyed slot, an ordinal
     * not yet reached at the current frame, or an out-of-range index. Validate with b2Body_IsValid.
     */
    public static void b2Replay_GetBodyId(b2Replay.b2ReplayPointer player, int index, b2BodyId _retPar) {
        b2Replay_GetBodyId_internal(player.getPointer(), index, _retPar.getPointer());
    }

    public static native long b2Replay_GetBodyId_internal(long player, int index, long _retPar);/*
    	HANDLE_JAVA_EXCEPTION_START()
    	CHECK_AND_THROW_C_TYPE(env, int, index, 1, return 0);
    	b2BodyId* _ret = (b2BodyId*) (_retPar == 0 ? malloc(sizeof(b2BodyId)) : (void*)_retPar);
    	*_ret = b2Replay_GetBodyId((const b2Replay *)player, (int)index);
    	return (jlong)_ret;
    	HANDLE_JAVA_EXCEPTION_END()
    	return 0;
    */

    public interface b2TreeQueryCallbackFcn extends Closure, b2TreeQueryCallbackFcn_Internal {

        /**
         * This function receives proxies found in the AABB query.
         * @return true if the query should continue
         */
        boolean b2TreeQueryCallbackFcn_call(int proxyId, long userData, VoidPointer context);
    }

    public interface b2PreContinuousCallbackFcn extends Closure, b2PreContinuousCallbackFcn_Internal {

        /**
         * Prototype for a pre-continuous callback. This is called when a time of impact event is computed
         * in continuous collision. This function can be used to skip the event. Unlike the pre-solve
         * callback, this only supplies the point and normal. At this stage of the solver the manifold may
         * not exist or may be stale. Notes:
         * - this function must be thread-safe
         * - this is only called if the shape has enabled pre-solve events
         * - this is called only for awake dynamic bodies
         * - this is not called for sensors Return false if you want to disable the time of impact event.
         * @warning Do not attempt to modify the world inside this callback
         * @ingroup world
         */
        boolean b2PreContinuousCallbackFcn_call(b2ShapeId shapeIdA, b2ShapeId shapeIdB, b2Vec2 point, b2Vec2 normal, VoidPointer context);
    }

    public interface b2RestitutionCallbackFcn extends Closure, b2RestitutionCallbackFcn_Internal {

        /**
         * Optional restitution mixing callback. This intentionally provides no context objects because
         * this is called from a worker thread.
         * @warning This function should not attempt to modify Box2D state or user application state.
         * @ingroup world
         */
        float b2RestitutionCallbackFcn_call(float restitutionA, long userMaterialIdA, float restitutionB, long userMaterialIdB);
    }

    public interface b2AllocCallbackFcn extends Closure, b2AllocCallbackFcn_Internal {

        /**
         * Prototype for user allocation function
         * @param size the allocation size in bytes
         * @param alignment the required alignment, guaranteed to be a power of 2
         */
        VoidPointer b2AllocCallbackFcn_call(long size, int alignment);
    }

    public interface b2FrictionCallbackFcn extends Closure, b2FrictionCallbackFcn_Internal {

        /**
         * Optional friction mixing callback. This intentionally provides no context objects because this
         * is called from a worker thread.
         * @warning This function should not attempt to modify Box2D state or user application state.
         * @ingroup world
         */
        float b2FrictionCallbackFcn_call(float frictionA, long userMaterialIdA, float frictionB, long userMaterialIdB);
    }

    public interface b2FinishTaskCallbackFcn extends Closure, b2FinishTaskCallbackFcn_Internal {

        /**
         * Function to finish a task
         */
        void b2FinishTaskCallbackFcn_call(VoidPointer userTask, VoidPointer userContext);
    }

    public interface b2AssertCallbackFcn extends Closure, b2AssertCallbackFcn_Internal {

        /**
         * Prototype for the user assert callback. Return 0 to skip the debugger break.
         */
        int b2AssertCallbackFcn_call(BytePointer condition, BytePointer fileName, int lineNumber);
    }

    public interface b2LogCallbackFcn extends Closure, b2LogCallbackFcn_Internal {

        /**
         * Prototype for user log callback. Used to log warnings.
         */
        void b2LogCallbackFcn_call(BytePointer message);
    }

    public interface b2TaskCallbackFcn extends Closure, b2TaskCallbackFcn_Internal {

        /**
         * Task interface This is the prototype for a Box2D task. Your task system is expected to run this
         * callback on a worker thread, exactly once per enqueue, passing back the same taskContext pointer
         * supplied to b2EnqueueTaskCallbackFcn.
         * @ingroup world
         */
        void b2TaskCallbackFcn_call(VoidPointer taskContext);
    }

    public interface b2TreeBoxCastCallbackFcn extends Closure, b2TreeBoxCastCallbackFcn_Internal {

        /**
         * This function receives clipped AABB cast input for a proxy. The function returns the new cast
         * fraction.
         * - return a value of 0 to terminate the cast
         * - return a value less than input->maxFraction to clip the cast
         * - return a value of input->maxFraction to continue the cast without clipping
         */
        float b2TreeBoxCastCallbackFcn_call(b2BoxCastInput.b2BoxCastInputPointer input, int proxyId, long userData, VoidPointer context);
    }

    public interface b2PlaneResultCallbackFcn extends Closure, b2PlaneResultCallbackFcn_Internal {

        /**
         * Used to collect collision planes for character movers. Return true to continue gathering planes.
         * @ingroup character
         */
        boolean b2PlaneResultCallbackFcn_call(b2ShapeId shapeId, b2PlaneResult.b2PlaneResultPointer plane, VoidPointer context);
    }

    public interface b2PreSolveCallbackFcn extends Closure, b2PreSolveCallbackFcn_Internal {

        /**
         * Prototype for a pre-solve callback. This is called after a contact manifold is updated. This
         * allows you to inspect a manifold before it goes to the solver. If you are careful, you can
         * modify the manifold (e.g. modify the normal). You can set the manifold point count to zero to
         * disable collision. Notes:
         * - this function must be thread-safe
         * - this is only called if the shape has enabled pre-solve events
         * - this is called only for awake dynamic bodies
         * - this is not called for sensors
         * - the supplied manifold impulses are not reliable
         * @warning Do not attempt to modify the world inside this callback
         * @ingroup world
         */
        void b2PreSolveCallbackFcn_call(b2ShapeId shapeIdA, b2ShapeId shapeIdB, b2Manifold.b2ManifoldPointer manifold, VoidPointer context);
    }

    public interface b2FreeCallbackFcn extends Closure, b2FreeCallbackFcn_Internal {

        /**
         * Prototype for user free function
         * @param mem the memory previously allocated through `b2AllocCallbackFcn`
         * @param size the allocation size in bytes
         */
        void b2FreeCallbackFcn_call(VoidPointer mem, long size);
    }

    public interface b2EnqueueTaskCallbackFcn extends Closure, b2EnqueueTaskCallbackFcn_Internal {

        /**
         * Function to spawn tasks
         */
        VoidPointer b2EnqueueTaskCallbackFcn_call(ClosureObject<b2TaskCallbackFcn> task, VoidPointer taskContext, VoidPointer userContext);
    }

    public interface b2CustomFilterCallbackFcn extends Closure, b2CustomFilterCallbackFcn_Internal {

        /**
         * Prototype for a contact filter callback. This is called when a contact pair is considered for
         * collision. This allows you to perform custom logic to prevent collision between shapes. This is
         * only called if one of the two shapes has custom filtering enabled. Notes:
         * - this function must be thread-safe
         * - this is only called if one of the two shapes has enabled custom filtering
         * - this may be called for awake dynamic bodies and sensors Return false if you want to disable
         *   the collision
         * @see b2ShapeDef
         * @warning Do not attempt to modify the world inside this callback
         * @ingroup world
         */
        boolean b2CustomFilterCallbackFcn_call(b2ShapeId shapeIdA, b2ShapeId shapeIdB, VoidPointer context);
    }

    public interface b2TreeRayCastCallbackFcn extends Closure, b2TreeRayCastCallbackFcn_Internal {

        /**
         * This function receives clipped ray cast input for a proxy. The function returns the new ray
         * fraction.
         * - return a value of 0 to terminate the ray cast
         * - return a value less than input->maxFraction to clip the ray
         * - return a value of input->maxFraction to continue the ray cast without clipping
         */
        float b2TreeRayCastCallbackFcn_call(b2RayCastInput.b2RayCastInputPointer input, int proxyId, long userData, VoidPointer context);
    }

    public interface b2OverlapResultCallbackFcn extends Closure, b2OverlapResultCallbackFcn_Internal {

        /**
         * Prototype callback for overlap queries. Called for each shape found in the query.
         * @see Box2d#b2World_OverlapAABB
         * @return false to terminate the query.
         * @ingroup world
         */
        boolean b2OverlapResultCallbackFcn_call(b2ShapeId shapeId, VoidPointer context);
    }

    public interface b2CastResultCallbackFcn extends Closure, b2CastResultCallbackFcn_Internal {

        /**
         * Prototype callback for ray and shape casts. Called for each shape found in the query. You
         * control how the ray cast proceeds by returning a float:
         * - return -1: ignore this shape and continue
         * - return 0: terminate the ray cast
         * - return fraction: clip the ray to this point
         * - return 1: don't clip the ray and continue A cast with initial overlap will return a zero
         *   fraction and a zero normal.
         * @param shapeId the shape hit by the ray
         * @param point the point of initial intersection
         * @param normal the normal vector at the point of intersection, zero for a shape cast with initial
         * overlap
         * @param fraction the fraction along the ray at the point of intersection, zero for a shape cast
         * with initial overlap
         * @param context the user context
         * @return -1 to filter, 0 to terminate, fraction to clip the ray for closest hit, 1 to continue
         * @see Box2d#b2World_CastRay
         * @ingroup world
         */
        float b2CastResultCallbackFcn_call(b2ShapeId shapeId, b2Vec2 point, b2Vec2 normal, float fraction, VoidPointer context);
    }
}
