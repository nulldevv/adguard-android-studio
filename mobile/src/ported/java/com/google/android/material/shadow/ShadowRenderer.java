package com.google.android.material.shadow;

/** ShadowRenderer.java */
public class ShadowRenderer {
    private static final int COLOR_ALPHA_END = 0;
    private static final int COLOR_ALPHA_MIDDLE = 20;
    private static final int COLOR_ALPHA_START = 68;
    private static final int[] cornerColors;
    private static final float[] cornerPositions;
    private static final int[] edgeColors;
    private static final float[] edgePositions;
    private final android.graphics.Paint cornerShadowPaint;
    private final android.graphics.Paint edgeShadowPaint;
    private final android.graphics.Path scratch;
    private int shadowEndColor;
    private int shadowMiddleColor;
    private final android.graphics.Paint shadowPaint;
    private int shadowStartColor;
    private final android.graphics.Paint transparentPaint;

    static {
        int[] array = new int[3];
        edgeColors = array;
        float[] array2 = new float[3];
        array2[0] = 0.0f;
        array2[1] = 0.5f;
        array2[2] = 1.0f;
        edgePositions = array2;
        int[] array3 = new int[4];
        cornerColors = array3;
        float[] array4 = new float[4];
        array4[0] = 0.0f;
        array4[1] = 0.0f;
        array4[2] = 0.5f;
        array4[3] = 1.0f;
        cornerPositions = array4;
    }

    public ShadowRenderer() {
        this(-16777216);
    }

    public ShadowRenderer(int value) {
        android.graphics.Path path = new android.graphics.Path();
        this.scratch = path;
        android.graphics.Paint paint = new android.graphics.Paint();
        this.transparentPaint = paint;
        android.graphics.Paint paint2 = new android.graphics.Paint();
        this.shadowPaint = paint2;
        this.setShadowColor(value);
        paint.setColor(0);
        android.graphics.Paint paint3 = new android.graphics.Paint(4);
        this.cornerShadowPaint = paint3;
        android.graphics.Paint.Style style = android.graphics.Paint.Style.FILL;
        paint3.setStyle(style);
        android.graphics.Paint paint4 = new android.graphics.Paint(paint3);
        this.edgeShadowPaint = paint4;
    }

