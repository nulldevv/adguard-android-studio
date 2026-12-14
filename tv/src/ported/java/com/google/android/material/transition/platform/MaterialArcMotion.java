package com.google.android.material.transition.platform;

/** MaterialArcMotion.java */
public final class MaterialArcMotion extends android.transition.PathMotion {
    public MaterialArcMotion() {
        super();
    }

    private static android.graphics.PointF getControlPoint(float value, float value2, float value3, float value4) {
        int value5 = (value2 == value4 ? 0 : value2 > value4 ? 1 : -1);
        if (value5 <= 0) {
            return new android.graphics.PointF(value, value4);
        }
        return new android.graphics.PointF(value3, value2);
    }

    public android.graphics.Path getPath(float value, float value2, float value3, float value4) {
        android.graphics.Path path = new android.graphics.Path();
        path.moveTo(value, value2);
        android.graphics.PointF pointF = com.google.android.material.transition.platform.MaterialArcMotion.getControlPoint(value, value2, value3, value4);
        float value5 = pointF.x;
        float value6 = pointF.y;
        path.quadTo(value5, value6, value3, value4);
        return path;
    }
}
