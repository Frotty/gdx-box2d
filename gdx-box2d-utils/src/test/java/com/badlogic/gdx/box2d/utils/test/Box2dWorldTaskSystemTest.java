package com.badlogic.gdx.box2d.utils.test;

import com.badlogic.gdx.box2d.Box2d;
import com.badlogic.gdx.box2d.enums.b2BodyType;
import com.badlogic.gdx.box2d.structs.*;
import com.badlogic.gdx.box2d.utils.Box2dWorldTaskSystem;
import org.junit.jupiter.api.Test;

import static com.badlogic.gdx.box2d.Box2d.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Box2dWorldTaskSystemTest {

    private static final int e_columns = 10;
    private static final int e_rows = 10;
    private static final int e_count = e_columns * e_rows;

    private enum Scheduler { SERIAL, BUILT_IN, POOLED, UNPOOLED }

    private static void tiltedStacks(Scheduler scheduler, b2Vec2[] finalPositions, b2Rot[] finalRotations) {
        b2WorldDef worldDef = b2DefaultWorldDef();
        worldDef.enableSleep(false);
        int workerCount = scheduler == Scheduler.SERIAL ? 1 : 4;
        worldDef.workerCount(workerCount);

        Box2dWorldTaskSystem multiThreader = null;
        if (scheduler == Scheduler.POOLED || scheduler == Scheduler.UNPOOLED) {
            Thread currentThread = Thread.currentThread();
            multiThreader = Box2dWorldTaskSystem.createForWorld(worldDef, workerCount,
                    currentThread::interrupt, scheduler == Scheduler.POOLED);
        }

        b2WorldId worldId = b2CreateWorld(worldDef.asPointer());
        try {
            assertEquals(workerCount, b2World_GetWorkerCount(worldId));
            simulate(worldId, multiThreader, finalPositions, finalRotations);
        } finally {
            b2DestroyWorld(worldId);
            if (multiThreader != null) multiThreader.dispose();
        }
    }

    private static void simulate(b2WorldId worldId, Box2dWorldTaskSystem multiThreader,
                                 b2Vec2[] finalPositions, b2Rot[] finalRotations) {
        b2BodyId[] bodies = new b2BodyId[e_count];

        {
            b2BodyDef bd = b2DefaultBodyDef();
            bd.position().x(0.0f);
            bd.position().y(-1.0f);
            b2BodyId groundId = b2CreateBody(worldId, bd.asPointer());

            b2Polygon box = b2MakeBox(1000.0f, 1.0f);
            b2ShapeDef sd = b2DefaultShapeDef();
            b2CreatePolygonShape(groundId, sd.asPointer(), box.asPointer());
        }

        b2Polygon box = b2MakeRoundedBox(0.45f, 0.45f, 0.05f);
        b2ShapeDef sd = b2DefaultShapeDef();
        sd.density(1.0f);
        sd.material().friction(0.3f);

        float offset = 0.2f;
        float dx = 5.0f;
        float xroot = -0.5f * dx * (e_columns - 1.0f);

        for (int j = 0; j < e_columns; ++j) {
            float x = xroot + j * dx;
            for (int i = 0; i < e_rows; ++i) {
                b2BodyDef bd = b2DefaultBodyDef();
                bd.type(b2BodyType.b2_dynamicBody);
                int n = j * e_rows + i;
                bd.position().x(x + offset * i);
                bd.position().y(0.5f + 1.0f * i);

                b2BodyId bodyId = b2CreateBody(worldId, bd.asPointer());
                bodies[n] = bodyId;
                b2CreatePolygonShape(bodyId, sd.asPointer(), box.asPointer());
            }
        }

        float timeStep = 1.0f / 60.0f;
        int subStepCount = 3;
        for (int i = 0; i < 100; ++i) {
            b2World_Step(worldId, timeStep, subStepCount);
            if (multiThreader != null)
                multiThreader.afterStep();
        }

        for (int i = 0; i < e_count; ++i) {
            finalPositions[i] = b2Body_GetPosition(bodies[i]);
            finalRotations[i] = b2Body_GetRotation(bodies[i]);
        }
    }

    // Test multithreaded determinism
    @Test
    public void nativeAndJavaWorkersMatchSerialStepping() {
        Box2d.initialize();

        b2Vec2[] serialPositions = new b2Vec2[e_count];
        b2Rot[] serialRotations = new b2Rot[e_count];
        tiltedStacks(Scheduler.SERIAL, serialPositions, serialRotations);

        for (Scheduler scheduler : new Scheduler[]{Scheduler.BUILT_IN, Scheduler.POOLED, Scheduler.UNPOOLED}) {
            b2Vec2[] positions = new b2Vec2[e_count];
            b2Rot[] rotations = new b2Rot[e_count];
            tiltedStacks(scheduler, positions, rotations);
            for (int i = 0; i < e_count; ++i) {
                assertEquals(serialPositions[i].x(), positions[i].x(), scheduler.name());
                assertEquals(serialPositions[i].y(), positions[i].y(), scheduler.name());
                assertEquals(serialRotations[i].c(), rotations[i].c(), scheduler.name());
                assertEquals(serialRotations[i].s(), rotations[i].s(), scheduler.name());
            }
        }
    }

}