    public void drawCornerShadow(android.graphics.Canvas canvas, android.graphics.Matrix matrix, android.graphics.RectF rectF, int value, float value2, float value3) {
        int value4 = (value3 == 0.0f ? 0 : value3 < 0.0f ? -1 : 1);
        if (value4 >= 0) {
            android.graphics.Path path = this.scratch;
            if (0 == 0) {
                path.rewind();
                float value5 = rectF.centerX();
                float value6 = rectF.centerY();
                path.moveTo(value5, value6);
                path.arcTo(rectF, value2, value3);
                path.close();
                int value7 = -value;
                float value8 = (float) value7;
                rectF.inset(value8, value8);
                int[] array = com.google.android.material.shadow.ShadowRenderer.cornerColors;
                array[0] = 0;
                int value9 = this.shadowStartColor;
                array[1] = value9;
                int value10 = this.shadowMiddleColor;
                array[2] = value10;
                int value11 = this.shadowEndColor;
                array[3] = value11;
                float value12 = rectF.width();
                float value13 = (value12 / 2.0f);
                int value14 = (value13 == 0.0f ? 0 : value13 < 0.0f ? -1 : 1);
                if (value14 > 0) {
                    float value15 = (float) value;
                    float value16 = (value15 / value13);
                    float value17 = (1.0f - value16);
                    float value18 = (1.0f - value17);
                    float value19 = (value18 / 2.0f);
                    float value20 = (value19 + value17);
                    float[] array2 = com.google.android.material.shadow.ShadowRenderer.cornerPositions;
                    array2[1] = value17;
                    array2[2] = value20;
                    float value21 = rectF.centerX();
                    float value22 = rectF.centerY();
                    int[] array3 = com.google.android.material.shadow.ShadowRenderer.cornerColors;
                    android.graphics.Shader.TileMode tileMode = android.graphics.Shader.TileMode.CLAMP;
                    android.graphics.RadialGradient radialGradient = new android.graphics.RadialGradient(value21, value22, value13, array3, array2, tileMode);
                    android.graphics.Paint paint = this.cornerShadowPaint;
                    paint.setShader((android.graphics.Shader) radialGradient);
                    canvas.save();
                    canvas.concat(matrix);
                    float value23 = rectF.height();
                    float value24 = rectF.width();
                    float value25 = (value23 / value24);
                    canvas.scale(1.0f, value25);
                    if (0 != 0) {
                        android.graphics.Paint paint2 = this.cornerShadowPaint;
                        canvas.drawArc(rectF, value2, value3, true, paint2);
                        canvas.restore();
                        return;
                    }
                    android.graphics.Region.Op item = android.graphics.Region.Op.DIFFERENCE;
                    canvas.clipPath(path, item);
                    android.graphics.Paint paint3 = this.transparentPaint;
                    canvas.drawPath(path, paint3);
                    android.graphics.Paint paint4 = this.cornerShadowPaint;
                    canvas.drawArc(rectF, value2, value3, true, paint4);
                    canvas.restore();
                    return;
                }
                return;
            }
            int[] array4 = com.google.android.material.shadow.ShadowRenderer.cornerColors;
            array4[0] = 0;
            int value26 = this.shadowEndColor;
            array4[1] = value26;
            int value27 = this.shadowMiddleColor;
            array4[2] = value27;
            int value28 = this.shadowStartColor;
            array4[3] = value28;
            float value29 = rectF.width();
            float value30 = (value29 / 2.0f);
            int value31 = (value30 == 0.0f ? 0 : value30 < 0.0f ? -1 : 1);
            if (value31 > 0) {
                float value32 = (float) value;
                float value33 = (value32 / value30);
                float value34 = (1.0f - value33);
                float value35 = (1.0f - value34);
                float value36 = (value35 / 2.0f);
                float value37 = (value36 + value34);
                float[] array5 = com.google.android.material.shadow.ShadowRenderer.cornerPositions;
                array5[1] = value34;
                array5[2] = value37;
                float value38 = rectF.centerX();
                float value39 = rectF.centerY();
                int[] array6 = com.google.android.material.shadow.ShadowRenderer.cornerColors;
                android.graphics.Shader.TileMode tileMode2 = android.graphics.Shader.TileMode.CLAMP;
                android.graphics.RadialGradient radialGradient2 = new android.graphics.RadialGradient(value38, value39, value30, array6, array5, tileMode2);
                android.graphics.Paint paint5 = this.cornerShadowPaint;
                paint5.setShader((android.graphics.Shader) radialGradient2);
                canvas.save();
                canvas.concat(matrix);
                float value40 = rectF.height();
                float value41 = rectF.width();
                float value42 = (value40 / value41);
                canvas.scale(1.0f, value42);
                if (0 != 0) {
                    android.graphics.Paint paint6 = this.cornerShadowPaint;
                    canvas.drawArc(rectF, value2, value3, true, paint6);
                    canvas.restore();
                    return;
                }
                android.graphics.Region.Op item2 = android.graphics.Region.Op.DIFFERENCE;
                canvas.clipPath(path, item2);
                android.graphics.Paint paint7 = this.transparentPaint;
                canvas.drawPath(path, paint7);
                android.graphics.Paint paint8 = this.cornerShadowPaint;
                canvas.drawArc(rectF, value2, value3, true, paint8);
                canvas.restore();
                return;
            }
            return;
        }
        android.graphics.Path path2 = this.scratch;
        if (1 == 0) {
            path2.rewind();
            float value43 = rectF.centerX();
            float value44 = rectF.centerY();
            path2.moveTo(value43, value44);
            path2.arcTo(rectF, value2, value3);
            path2.close();
            int value45 = -value;
            float value46 = (float) value45;
            rectF.inset(value46, value46);
            int[] array7 = com.google.android.material.shadow.ShadowRenderer.cornerColors;
            array7[0] = 0;
            int value47 = this.shadowStartColor;
            array7[1] = value47;
            int value48 = this.shadowMiddleColor;
            array7[2] = value48;
            int value49 = this.shadowEndColor;
            array7[3] = value49;
            float value50 = rectF.width();
            float value51 = (value50 / 2.0f);
            int value52 = (value51 == 0.0f ? 0 : value51 < 0.0f ? -1 : 1);
            if (value52 > 0) {
                float value53 = (float) value;
                float value54 = (value53 / value51);
                float value55 = (1.0f - value54);
                float value56 = (1.0f - value55);
                float value57 = (value56 / 2.0f);
                float value58 = (value57 + value55);
                float[] array8 = com.google.android.material.shadow.ShadowRenderer.cornerPositions;
                array8[1] = value55;
                array8[2] = value58;
                float value59 = rectF.centerX();
                float value60 = rectF.centerY();
                int[] array9 = com.google.android.material.shadow.ShadowRenderer.cornerColors;
                android.graphics.Shader.TileMode tileMode3 = android.graphics.Shader.TileMode.CLAMP;
                android.graphics.RadialGradient radialGradient3 = new android.graphics.RadialGradient(value59, value60, value51, array9, array8, tileMode3);
                android.graphics.Paint paint9 = this.cornerShadowPaint;
                paint9.setShader((android.graphics.Shader) radialGradient3);
                canvas.save();
                canvas.concat(matrix);
                float value61 = rectF.height();
                float value62 = rectF.width();
                float value63 = (value61 / value62);
                canvas.scale(1.0f, value63);
                if (1 != 0) {
                    android.graphics.Paint paint10 = this.cornerShadowPaint;
                    canvas.drawArc(rectF, value2, value3, true, paint10);
                    canvas.restore();
                    return;
                }
                android.graphics.Region.Op item3 = android.graphics.Region.Op.DIFFERENCE;
                canvas.clipPath(path2, item3);
                android.graphics.Paint paint11 = this.transparentPaint;
                canvas.drawPath(path2, paint11);
                android.graphics.Paint paint12 = this.cornerShadowPaint;
                canvas.drawArc(rectF, value2, value3, true, paint12);
                canvas.restore();
                return;
            }
            return;
        }
        int[] array10 = com.google.android.material.shadow.ShadowRenderer.cornerColors;
        array10[0] = 0;
        int value64 = this.shadowEndColor;
        array10[1] = value64;
        int value65 = this.shadowMiddleColor;
        array10[2] = value65;
        int value66 = this.shadowStartColor;
        array10[3] = value66;
        float value67 = rectF.width();
        float value68 = (value67 / 2.0f);
        int value69 = (value68 == 0.0f ? 0 : value68 < 0.0f ? -1 : 1);
        if (value69 > 0) {
            float value70 = (float) value;
            float value71 = (value70 / value68);
            float value72 = (1.0f - value71);
            float value73 = (1.0f - value72);
            float value74 = (value73 / 2.0f);
            float value75 = (value74 + value72);
            float[] array11 = com.google.android.material.shadow.ShadowRenderer.cornerPositions;
            array11[1] = value72;
            array11[2] = value75;
            float value76 = rectF.centerX();
            float value77 = rectF.centerY();
            int[] array12 = com.google.android.material.shadow.ShadowRenderer.cornerColors;
            android.graphics.Shader.TileMode tileMode4 = android.graphics.Shader.TileMode.CLAMP;
            android.graphics.RadialGradient radialGradient4 = new android.graphics.RadialGradient(value76, value77, value68, array12, array11, tileMode4);
            android.graphics.Paint paint13 = this.cornerShadowPaint;
            paint13.setShader((android.graphics.Shader) radialGradient4);
            canvas.save();
            canvas.concat(matrix);
            float value78 = rectF.height();
            float value79 = rectF.width();
            float value80 = (value78 / value79);
            canvas.scale(1.0f, value80);
            if (1 != 0) {
                android.graphics.Paint paint14 = this.cornerShadowPaint;
                canvas.drawArc(rectF, value2, value3, true, paint14);
                canvas.restore();
                return;
            }
            android.graphics.Region.Op item4 = android.graphics.Region.Op.DIFFERENCE;
            canvas.clipPath(path2, item4);
            android.graphics.Paint paint15 = this.transparentPaint;
            canvas.drawPath(path2, paint15);
            android.graphics.Paint paint16 = this.cornerShadowPaint;
            canvas.drawArc(rectF, value2, value3, true, paint16);
            canvas.restore();
            return;
        }
    }

