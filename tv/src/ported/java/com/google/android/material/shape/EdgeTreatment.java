package com.google.android.material.shape;

/** EdgeTreatment.java */
public class EdgeTreatment {
    public EdgeTreatment() {}

    public boolean forceIntersection() {
        return false;
    }

    public void getEdgePath(float value, float value2, float value3, com.google.android.material.shape.ShapePath shapePath) {
        shapePath.lineTo(value, 0.0f);
    }

    public void getEdgePath(float value, float value2, com.google.android.material.shape.ShapePath shapePath) {
        float value3 = (value / 2.0f);
        this.getEdgePath(value, value3, value2, shapePath);
    }
}
