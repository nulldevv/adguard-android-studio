package com.google.android.material.animation;

/** ImageMatrixProperty.java */
public class ImageMatrixProperty extends android.util.Property {
    private final android.graphics.Matrix matrix;

    public ImageMatrixProperty() {
        super(android.graphics.Matrix.class, "imageMatrixProperty");
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        this.matrix = matrix;
    }

    public android.graphics.Matrix get(android.widget.ImageView imageView) {
        android.graphics.Matrix matrix2 = this.matrix;
        android.graphics.Matrix matrix3 = imageView.getImageMatrix();
        matrix2.set(matrix3);
        return this.matrix;
    }

    public Object get(Object object) {
        android.widget.ImageView imageView = (android.widget.ImageView) object;
        android.graphics.Matrix matrix = this.get(imageView);
        return matrix;
    }

    public void set(android.widget.ImageView imageView, android.graphics.Matrix matrix) {
        imageView.setImageMatrix(matrix);
    }

    public void set(Object object, Object object2) {
        android.widget.ImageView imageView = (android.widget.ImageView) object;
        android.graphics.Matrix matrix = (android.graphics.Matrix) object2;
        this.set(imageView, matrix);
    }
}
