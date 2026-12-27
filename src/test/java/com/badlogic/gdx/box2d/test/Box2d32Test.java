package com.badlogic.gdx.box2d.test;

import com.badlogic.gdx.box2d.Box2d;
import com.badlogic.gdx.box2d.enums.b2BodyType;
import com.badlogic.gdx.box2d.structs.*;
import com.badlogic.gdx.jnigen.runtime.closure.ClosureObject;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.badlogic.gdx.box2d.Box2d.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Box2d32Test {

    @BeforeAll
    static void initializeNatives() {
        Box2d.initialize();
    }

    @Test
    void loadedNativeMatchesTheBindings() {
        b2Version version = b2GetVersion();
        assertEquals(3, version.major());
        assertEquals(2, version.minor());
        assertEquals(0, version.revision());
    }

    @Test
    void sliderFollowsTheRotatedLocalFramesInBothDirections() {
        b2WorldDef worldDef = b2DefaultWorldDef();
        worldDef.gravity().y(0);
        worldDef.enableSleep(false);
        b2WorldId world = b2CreateWorld(worldDef.asPointer());
        try {
            b2BodyDef body = b2DefaultBodyDef();
            b2BodyId base = b2CreateBody(world, body.asPointer());
            body.type(b2BodyType.b2_dynamicBody);
            body.position().x(3);
            b2BodyId slider = b2CreateBody(world, body.asPointer());
            b2CreatePolygonShape(slider, b2DefaultShapeDef().asPointer(), b2MakeBox(.5f, .5f).asPointer());

            b2PrismaticJointDef def = b2DefaultPrismaticJointDef();
            def.base().setBodyIdA(base);
            def.base().setBodyIdB(slider);
            def.base().localFrameA().p().x(3);
            b2Rot vertical = b2MakeRot((float) Math.PI / 2);
            def.base().localFrameA().setQ(vertical);
            def.base().localFrameB().setQ(vertical);
            def.enableLimit(true);
            def.upperTranslation(1.5f);
            def.enableMotor(true);
            def.maxMotorForce(100);
            def.motorSpeed(2);
            b2JointId joint = b2CreatePrismaticJoint(world, def.asPointer());
            for (int i = 0; i < 90; i++) b2World_Step(world, 1f / 60, 4);
            assertEquals(1.5f, b2PrismaticJoint_GetCurrentTranslation(joint), .02f);
            assertEquals(1.5f, b2Body_GetPosition(slider).y(), .02f);
            b2PrismaticJoint_SetTargetMotorSpeed(joint, -1.5f);
            for (int i = 0; i < 30; i++) b2World_Step(world, 1f / 60, 4);
            assertEquals(.75f, b2Body_GetPosition(slider).y(), .04f);
            assertEquals(3, b2Body_GetPosition(slider).x(), .005f);
            assertEquals(0, b2Rot_GetAngle(b2Body_GetRotation(slider)), .005f);
        } finally {
            b2DestroyWorld(world);
        }
    }

    @Test
    void preSolveCanRemoveContactsAndRejectContinuousHits() {
        b2WorldDef worldDef = b2DefaultWorldDef();
        worldDef.gravity().y(0);
        b2WorldId world = b2CreateWorld(worldDef.asPointer());
        int[] calls = new int[2];
        b2Manifold contact = new b2Manifold(0L, false);
        ClosureObject<b2PreSolveCallbackFcn> discrete = ClosureObject.fromClosure((a, b, manifold, context) -> {
            manifold.asStackElement(0, contact);
            if (contact.pointCount() > 0) calls[0]++;
            contact.pointCount(0);
        });
        ClosureObject<b2PreContinuousCallbackFcn> continuous = ClosureObject.fromClosure((a, b, point, normal, context) -> {
            calls[1]++;
            return false;
        });
        try {
            b2World_SetPreSolveCallback(world, discrete, continuous, VoidPointer.NULL);
            b2BodyDef body = b2DefaultBodyDef();
            b2ShapeDef shape = b2DefaultShapeDef();
            b2BodyId floor = b2CreateBody(world, body.asPointer());
            b2CreatePolygonShape(floor, shape.asPointer(), b2MakeBox(3, .1f).asPointer());

            // One box starts in contact. The other crosses the entire floor in one step.
            b2Polygon box = b2MakeBox(.25f, .25f);
            body.type(b2BodyType.b2_dynamicBody);
            shape.enablePreSolveEvents(true);
            body.position().x(-1);
            body.position().y(.31f);
            body.linearVelocity().y(-3);
            b2BodyId slow = b2CreateBody(world, body.asPointer());
            b2CreatePolygonShape(slow, shape.asPointer(), box.asPointer());
            body.position().x(1);
            body.position().y(1);
            body.linearVelocity().y(-120);
            b2BodyId fast = b2CreateBody(world, body.asPointer());
            b2CreatePolygonShape(fast, shape.asPointer(), box.asPointer());

            b2World_Step(world, 1f / 60, 4);
            assertTrue(calls[0] > 0, "Expected a mutable contact manifold");
            assertTrue(calls[1] > 0, "Expected a continuous hit");
            assertEquals(.26f, b2Body_GetPosition(slow).y(), .001f);
            assertEquals(-1f, b2Body_GetPosition(fast).y(), .001f);
        } finally {
            b2DestroyWorld(world);
            discrete.free();
            continuous.free();
        }
    }

    @Test
    void debugDrawSuppliesLocalCircleCenterAndSeparateWorldBounds() {
        b2WorldId world = b2CreateWorld(b2DefaultWorldDef().asPointer());
        b2DebugDraw draw = b2DefaultDebugDraw();
        float[] circle = new float[5];
        int[] calls = new int[2];
        draw.drawShapes(true);
        draw.drawBounds(true);
        draw.DrawSolidCircleFcn(ClosureObject.fromClosure((transform, center, radius, color, context) -> {
            calls[0]++;
            circle[0] = transform.p().x();
            circle[1] = transform.p().y();
            circle[2] = center.x();
            circle[3] = center.y();
            circle[4] = radius;
        }));
        draw.DrawBoundsFcn(ClosureObject.fromClosure((bounds, color, context) -> {
            if (bounds.lowerBound().x() <= 2.5f && bounds.upperBound().x() >= 3.5f
                    && bounds.lowerBound().y() <= 5.5f && bounds.upperBound().y() >= 6.5f) calls[1]++;
        }));
        try {
            b2BodyDef body = b2DefaultBodyDef();
            body.position().x(3);
            body.position().y(4);
            body.setRotation(b2MakeRot((float) Math.PI / 2));
            b2BodyId id = b2CreateBody(world, body.asPointer());
            b2Circle shape = new b2Circle();
            shape.center().x(2);
            shape.center().y(0);
            shape.radius(.5f);
            b2CreateCircleShape(id, b2DefaultShapeDef().asPointer(), shape.asPointer());
            b2World_Draw(world, draw.asPointer());
            assertEquals(1, calls[0]);
            assertEquals(1, calls[1]);
            assertEquals(3, circle[0]);
            assertEquals(4, circle[1]);
            assertEquals(2, circle[2]);
            assertEquals(0, circle[3]);
            assertEquals(.5f, circle[4]);
        } finally {
            draw.DrawSolidCircleFcn().free();
            draw.DrawBoundsFcn().free();
            b2DestroyWorld(world);
        }
    }
}
