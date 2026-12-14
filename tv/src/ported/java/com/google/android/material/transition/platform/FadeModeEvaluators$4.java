package com.google.android.material.transition.platform;

/** FadeModeEvaluators.java */
class FadeModeEvaluators$4 implements com.google.android.material.transition.platform.FadeModeEvaluator {
    public FadeModeEvaluators$4() {}

    public com.google.android.material.transition.platform.FadeModeResult evaluate(float value, float value2, float value3, float value4) {
        float value5 = (value3 - value2);
        float value6 = (value5 * value4);
        float value7 = (value6 + value2);
        int value8 = com.google.android.material.transition.platform.TransitionUtils.lerp(255, 0, value2, value7, value);
        int value9 = com.google.android.material.transition.platform.TransitionUtils.lerp(0, 255, value7, value3, value);
        return com.google.android.material.transition.platform.FadeModeResult.startOnTop(value8, value9);
    }
}
