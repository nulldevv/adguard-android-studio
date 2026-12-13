package com.google.android.material.carousel;

import android.graphics.RectF;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.color.utilities.Contrast;

/* JADX INFO: loaded from: classes3.dex */
interface Maskable {
    @NonNull
    RectF getMaskRectF();

    @FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN)
    float getMaskXPercentage();

    void setMaskXPercentage(@FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN) float f10);

    void setOnMaskChangedListener(@Nullable OnMaskChangedListener onMaskChangedListener);
}
