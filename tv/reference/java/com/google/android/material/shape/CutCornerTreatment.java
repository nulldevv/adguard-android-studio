package com.google.android.material.shape;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class CutCornerTreatment extends CornerTreatment {
    float size;

    public CutCornerTreatment() {
        this.size = -1.0f;
    }

    @Override // com.google.android.material.shape.CornerTreatment
    public void getCornerPath(@NonNull ShapePath shapePath, float f9, float f10, float f11) {
        shapePath.reset(0.0f, f11 * f10, 180.0f, 180.0f - f9);
        double d9 = f11;
        double d10 = f10;
        shapePath.lineTo((float) (Math.sin(Math.toRadians(f9)) * d9 * d10), (float) (Math.sin(Math.toRadians(90.0f - f9)) * d9 * d10));
    }

    @Deprecated
    public CutCornerTreatment(float f9) {
        this.size = f9;
    }
}
