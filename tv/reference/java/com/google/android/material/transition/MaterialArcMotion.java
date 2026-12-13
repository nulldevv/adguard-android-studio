package com.google.android.material.transition;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.transition.PathMotion;

/* JADX INFO: loaded from: classes2.dex */
public final class MaterialArcMotion extends PathMotion {
    private static PointF getControlPoint(float f9, float f10, float f11, float f12) {
        return f10 > f12 ? new PointF(f11, f10) : new PointF(f9, f12);
    }

    @Override // androidx.transition.PathMotion
    @NonNull
    public Path getPath(float f9, float f10, float f11, float f12) {
        Path path = new Path();
        path.moveTo(f9, f10);
        PointF controlPoint = getControlPoint(f9, f10, f11, f12);
        path.quadTo(controlPoint.x, controlPoint.y, f11, f12);
        return path;
    }
}
