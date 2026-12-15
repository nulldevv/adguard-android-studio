package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.google.android.material.shape.ShapePath$PathOperation;

/** ShapePath.java */
public class ShapePath$PathArcOperation extends ShapePath$PathOperation {
    private static final RectF rectF = new RectF();
    public float bottom;
    public float left;
    public float right;
    public float startAngle;
    public float sweepAngle;
    public float top;

    public ShapePath$PathArcOperation(float amount, float amount2, float amount3, float amount4) {
        this.setLeft(amount);
        this.setTop(amount2);
        this.setRight(amount3);
        this.setBottom(amount4);
    }

    public static float access$1000(ShapePath$PathArcOperation pathArcOperation) {
        return pathArcOperation.getLeft();
    }

    public static float access$1100(ShapePath$PathArcOperation pathArcOperation) {
        return pathArcOperation.getTop();
    }

    public static float access$1200(ShapePath$PathArcOperation pathArcOperation) {
        return pathArcOperation.getRight();
    }

    public static float access$1300(ShapePath$PathArcOperation pathArcOperation) {
        return pathArcOperation.getBottom();
    }

    public static void access$600(ShapePath$PathArcOperation pathArcOperation, float amount) {
        pathArcOperation.setStartAngle(amount);
    }

    public static void access$700(ShapePath$PathArcOperation pathArcOperation, float amount) {
        pathArcOperation.setSweepAngle(amount);
    }

    public static float access$800(ShapePath$PathArcOperation pathArcOperation) {
        return pathArcOperation.getStartAngle();
    }

    public static float access$900(ShapePath$PathArcOperation pathArcOperation) {
        return pathArcOperation.getSweepAngle();
    }

    private float getBottom() {
        return this.bottom;
    }

    private float getLeft() {
        return this.left;
    }

    private float getRight() {
        return this.right;
    }

    private float getStartAngle() {
        return this.startAngle;
    }

    private float getSweepAngle() {
        return this.sweepAngle;
    }

    private float getTop() {
        return this.top;
    }

    private void setBottom(float bottom) {
        this.bottom = bottom;
    }

    private void setLeft(float left) {
        this.left = left;
    }

    private void setRight(float right) {
        this.right = right;
    }

    private void setStartAngle(float startAngle) {
        this.startAngle = startAngle;
    }

    private void setSweepAngle(float sweepAngle) {
        this.sweepAngle = sweepAngle;
    }

    private void setTop(float top) {
        this.top = top;
    }

    public void applyToPath(Matrix matrix, Path path) {
        Matrix matrix2 = super.matrix;
        matrix.invert(matrix2);
        path.transform(matrix2);
        RectF rectF2 = rectF;
        rectF2.set(this.getLeft(), this.getTop(), this.getRight(), this.getBottom());
        path.arcTo(rectF2, this.getStartAngle(), this.getSweepAngle(), false);
        path.transform(matrix);
    }
}
