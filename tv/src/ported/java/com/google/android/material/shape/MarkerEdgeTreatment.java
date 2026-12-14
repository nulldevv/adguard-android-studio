package com.google.android.material.shape;

/** MarkerEdgeTreatment.java */
public final class MarkerEdgeTreatment extends com.google.android.material.shape.EdgeTreatment {
    private final float radius;

    public MarkerEdgeTreatment(float value) {
        super();
        float value2 = (value - 0.0010000000474974513f);
        this.radius = value2;
    }

    public boolean forceIntersection() {
        return true;
    }

    public void getEdgePath(float value, float value2, float value3, com.google.android.material.shape.ShapePath shapePath) {
        float value4 = this.radius;
        double value5 = (double) value4;
        double value6 = Math.sqrt(2.0d);
        double value7 = (value5 * value6);
        double value8 = (value7 / 2.0d);
        float value9 = (float) value8;
        float value10 = this.radius;
        double value11 = (double) value10;
        double value12 = Math.pow(value11, 2.0d);
        double value13 = (double) value9;
        double value14 = Math.pow(value13, 2.0d);
        double value15 = (value12 - value14);
        double value16 = Math.sqrt(value15);
        float value17 = (float) value16;
        float value18 = (value2 - value9);
        float value19 = this.radius;
        double value20 = (double) value19;
        double value21 = Math.sqrt(2.0d);
        double value22 = (value20 * value21);
        float value23 = this.radius;
        double value24 = (double) value23;
        double value25 = (value22 - value24);
        double value26 = -value25;
        float value27 = (float) value26;
        float value28 = (value27 + value17);
        shapePath.reset(value18, value28);
        float value29 = this.radius;
        double value30 = (double) value29;
        double value31 = Math.sqrt(2.0d);
        double value32 = (value30 * value31);
        float value33 = this.radius;
        double value34 = (double) value33;
        double value35 = (value32 - value34);
        double value36 = -value35;
        float value37 = (float) value36;
        shapePath.lineTo(value2, value37);
        float value38 = (value2 + value9);
        float value39 = this.radius;
        double value40 = (double) value39;
        double value41 = Math.sqrt(2.0d);
        double value42 = (value40 * value41);
        float value43 = this.radius;
        double value44 = (double) value43;
        double value45 = (value42 - value44);
        double value46 = -value45;
        float value47 = (float) value46;
        float value48 = (value47 + value17);
        shapePath.lineTo(value38, value48);
    }
}
