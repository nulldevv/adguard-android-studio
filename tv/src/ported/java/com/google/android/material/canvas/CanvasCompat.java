package com.google.android.material.canvas;

/** CanvasCompat.java */
public class CanvasCompat {
    private CanvasCompat() {}

    public static int saveLayerAlpha(android.graphics.Canvas canvas, float value, float value2, float value3, float value4, int value5) {
        return canvas.saveLayerAlpha(value, value2, value3, value4, value5);
    }

    public static int saveLayerAlpha(android.graphics.Canvas canvas, android.graphics.RectF rectF, int value) {
        return canvas.saveLayerAlpha(rectF, value);
    }
}
