package com.google.android.material.bottomappbar;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.google.android.material.shape.EdgeTreatment;
import com.google.android.material.shape.ShapePath;

/* JADX INFO: loaded from: classes2.dex */
public class BottomAppBarTopEdgeTreatment extends EdgeTreatment implements Cloneable {
    private static final int ANGLE_LEFT = 180;
    private static final int ANGLE_UP = 270;
    private static final int ARC_HALF = 180;
    private static final int ARC_QUARTER = 90;
    private static final float ROUNDED_CORNER_FAB_OFFSET = 1.75f;
    private float cradleVerticalOffset;
    private float fabCornerSize = -1.0f;
    private float fabDiameter;
    private float fabMargin;
    private float horizontalOffset;
    private float roundedCornerRadius;

    public BottomAppBarTopEdgeTreatment(float f9, float f10, float f11) {
        this.fabMargin = f9;
        this.roundedCornerRadius = f10;
        setCradleVerticalOffset(f11);
        this.horizontalOffset = 0.0f;
    }

    public float getCradleVerticalOffset() {
        return this.cradleVerticalOffset;
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    public void getEdgePath(float f9, float f10, float f11, @NonNull ShapePath shapePath) {
        float f12;
        float f13;
        float f14 = this.fabDiameter;
        if (f14 == 0.0f) {
            shapePath.lineTo(f9, 0.0f);
            return;
        }
        float f15 = ((this.fabMargin * 2.0f) + f14) / 2.0f;
        float f16 = f11 * this.roundedCornerRadius;
        float f17 = f10 + this.horizontalOffset;
        float f18 = (this.cradleVerticalOffset * f11) + ((1.0f - f11) * f15);
        if (f18 / f15 >= 1.0f) {
            shapePath.lineTo(f9, 0.0f);
            return;
        }
        float f19 = this.fabCornerSize;
        float f20 = f19 * f11;
        boolean z9 = f19 == -1.0f || Math.abs((f19 * 2.0f) - f14) < 0.1f;
        if (z9) {
            f12 = f18;
            f13 = 0.0f;
        } else {
            f13 = ROUNDED_CORNER_FAB_OFFSET;
            f12 = 0.0f;
        }
        float f21 = f15 + f16;
        float f22 = f12 + f16;
        float fSqrt = (float) Math.sqrt((f21 * f21) - (f22 * f22));
        float f23 = f17 - fSqrt;
        float f24 = f17 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f22));
        float f25 = (90.0f - degrees) + f13;
        shapePath.lineTo(f23, 0.0f);
        float f26 = f16 * 2.0f;
        shapePath.addArc(f23 - f16, 0.0f, f23 + f16, f26, 270.0f, degrees);
        if (z9) {
            shapePath.addArc(f17 - f15, (-f15) - f12, f17 + f15, f15 - f12, 180.0f - f25, (f25 * 2.0f) - 180.0f);
        } else {
            float f27 = this.fabMargin;
            float f28 = f20 * 2.0f;
            float f29 = f17 - f15;
            shapePath.addArc(f29, -(f20 + f27), f29 + f27 + f28, f27 + f20, 180.0f - f25, ((f25 * 2.0f) - 180.0f) / 2.0f);
            float f30 = f17 + f15;
            float f31 = this.fabMargin;
            shapePath.lineTo(f30 - ((f31 / 2.0f) + f20), f31 + f20);
            float f32 = this.fabMargin;
            shapePath.addArc(f30 - (f28 + f32), -(f20 + f32), f30, f32 + f20, 90.0f, f25 - 90.0f);
        }
        shapePath.addArc(f24 - f16, 0.0f, f24 + f16, f26, 270.0f - degrees, degrees);
        shapePath.lineTo(f9, 0.0f);
    }

    public float getFabCornerRadius() {
        return this.fabCornerSize;
    }

    public float getFabCradleMargin() {
        return this.fabMargin;
    }

    public float getFabCradleRoundedCornerRadius() {
        return this.roundedCornerRadius;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public float getFabDiameter() {
        return this.fabDiameter;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public float getHorizontalOffset() {
        return this.horizontalOffset;
    }

    public void setCradleVerticalOffset(@FloatRange(from = 0.0d) float f9) {
        if (f9 < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.cradleVerticalOffset = f9;
    }

    public void setFabCornerSize(float f9) {
        this.fabCornerSize = f9;
    }

    public void setFabCradleMargin(float f9) {
        this.fabMargin = f9;
    }

    public void setFabCradleRoundedCornerRadius(float f9) {
        this.roundedCornerRadius = f9;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setFabDiameter(float f9) {
        this.fabDiameter = f9;
    }

    public void setHorizontalOffset(float f9) {
        this.horizontalOffset = f9;
    }
}
