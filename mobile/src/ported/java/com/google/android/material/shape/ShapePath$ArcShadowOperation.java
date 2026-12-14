package com.google.android.material.shape;

/** ShapePath.java */
class ShapePath$ArcShadowOperation extends com.google.android.material.shape.ShapePath$ShadowCompatOperation {
    private final com.google.android.material.shape.ShapePath$PathArcOperation operation;

    public ShapePath$ArcShadowOperation(com.google.android.material.shape.ShapePath$PathArcOperation pathArcOperation) {
        super();
        this.operation = pathArcOperation;
    }

    public void draw(android.graphics.Matrix matrix, com.google.android.material.shadow.ShadowRenderer shadowRenderer, int value, android.graphics.Canvas canvas) {
        com.google.android.material.shape.ShapePath$PathArcOperation pathArcOperation = this.operation;
        float value2 = com.google.android.material.shape.ShapePath$PathArcOperation.access$800(pathArcOperation);
        com.google.android.material.shape.ShapePath$PathArcOperation pathArcOperation2 = this.operation;
        float value3 = com.google.android.material.shape.ShapePath$PathArcOperation.access$900(pathArcOperation2);
        com.google.android.material.shape.ShapePath$PathArcOperation pathArcOperation3 = this.operation;
        float value4 = com.google.android.material.shape.ShapePath$PathArcOperation.access$1000(pathArcOperation3);
        com.google.android.material.shape.ShapePath$PathArcOperation pathArcOperation4 = this.operation;
        float value5 = com.google.android.material.shape.ShapePath$PathArcOperation.access$1100(pathArcOperation4);
        com.google.android.material.shape.ShapePath$PathArcOperation pathArcOperation5 = this.operation;
        float value6 = com.google.android.material.shape.ShapePath$PathArcOperation.access$1200(pathArcOperation5);
        com.google.android.material.shape.ShapePath$PathArcOperation pathArcOperation6 = this.operation;
        float value7 = com.google.android.material.shape.ShapePath$PathArcOperation.access$1300(pathArcOperation6);
        android.graphics.RectF rectF = new android.graphics.RectF(value4, value5, value6, value7);
        shadowRenderer.drawCornerShadow(canvas, matrix, rectF, value, value2, value3);
    }
}
