package com.google.android.material.transition;

/* JADX INFO: loaded from: classes2.dex */
class FitModeResult {
    final float currentEndHeight;
    final float currentEndWidth;
    final float currentStartHeight;
    final float currentStartWidth;
    final float endScale;
    final float startScale;

    public FitModeResult(float f9, float f10, float f11, float f12, float f13, float f14) {
        this.startScale = f9;
        this.endScale = f10;
        this.currentStartWidth = f11;
        this.currentStartHeight = f12;
        this.currentEndWidth = f13;
        this.currentEndHeight = f14;
    }
}
