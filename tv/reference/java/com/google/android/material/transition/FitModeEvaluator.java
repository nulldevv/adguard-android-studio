package com.google.android.material.transition;

import android.graphics.RectF;

/* JADX INFO: loaded from: classes2.dex */
interface FitModeEvaluator {
    void applyMask(RectF rectF, float f9, FitModeResult fitModeResult);

    FitModeResult evaluate(float f9, float f10, float f11, float f12, float f13, float f14, float f15);

    boolean shouldMaskStartBounds(FitModeResult fitModeResult);
}
