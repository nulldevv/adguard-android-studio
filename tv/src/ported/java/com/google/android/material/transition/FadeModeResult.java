package com.google.android.material.transition;

/** FadeModeResult.java */
class FadeModeResult {
    final int endAlpha;
    final boolean endOnTop;
    final int startAlpha;

    private FadeModeResult(int value, int value2, boolean flag) {
        this.startAlpha = value;
        this.endAlpha = value2;
        this.endOnTop = flag;
    }

    public static com.google.android.material.transition.FadeModeResult endOnTop(int value, int value2) {
        return new com.google.android.material.transition.FadeModeResult(value, value2, true);
    }

    public static com.google.android.material.transition.FadeModeResult startOnTop(int value, int value2) {
        return new com.google.android.material.transition.FadeModeResult(value, value2, false);
    }
}
