package com.google.android.material.shape;

/** OffsetEdgeTreatment.java */
public final class OffsetEdgeTreatment extends com.google.android.material.shape.EdgeTreatment {
    private final float offset;
    private final com.google.android.material.shape.EdgeTreatment other;

    public OffsetEdgeTreatment(com.google.android.material.shape.EdgeTreatment edgeTreatment, float value) {
        super();
        this.other = edgeTreatment;
        this.offset = value;
    }

    public boolean forceIntersection() {
        com.google.android.material.shape.EdgeTreatment edgeTreatment = this.other;
        return edgeTreatment.forceIntersection();
    }

    public void getEdgePath(float value, float value2, float value3, com.google.android.material.shape.ShapePath shapePath) {
        com.google.android.material.shape.EdgeTreatment edgeTreatment = this.other;
        float value4 = this.offset;
        float value5 = (value2 - value4);
        edgeTreatment.getEdgePath(value, value5, value3, shapePath);
    }
}
