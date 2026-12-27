package com.badlogic.gdx.box2d.utils;

import com.badlogic.gdx.box2d.enums.b2HexColor;
import com.badlogic.gdx.graphics.Color;


public class Box2dUtils {

    public static Color box2dColorToGDXColor(b2HexColor b2Color) {
        Color c = new Color();
        box2dColorToGDXColor(c, b2Color);
        return c;
    }

    public static void box2dColorToGDXColor(Color color, b2HexColor b2Color) {
        // b2HexColor stores RGB without an alpha channel.
        Color.argb8888ToColor(color, 0xff000000 | b2Color.getIndex());
    }
}
