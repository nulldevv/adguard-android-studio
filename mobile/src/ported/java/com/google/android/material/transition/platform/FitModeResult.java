package com.google.android.material.transition.platform;

/** FitModeResult.java */
class FitModeResult {
    final float currentEndHeight;
    final float currentEndWidth;
    final float currentStartHeight;
    final float currentStartWidth;
    final float endScale;
    final float startScale;

    public FitModeResult(float value, float value2, float value3, float value4, float value5, float value6) {
        this.startScale = value;
        this.endScale = value2;
        this.currentStartWidth = value3;
        this.currentStartHeight = value4;
        this.currentEndWidth = value5;
        this.currentEndHeight = value6;
    }
}
