package com.google.android.material.transition.platform;

/** FadeModeEvaluators.java */
class FadeModeEvaluators$2 implements com.google.android.material.transition.platform.FadeModeEvaluator {
    public FadeModeEvaluators$2() {}

    public com.google.android.material.transition.platform.FadeModeResult evaluate(float value, float value2, float value3, float value4) {
        int value5 = com.google.android.material.transition.platform.TransitionUtils.lerp(255, 0, value2, value3, value);
        return com.google.android.material.transition.platform.FadeModeResult.startOnTop(value5, 255);
    }
}
