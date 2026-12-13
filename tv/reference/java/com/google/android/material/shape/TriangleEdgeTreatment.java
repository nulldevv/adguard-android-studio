package com.google.android.material.shape;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class TriangleEdgeTreatment extends EdgeTreatment {
    private final boolean inside;
    private final float size;

    public TriangleEdgeTreatment(float f9, boolean z9) {
        this.size = f9;
        this.inside = z9;
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    public void getEdgePath(float f9, float f10, float f11, @NonNull ShapePath shapePath) {
        if (!this.inside) {
            float f12 = this.size;
            shapePath.lineTo(f10 - (f12 * f11), 0.0f, f10, (-f12) * f11);
            shapePath.lineTo(f10 + (this.size * f11), 0.0f, f9, 0.0f);
        } else {
            shapePath.lineTo(f10 - (this.size * f11), 0.0f);
            float f13 = this.size;
            shapePath.lineTo(f10, f13 * f11, (f13 * f11) + f10, 0.0f);
            shapePath.lineTo(f9, 0.0f);
        }
    }
}
