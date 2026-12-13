package com.google.android.material.shape;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class RoundedCornerTreatment extends CornerTreatment {
    float radius;

    public RoundedCornerTreatment() {
        this.radius = -1.0f;
    }

    @Override // com.google.android.material.shape.CornerTreatment
    public void getCornerPath(@NonNull ShapePath shapePath, float f9, float f10, float f11) {
        shapePath.reset(0.0f, f11 * f10, 180.0f, 180.0f - f9);
        float f12 = f11 * 2.0f * f10;
        shapePath.addArc(0.0f, 0.0f, f12, f12, 180.0f, f9);
    }

    @Deprecated
    public RoundedCornerTreatment(float f9) {
        this.radius = f9;
    }
}
