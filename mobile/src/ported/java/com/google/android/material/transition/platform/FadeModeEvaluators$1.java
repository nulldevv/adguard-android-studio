package com.google.android.material.transition.platform;

/** FadeModeEvaluators.java */
class FadeModeEvaluators$1 implements com.google.android.material.transition.platform.FadeModeEvaluator {
    public FadeModeEvaluators$1() {}

    public com.google.android.material.transition.platform.FadeModeResult evaluate(float value, float value2, float value3, float value4) {
        int value5 = com.google.android.material.transition.platform.TransitionUtils.lerp(0, 255, value2, value3, value);
        return com.google.android.material.transition.platform.FadeModeResult.endOnTop(255, value5);
    }
}
