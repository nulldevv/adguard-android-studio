package com.google.android.material.shape;

/** ShapePath.java */
public class ShapePath$PathCubicOperation extends com.google.android.material.shape.ShapePath$PathOperation {
    private float controlX1;
    private float controlX2;
    private float controlY1;
    private float controlY2;
    private float endX;
    private float endY;

    public ShapePath$PathCubicOperation(float value, float value2, float value3, float value4, float value5, float value6) {
        super();
        this.setControlX1(value);
        this.setControlY1(value2);
        this.setControlX2(value3);
        this.setControlY2(value4);
        this.setEndX(value5);
        this.setEndY(value6);
    }

    private float getControlX1() {
        return this.controlX1;
    }

    private float getControlX2() {
        return this.controlX2;
    }

    private float getControlY1() {
        return this.controlY1;
    }

    private float getControlY2() {
        return this.controlY1;
    }

    private float getEndX() {
        return this.endX;
    }

    private float getEndY() {
        return this.endY;
    }

    private void setControlX1(float value) {
        this.controlX1 = value;
    }

    private void setControlX2(float value) {
        this.controlX2 = value;
    }

    private void setControlY1(float value) {
        this.controlY1 = value;
    }

    private void setControlY2(float value) {
        this.controlY2 = value;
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
        float value = this.controlX1;
        float value2 = this.controlY1;
        float value3 = this.controlX2;
        float value4 = this.controlY2;
        float value5 = this.endX;
        float value6 = this.endY;
        path.cubicTo(value, value2, value3, value4, value5, value6);
        path.transform(matrix);
    }
}
