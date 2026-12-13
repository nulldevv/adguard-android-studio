package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class ToneDeltaConstraint {
    public final double delta;
    public final DynamicColor keepAway;
    public final TonePolarity keepAwayPolarity;

    public ToneDeltaConstraint(double d10, DynamicColor dynamicColor, TonePolarity tonePolarity) {
        this.delta = d10;
        this.keepAway = dynamicColor;
        this.keepAwayPolarity = tonePolarity;
    }
}
