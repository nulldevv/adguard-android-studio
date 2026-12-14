package com.google.android.material.shape;

/** ShapePath.java */
class ShapePath$InnerCornerShadowOperation extends com.google.android.material.shape.ShapePath$ShadowCompatOperation {
    private final com.google.android.material.shape.ShapePath$PathLineOperation operation1;
    private final com.google.android.material.shape.ShapePath$PathLineOperation operation2;
    private final float startX;
    private final float startY;

    public ShapePath$InnerCornerShadowOperation(com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation, com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation2, float value, float value2) {
        super();
        this.operation1 = pathLineOperation;
        this.operation2 = pathLineOperation2;
        this.startX = value;
        this.startY = value2;
    }

    public void draw(android.graphics.Matrix matrix, com.google.android.material.shadow.ShadowRenderer shadowRenderer, int value, android.graphics.Canvas canvas) {
        float value2 = this.getSweepAngle();
        int value3 = (value2 == 0.0f ? 0 : value2 > 0.0f ? 1 : -1);
        if (value3 <= 0) {
            com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation = this.operation1;
            float value4 = com.google.android.material.shape.ShapePath$PathLineOperation.access$000(pathLineOperation);
            float value5 = this.startX;
            float value6 = (value4 - value5);
            double value7 = (double) value6;
            com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation2 = this.operation1;
            float value8 = com.google.android.material.shape.ShapePath$PathLineOperation.access$100(pathLineOperation2);
            float value9 = this.startY;
            float value10 = (value8 - value9);
            double value11 = (double) value10;
            double value12 = Math.hypot(value7, value11);
            com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation3 = this.operation2;
            float value13 = com.google.android.material.shape.ShapePath$PathLineOperation.access$000(pathLineOperation3);
            com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation4 = this.operation1;
            float value14 = com.google.android.material.shape.ShapePath$PathLineOperation.access$000(pathLineOperation4);
            float value15 = (value13 - value14);
            double value16 = (double) value15;
            com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation5 = this.operation2;
            float value17 = com.google.android.material.shape.ShapePath$PathLineOperation.access$100(pathLineOperation5);
            com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation6 = this.operation1;
            float value18 = com.google.android.material.shape.ShapePath$PathLineOperation.access$100(pathLineOperation6);
            float value19 = (value17 - value18);
            double value20 = (double) value19;
            double value21 = Math.hypot(value16, value20);
            double value22 = (double) value;
            double value23 = Math.min(value12, value21);
            double value24 = Math.min(value22, value23);
            float value25 = (float) value24;
            double value26 = (double) value25;
            float value27 = -value2;
            float value28 = (value27 / 2.0f);
            double value29 = (double) value28;
            double value30 = Math.toRadians(value29);
            double value31 = Math.tan(value30);
            double value32 = (value31 * value26);
            int value33 = (value12 == value32 ? 0 : value12 > value32 ? 1 : -1);
            if (value33 <= 0) {
                float value34 = (2.0f * value25);
                android.graphics.RectF rectF = new android.graphics.RectF(0.0f, 0.0f, value34, value34);
                android.graphics.Matrix matrix2 = this.renderMatrix;
                matrix2.set(matrix);
                android.graphics.Matrix matrix3 = this.renderMatrix;
                com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation7 = this.operation1;
                float value35 = com.google.android.material.shape.ShapePath$PathLineOperation.access$000(pathLineOperation7);
                com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation8 = this.operation1;
                float value36 = com.google.android.material.shape.ShapePath$PathLineOperation.access$100(pathLineOperation8);
                matrix3.preTranslate(value35, value36);
                android.graphics.Matrix matrix4 = this.renderMatrix;
                float value37 = this.getStartAngle();
                matrix4.preRotate(value37);
                android.graphics.Matrix matrix5 = this.renderMatrix;
                double value38 = -value32;
                double value39 = (value38 - value26);
                float value40 = (float) value39;
                float value41 = (-2.0f * value25);
                matrix5.preTranslate(value40, value41);
                android.graphics.Matrix matrix6 = this.renderMatrix;
                int value42 = (int) value25;
                double value43 = (value26 + value32);
                float value44 = (float) value43;
                float[] array = new float[2];
                array[0] = value44;
                array[1] = value34;
                shadowRenderer.drawInnerCornerShadow(canvas, matrix6, rectF, value42, 450.0f, value2, array);
                int value45 = (value21 == value32 ? 0 : value21 > value32 ? 1 : -1);
                if (value45 <= 0) {
                    return;
                }
                double value46 = (value21 - value32);
                float value47 = (float) value46;
                android.graphics.RectF rectF2 = new android.graphics.RectF(0.0f, 0.0f, value47, 0.0f);
                android.graphics.Matrix matrix7 = this.renderMatrix;
                matrix7.set(matrix);
                android.graphics.Matrix matrix8 = this.renderMatrix;
                com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation9 = this.operation1;
                float value48 = com.google.android.material.shape.ShapePath$PathLineOperation.access$000(pathLineOperation9);
                com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation10 = this.operation1;
                float value49 = com.google.android.material.shape.ShapePath$PathLineOperation.access$100(pathLineOperation10);
                matrix8.preTranslate(value48, value49);
                android.graphics.Matrix matrix9 = this.renderMatrix;
                float value50 = this.getEndAngle();
                matrix9.preRotate(value50);
                android.graphics.Matrix matrix10 = this.renderMatrix;
                float value51 = (float) value32;
                matrix10.preTranslate(value51, 0.0f);
                android.graphics.Matrix matrix11 = this.renderMatrix;
                shadowRenderer.drawEdgeShadow(canvas, matrix11, rectF2, value);
                return;
            }
            double value52 = (value12 - value32);
            float value53 = (float) value52;
            android.graphics.RectF rectF3 = new android.graphics.RectF(0.0f, 0.0f, value53, 0.0f);
            android.graphics.Matrix matrix12 = this.renderMatrix;
            matrix12.set(matrix);
            android.graphics.Matrix matrix13 = this.renderMatrix;
            float value54 = this.startX;
            float value55 = this.startY;
            matrix13.preTranslate(value54, value55);
            android.graphics.Matrix matrix14 = this.renderMatrix;
            float value56 = this.getStartAngle();
            matrix14.preRotate(value56);
            android.graphics.Matrix matrix15 = this.renderMatrix;
            shadowRenderer.drawEdgeShadow(canvas, matrix15, rectF3, value);
            float value57 = (2.0f * value25);
            android.graphics.RectF rectF4 = new android.graphics.RectF(0.0f, 0.0f, value57, value57);
            android.graphics.Matrix matrix16 = this.renderMatrix;
            matrix16.set(matrix);
            android.graphics.Matrix matrix17 = this.renderMatrix;
            com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation11 = this.operation1;
            float value58 = com.google.android.material.shape.ShapePath$PathLineOperation.access$000(pathLineOperation11);
            com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation12 = this.operation1;
            float value59 = com.google.android.material.shape.ShapePath$PathLineOperation.access$100(pathLineOperation12);
            matrix17.preTranslate(value58, value59);
            android.graphics.Matrix matrix18 = this.renderMatrix;
            float value60 = this.getStartAngle();
            matrix18.preRotate(value60);
            android.graphics.Matrix matrix19 = this.renderMatrix;
            double value61 = -value32;
            double value62 = (value61 - value26);
            float value63 = (float) value62;
            float value64 = (-2.0f * value25);
            matrix19.preTranslate(value63, value64);
            android.graphics.Matrix matrix20 = this.renderMatrix;
            int value65 = (int) value25;
            double value66 = (value26 + value32);
            float value67 = (float) value66;
            float[] array2 = new float[2];
            array2[0] = value67;
            array2[1] = value57;
            shadowRenderer.drawInnerCornerShadow(canvas, matrix20, rectF4, value65, 450.0f, value2, array2);
            int value68 = (value21 == value32 ? 0 : value21 > value32 ? 1 : -1);
            if (value68 <= 0) {
                return;
            }
            double value69 = (value21 - value32);
            float value70 = (float) value69;
            android.graphics.RectF rectF5 = new android.graphics.RectF(0.0f, 0.0f, value70, 0.0f);
            android.graphics.Matrix matrix21 = this.renderMatrix;
            matrix21.set(matrix);
            android.graphics.Matrix matrix22 = this.renderMatrix;
            com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation13 = this.operation1;
            float value71 = com.google.android.material.shape.ShapePath$PathLineOperation.access$000(pathLineOperation13);
            com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation14 = this.operation1;
            float value72 = com.google.android.material.shape.ShapePath$PathLineOperation.access$100(pathLineOperation14);
            matrix22.preTranslate(value71, value72);
            android.graphics.Matrix matrix23 = this.renderMatrix;
            float value73 = this.getEndAngle();
            matrix23.preRotate(value73);
            android.graphics.Matrix matrix24 = this.renderMatrix;
            float value74 = (float) value32;
            matrix24.preTranslate(value74, 0.0f);
            android.graphics.Matrix matrix25 = this.renderMatrix;
            shadowRenderer.drawEdgeShadow(canvas, matrix25, rectF5, value);
            return;
        }
    }

