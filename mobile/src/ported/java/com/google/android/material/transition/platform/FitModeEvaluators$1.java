package com.google.android.material.transition.platform;

/** FitModeEvaluators.java */
class FitModeEvaluators$1 implements com.google.android.material.transition.platform.FitModeEvaluator {
    public FitModeEvaluators$1() {}

    public void applyMask(android.graphics.RectF rectF, float value, com.google.android.material.transition.platform.FitModeResult fitModeResult) {
        float value2 = fitModeResult.currentEndHeight;
        float value3 = fitModeResult.currentStartHeight;
        float value4 = (value2 - value3);
        float value5 = Math.abs(value4);
        float value6 = rectF.bottom;
        float value7 = (value5 * value);
        float value8 = (value6 - value7);
        rectF.bottom = value8;
    }

    public com.google.android.material.transition.platform.FitModeResult evaluate(float value, float value2, float value3, float value4, float value5, float value6, float value7) {
        float value8 = com.google.android.material.transition.platform.TransitionUtils.lerp(value4, value6, value2, value3, value, true);
        float value9 = (value8 / value4);
        float value10 = (value8 / value6);
        float value11 = (value5 * value9);
        float value12 = (value7 * value10);
        com.google.android.material.transition.platform.FitModeResult fitModeResult = new com.google.android.material.transition.platform.FitModeResult(value9, value10, value8, value11, value8, value12);
        return fitModeResult;
    }

    public boolean shouldMaskStartBounds(com.google.android.material.transition.platform.FitModeResult fitModeResult) {
        float value = fitModeResult.currentStartHeight;
        float value2 = fitModeResult.currentEndHeight;
        int value3 = (value == value2 ? 0 : value > value2 ? 1 : -1);
        if (value3 <= 0) {
            return false;
        }
        return true;
    }
}
