package com.google.android.material.shape;

/** CornerTreatment.java */
public class CornerTreatment {
    public CornerTreatment() {}

    public void getCornerPath(float value, float value2, com.google.android.material.shape.ShapePath shapePath) {

    }

    public void getCornerPath(com.google.android.material.shape.ShapePath shapePath, float value, float value2, float value3) {
        this.getCornerPath(value, value2, shapePath);
    }

    public void getCornerPath(com.google.android.material.shape.ShapePath shapePath, float value, float value2, android.graphics.RectF rectF, com.google.android.material.shape.CornerSize cornerSize) {
        float value3 = cornerSize.getCornerSize(rectF);
        this.getCornerPath(shapePath, value, value2, value3);
    }
}
