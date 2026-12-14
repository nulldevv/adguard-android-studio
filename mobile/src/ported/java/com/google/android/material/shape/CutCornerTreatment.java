package com.google.android.material.shape;

/** CutCornerTreatment.java */
public class CutCornerTreatment extends com.google.android.material.shape.CornerTreatment {
    float size;

    public CutCornerTreatment() {
        super();
        this.size = -1.0f;
    }

    public CutCornerTreatment(float value) {
        super();
        this.size = value;
    }

    public void getCornerPath(com.google.android.material.shape.ShapePath shapePath, float value, float value2, float value3) {
        float value4 = (value3 * value2);
        float value5 = (180.0f - value);
        shapePath.reset(0.0f, value4, 180.0f, value5);
        double value6 = (double) value;
        double value7 = Math.toRadians(value6);
        double value8 = Math.sin(value7);
        double value9 = (double) value3;
        double value10 = (value8 * value9);
        double value11 = (double) value2;
        double value12 = (value10 * value11);
        float value13 = (float) value12;
        float value14 = (90.0f - value);
        double value15 = (double) value14;
        double value16 = Math.toRadians(value15);
        double value17 = Math.sin(value16);
        double value18 = (value17 * value9);
        double value19 = (value18 * value11);
        float value20 = (float) value19;
        shapePath.lineTo(value13, value20);
    }
}
