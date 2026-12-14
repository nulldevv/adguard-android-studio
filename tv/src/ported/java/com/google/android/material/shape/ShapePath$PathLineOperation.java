package com.google.android.material.shape;

/** ShapePath.java */
public class ShapePath$PathLineOperation extends com.google.android.material.shape.ShapePath$PathOperation {
    private float x;
    private float y;

    public ShapePath$PathLineOperation() {
        super();
    }

    public static float access$000(com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation) {
        return pathLineOperation.x;
    }

    public static float access$002(com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation, float value) {
        pathLineOperation.x = value;
        return value;
    }

    public static float access$100(com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation) {
        return pathLineOperation.y;
    }

    public static float access$102(com.google.android.material.shape.ShapePath$PathLineOperation pathLineOperation, float value) {
        pathLineOperation.y = value;
        return value;
    }

    public void applyToPath(android.graphics.Matrix matrix, android.graphics.Path path) {
        android.graphics.Matrix matrix2 = this.matrix;
        matrix.invert(matrix2);
        path.transform(matrix2);
        float value = this.x;
        float value2 = this.y;
        path.lineTo(value, value2);
        path.transform(matrix);
    }
}