    public float getEndAngle() {
        com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation = this.operation2;
        float value = com.google.android.material.shape.ShapePath$PathLineOperation.access$100(pathLineOperation);
        com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation2 = this.operation1;
        float value2 = com.google.android.material.shape.ShapePath$PathLineOperation.access$100(pathLineOperation2);
        float value3 = (value - value2);
        com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation3 = this.operation2;
        float value4 = com.google.android.material.shape.ShapePath$PathLineOperation.access$000(pathLineOperation3);
        com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation4 = this.operation1;
        float value5 = com.google.android.material.shape.ShapePath$PathLineOperation.access$000(pathLineOperation4);
        float value6 = (value4 - value5);
        float value7 = (value3 / value6);
        double value8 = (double) value7;
        double value9 = Math.atan(value8);
        double value10 = Math.toDegrees(value9);
        return (float) value10;
    }

    public float getStartAngle() {
        com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation = this.operation1;
        float value = com.google.android.material.shape.ShapePath$PathLineOperation.access$100(pathLineOperation);
        float value2 = this.startY;
        float value3 = (value - value2);
        com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation2 = this.operation1;
        float value4 = com.google.android.material.shape.ShapePath$PathLineOperation.access$000(pathLineOperation2);
        float value5 = this.startX;
        float value6 = (value4 - value5);
        float value7 = (value3 / value6);
        double value8 = (double) value7;
        double value9 = Math.atan(value8);
        double value10 = Math.toDegrees(value9);
        return (float) value10;
    }

    public float getSweepAngle() {
        float value = this.getEndAngle();
        float value2 = this.getStartAngle();
        float value3 = (value - value2);
        float value4 = (value3 + 360.0f);
        float value5 = (value4 % 360.0f);
        int value6 = (value5 == 180.0f ? 0 : value5 < 180.0f ? -1 : 1);
        if (value6 > 0) {
            return (value5 - 360.0f);
        }
        return value5;
    }
}
