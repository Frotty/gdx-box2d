package com.badlogic.gdx.box2d.test;

import com.badlogic.gdx.box2d.Box2dAssertionError;
import com.badlogic.gdx.box2d.Box2d;
import com.badlogic.gdx.box2d.structs.b2Polygon;
import org.junit.jupiter.api.Test;

import static com.badlogic.gdx.box2d.Box2d.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Box2dAssertionsTest {

    @Test
    public void testAssertionThrowToJava () {
        Box2d.initialize();

        // A bad dimension exercises the assertion callback without dereferencing an invalid world
        // if the packaged native library was accidentally compiled with assertions disabled.
        b2Polygon box = new b2Polygon();
        assertThrows(Box2dAssertionError.class, () -> b2MakeBox(0, 1, box));
        b2MakeBox(1, 1, box);
        assertEquals(4, box.count());
    }
}
