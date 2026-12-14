package com.google.android.material.transition;

/** FadeModeEvaluators.java */
class FadeModeEvaluators$1 implements com.google.android.material.transition.FadeModeEvaluator {
    public FadeModeEvaluators$1() {}

    public com.google.android.material.transition.FadeModeResult evaluate(float value, float value2, float value3, float value4) {
        int value5 = com.google.android.material.transition.TransitionUtils.lerp(0, 255, value2, value3, value);
        return com.google.android.material.transition.FadeModeResult.endOnTop(255, value5);
    }
}
