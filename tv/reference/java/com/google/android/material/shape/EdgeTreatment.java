package com.google.android.material.shape;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class EdgeTreatment {
    public boolean forceIntersection() {
        return false;
    }

    @Deprecated
    public void getEdgePath(float f9, float f10, @NonNull ShapePath shapePath) {
        getEdgePath(f9, f9 / 2.0f, f10, shapePath);
    }

    public void getEdgePath(float f9, float f10, float f11, @NonNull ShapePath shapePath) {
        shapePath.lineTo(f9, 0.0f);
    }
}
