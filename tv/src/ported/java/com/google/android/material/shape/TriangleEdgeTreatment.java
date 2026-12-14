package com.google.android.material.shape;

/** TriangleEdgeTreatment.java */
public class TriangleEdgeTreatment extends com.google.android.material.shape.EdgeTreatment {
    private final boolean inside;
    private final float size;

    public TriangleEdgeTreatment(float value, boolean flag) {
        super();
        this.size = value;
        this.inside = flag;
    }

    public void getEdgePath(float value, float value2, float value3, com.google.android.material.shape.ShapePath shapePath) {
        boolean flag = this.inside;
        if (!flag) {
            float value4 = this.size;
            float value5 = (value4 * value3);
            float value6 = (value2 - value5);
            float value7 = -value4;
            float value8 = (value7 * value3);
            shapePath.lineTo(value6, 0.0f, value2, value8);
            float value9 = this.size;
            float value10 = (value9 * value3);
            float value11 = (value2 + value10);
            shapePath.lineTo(value11, 0.0f, value, 0.0f);
            return;
        }
        float value12 = this.size;
        float value13 = (value12 * value3);
        float value14 = (value2 - value13);
        shapePath.lineTo(value14, 0.0f);
        float value15 = this.size;
        float value16 = (value15 * value3);
        float value17 = (value15 * value3);
        float value18 = (value17 + value2);
        shapePath.lineTo(value2, value16, value18, 0.0f);
        shapePath.lineTo(value, 0.0f);
    }
}
