package com.google.android.material.color.utilities;

/** ToneDeltaConstraint.java */
public final class ToneDeltaConstraint {
    public final double delta;
    public final com.google.android.material.color.utilities.DynamicColor keepAway;
    public final com.google.android.material.color.utilities.TonePolarity keepAwayPolarity;

    public ToneDeltaConstraint(double value, com.google.android.material.color.utilities.DynamicColor dynamicColor, com.google.android.material.color.utilities.TonePolarity tonePolarity) {
        this.delta = value;
        this.keepAway = dynamicColor;
        this.keepAwayPolarity = tonePolarity;
    }
}
