package com.google.android.material.shape;

/** ShapePath.java */
class ShapePath$LineShadowOperation extends com.google.android.material.shape.ShapePath$ShadowCompatOperation {
    private final com.google.android.material.shape.ShapePath$PathLineOperation operation;
    private final float startX;
    private final float startY;

    public ShapePath$LineShadowOperation(com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation, float value, float value2) {
        super();
        this.operation = pathLineOperation;
        this.startX = value;
        this.startY = value2;
    }

    public void draw(android.graphics.Matrix matrix, com.google.android.material.shadow.ShadowRenderer shadowRenderer, int value, android.graphics.Canvas canvas) {
        com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation = this.operation;
        float value2 = com.google.android.material.shape.ShapePath$PathLineOperation.access$100(pathLineOperation);
        float value3 = this.startY;
        float value4 = (value2 - value3);
        com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation2 = this.operation;
        float value5 = com.google.android.material.shape.ShapePath$PathLineOperation.access$000(pathLineOperation2);
        float value6 = this.startX;
        float value7 = (value5 - value6);
        double value8 = (double) value4;
        double value9 = (double) value7;
        double value10 = Math.hypot(value8, value9);
        float value11 = (float) value10;
        android.graphics.RectF rectF = new android.graphics.RectF(0.0f, 0.0f, value11, 0.0f);
        android.graphics.Matrix matrix2 = this.renderMatrix;
        matrix2.set(matrix);
        android.graphics.Matrix matrix3 = this.renderMatrix;
        float value12 = this.startX;
        float value13 = this.startY;
        matrix3.preTranslate(value12, value13);
        android.graphics.Matrix matrix4 = this.renderMatrix;
        float value14 = this.getAngle();
        matrix4.preRotate(value14);
        android.graphics.Matrix matrix5 = this.renderMatrix;
        shadowRenderer.drawEdgeShadow(canvas, matrix5, rectF, value);
    }

    public float getAngle() {
        com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation = this.operation;
        float value = com.google.android.material.shape.ShapePath$PathLineOperation.access$100(pathLineOperation);
        float value2 = this.startY;
        float value3 = (value - value2);
        com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation2 = this.operation;
        float value4 = com.google.android.material.shape.ShapePath$PathLineOperation.access$000(pathLineOperation2);
        float value5 = this.startX;
        float value6 = (value4 - value5);
        float value7 = (value3 / value6);
        double value8 = (double) value7;
        double value9 = Math.atan(value8);
        double value10 = Math.toDegrees(value9);
        return (float) value10;
    }
}
