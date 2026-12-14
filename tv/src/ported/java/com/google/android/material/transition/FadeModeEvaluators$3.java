package com.google.android.material.transition;

/** FadeModeEvaluators.java */
class FadeModeEvaluators$3 implements com.google.android.material.transition.FadeModeEvaluator {
    public FadeModeEvaluators$3() {}

    public com.google.android.material.transition.FadeModeResult evaluate(float value, float value2, float value3, float value4) {
        int value5 = com.google.android.material.transition.TransitionUtils.lerp(255, 0, value2, value3, value);
        int value6 = com.google.android.material.transition.TransitionUtils.lerp(0, 255, value2, value3, value);
        return com.google.android.material.transition.FadeModeResult.startOnTop(value5, value6);
    }
}
