package com.google.android.material.shape;

/** RoundedCornerTreatment.java */
public class RoundedCornerTreatment extends com.google.android.material.shape.CornerTreatment {
    float radius;

    public RoundedCornerTreatment() {
        super();
        this.radius = -1.0f;
    }

    public RoundedCornerTreatment(float value) {
        super();
        this.radius = value;
    }

    public void getCornerPath(com.google.android.material.shape.ShapePath shapePath, float value, float value2, float value3) {
        float value4 = (value3 * value2);
        float value5 = (180.0f - value);
        shapePath.reset(0.0f, value4, 180.0f, value5);
        float value6 = (value3 * 2.0f);
        float value7 = (value6 * value2);
        shapePath.addArc(0.0f, 0.0f, value7, value7, 180.0f, value);
    }
}
