package com.badlogic.gdx.box2d.utils.test;

import com.badlogic.gdx.box2d.enums.b2HexColor;
import com.badlogic.gdx.box2d.utils.Box2dUtils;
import com.badlogic.gdx.graphics.Color;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Box2dUtilsTest {

    @Test
    void debugColorsRemainVisibleWithBlendingEnabled() {
        Color scratch = new Color(Color.CLEAR);
        Box2dUtils.box2dColorToGDXColor(scratch, b2HexColor.b2_colorGold);
        assertEquals(0xffd700ff, Color.rgba8888(scratch));
        assertEquals(Color.BLACK, Box2dUtils.box2dColorToGDXColor(b2HexColor.b2_colorBlack));
    }
}
