package com.google.android.material.shape;

/** ShapePath.java */
abstract class ShapePath$ShadowCompatOperation {
    static final android.graphics.Matrix IDENTITY_MATRIX;
    final android.graphics.Matrix renderMatrix;

    static {
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        IDENTITY_MATRIX = matrix;
    }

    public ShapePath$ShadowCompatOperation() {
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        this.renderMatrix = matrix;
    }

    public abstract void draw(android.graphics.Matrix matrix, com.google.android.material.shadow.ShadowRenderer shadowRenderer, int value, android.graphics.Canvas canvas);

    public final void draw(com.google.android.material.shadow.ShadowRenderer shadowRenderer, int value, android.graphics.Canvas canvas) {
        android.graphics.Matrix matrix = com.google.android.material.shape.ShapePath$ShadowCompatOperation.IDENTITY_MATRIX;
        this.draw(matrix, shadowRenderer, value, canvas);
    }
}