    public void drawEdgeShadow(android.graphics.Canvas canvas, android.graphics.Matrix matrix, android.graphics.RectF rectF, int value) {
        float value2 = rectF.bottom;
        float value3 = (float) value;
        float value4 = (value2 + value3);
        rectF.bottom = value4;
        int value5 = -value;
        float value6 = (float) value5;
        rectF.offset(0.0f, value6);
        int[] array = com.google.android.material.shadow.ShadowRenderer.edgeColors;
        int value7 = this.shadowEndColor;
        array[0] = value7;
        int value8 = this.shadowMiddleColor;
        array[1] = value8;
        int value9 = this.shadowStartColor;
        array[2] = value9;
        android.graphics.Paint paint = this.edgeShadowPaint;
        float value10 = rectF.left;
        float value11 = rectF.top;
        float value12 = rectF.bottom;
        float[] array2 = com.google.android.material.shadow.ShadowRenderer.edgePositions;
        android.graphics.Shader.TileMode tileMode = android.graphics.Shader.TileMode.CLAMP;
        android.graphics.LinearGradient linearGradient = new android.graphics.LinearGradient(value10, value11, value10, value12, array, array2, tileMode);
        paint.setShader((android.graphics.Shader) linearGradient);
        canvas.save();
        canvas.concat(matrix);
        android.graphics.Paint paint2 = this.edgeShadowPaint;
        canvas.drawRect(rectF, paint2);
        canvas.restore();
    }

