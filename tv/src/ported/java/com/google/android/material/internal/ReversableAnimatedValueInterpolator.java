package com.google.android.material.internal;

/** ReversableAnimatedValueInterpolator.java */
public class ReversableAnimatedValueInterpolator implements android.animation.TimeInterpolator {
    private final android.animation.TimeInterpolator sourceInterpolator;

    public ReversableAnimatedValueInterpolator(android.animation.TimeInterpolator timeInterpolator) {
        this.sourceInterpolator = timeInterpolator;
    }

    public static android.animation.TimeInterpolator of(boolean flag, android.animation.TimeInterpolator timeInterpolator) {
        if (!flag) {
            com.google.android.material.internal.ReversableAnimatedValueInterpolator reversableAnimatedValueInterpolator = new com.google.android.material.internal.ReversableAnimatedValueInterpolator(timeInterpolator);
            return reversableAnimatedValueInterpolator;
        }
        return timeInterpolator;
    }

    public float getInterpolation(float value) {
        android.animation.TimeInterpolator timeInterpolator = this.sourceInterpolator;
        float value2 = timeInterpolator.getInterpolation(value);
        return (1.0f - value2);
    }
}
