package com.google.android.material.shape;

/** ShapePath.java */
public class ShapePath$PathQuadOperation extends com.google.android.material.shape.ShapePath$PathOperation {
    public float controlX;
    public float controlY;
    public float endX;
    public float endY;

    public ShapePath$PathQuadOperation() {
        super();
    }

    public static void access$200(com.google.android.material.shape.ShapePath$PathQuadOperation pathQuadOperation, float value) {
        pathQuadOperation.setControlX(value);
    }

    public static void access$300(com.google.android.material.shape.ShapePath$PathQuadOperation pathQuadOperation, float value) {
        pathQuadOperation.setControlY(value);
    }

    public static void access$400(com.google.android.material.shape.ShapePath$PathQuadOperation pathQuadOperation, float value) {
        pathQuadOperation.setEndX(value);
    }

    public static void access$500(com.google.android.material.shape.ShapePath$PathQuadOperation pathQuadOperation, float value) {
        pathQuadOperation.setEndY(value);
    }

    private float getControlX() {
        return this.controlX;
    }

    private float getControlY() {
        return this.controlY;
    }

    private float getEndX() {
        return this.endX;
    }

    private float getEndY() {
        return this.endY;
    }

    private void setControlX(float value) {
        this.controlX = value;
    }

    private void setControlY(float value) {
        this.controlY = value;
    }

    private void setEndX(float value) {
        this.endX = value;
    }

    private void setEndY(float value) {
        this.endY = value;
    }

    public void applyToPath(android.graphics.Matrix matrix, android.graphics.Path path) {
        android.graphics.Matrix matrix2 = this.matrix;
        matrix.invert(matrix2);
        path.transform(matrix2);
        float value = this.getControlX();
        float value2 = this.getControlY();
        float value3 = this.getEndX();
        float value4 = this.getEndY();
        path.quadTo(value, value2, value3, value4);
        path.transform(matrix);
    }
}