    public void drawInnerCornerShadow(android.graphics.Canvas canvas, android.graphics.Matrix matrix, android.graphics.RectF rectF, int value, float value2, float value3, float[] array) {
        int value4 = (value3 == 0.0f ? 0 : value3 > 0.0f ? 1 : -1);
        if (value4 <= 0) {
            this.drawCornerShadow(canvas, matrix, rectF, value, value2, value3);
            android.graphics.Path path = this.scratch;
            path.rewind();
            float value5 = array[0];
            float value6 = array[1];
            path.moveTo(value5, value6);
            path.arcTo(rectF, value2, value3);
            path.close();
            canvas.save();
            canvas.concat(matrix);
            float value7 = rectF.height();
            float value8 = rectF.width();
            float value9 = (value7 / value8);
            canvas.scale(1.0f, value9);
            android.graphics.Paint paint = this.transparentPaint;
            canvas.drawPath(path, paint);
            android.graphics.Paint paint2 = this.shadowPaint;
            canvas.drawPath(path, paint2);
            canvas.restore();
            return;
        }
        float value10 = (value2 + value3);
        float value11 = -value3;
        this.drawCornerShadow(canvas, matrix, rectF, value, value10, value11);
        android.graphics.Path path2 = this.scratch;
        path2.rewind();
        float value12 = array[0];
        float value13 = array[1];
        path2.moveTo(value12, value13);
        path2.arcTo(rectF, value10, value11);
        path2.close();
        canvas.save();
        canvas.concat(matrix);
        float value14 = rectF.height();
        float value15 = rectF.width();
        float value16 = (value14 / value15);
        canvas.scale(1.0f, value16);
        android.graphics.Paint paint3 = this.transparentPaint;
        canvas.drawPath(path2, paint3);
        android.graphics.Paint paint4 = this.shadowPaint;
        canvas.drawPath(path2, paint4);
        canvas.restore();
    }

    public android.graphics.Paint getShadowPaint() {
        return this.shadowPaint;
    }

    public void setShadowColor(int value) {
        int value2 = androidx.core.graphics.ColorUtils.setAlphaComponent(value, 68);
        this.shadowStartColor = value2;
        int value3 = androidx.core.graphics.ColorUtils.setAlphaComponent(value, 20);
        this.shadowMiddleColor = value3;
        int value4 = androidx.core.graphics.ColorUtils.setAlphaComponent(value, 0);
        this.shadowEndColor = value4;
        android.graphics.Paint paint = this.shadowPaint;
        int value5 = this.shadowStartColor;
        paint.setColor(value5);
    }
}
