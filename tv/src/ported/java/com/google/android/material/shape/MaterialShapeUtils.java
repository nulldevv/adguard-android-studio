package com.google.android.material.shape;

/** MaterialShapeUtils.java */
public class MaterialShapeUtils {
    private MaterialShapeUtils() {}

    public static com.google.android.material.shape.CornerTreatment createCornerTreatment(int value) {
        if (value == 0) {
            com.google.android.material.shape.RoundedCornerTreatment roundedCornerTreatment = new com.google.android.material.shape.RoundedCornerTreatment();
            return roundedCornerTreatment;
        }
        if (value == 1) {
            com.google.android.material.shape.CutCornerTreatment cutCornerTreatment = new com.google.android.material.shape.CutCornerTreatment();
            return cutCornerTreatment;
        }
        return com.google.android.material.shape.MaterialShapeUtils.createDefaultCornerTreatment();
    }

    public static com.google.android.material.shape.CornerTreatment createDefaultCornerTreatment() {
        com.google.android.material.shape.RoundedCornerTreatment roundedCornerTreatment = new com.google.android.material.shape.RoundedCornerTreatment();
        return roundedCornerTreatment;
    }

    public static com.google.android.material.shape.EdgeTreatment createDefaultEdgeTreatment() {
        return new com.google.android.material.shape.EdgeTreatment();
    }

    public static void setElevation(android.view.View view, float value) {
        android.graphics.drawable.Drawable drawable = view.getBackground();
        boolean flag = drawable instanceof com.google.android.material.shape.MaterialShapeDrawable;
        if (!flag) {
            return;
        }
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable = (com.google.android.material.shape.MaterialShapeDrawable) drawable;
        materialShapeDrawable.setElevation(value);
    }

    public static void setParentAbsoluteElevation(android.view.View view) {
        android.graphics.drawable.Drawable drawable = view.getBackground();
        boolean flag = drawable instanceof com.google.android.material.shape.MaterialShapeDrawable;
        if (!flag) {
            return;
        }
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable = (com.google.android.material.shape.MaterialShapeDrawable) drawable;
        com.google.android.material.shape.MaterialShapeUtils.setParentAbsoluteElevation(view, materialShapeDrawable);
    }

    public static void setParentAbsoluteElevation(android.view.View view, com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable) {
        boolean flag = materialShapeDrawable.isElevationOverlayEnabled();
        if (!flag) {
            return;
        }
        float value = com.google.android.material.internal.ViewUtils.getParentAbsoluteElevation(view);
        materialShapeDrawable.setParentAbsoluteElevation(value);
    }
}
