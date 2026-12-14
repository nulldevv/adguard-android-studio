package com.google.android.material.shape;

/** ShapePath.java */
public abstract class ShapePath$PathOperation {
    protected final android.graphics.Matrix matrix;

    public ShapePath$PathOperation() {
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        this.matrix = matrix;
    }

    public abstract void applyToPath(android.graphics.Matrix matrix, android.graphics.Path path);
}
