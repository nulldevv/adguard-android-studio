package com.google.android.material.transition.platform;

/** FitModeEvaluators.java */
class FitModeEvaluators$2 implements com.google.android.material.transition.platform.FitModeEvaluator {
    public FitModeEvaluators$2() {}

    public void applyMask(android.graphics.RectF rectF, float value, com.google.android.material.transition.platform.FitModeResult fitModeResult) {
        float value2 = fitModeResult.currentEndWidth;
        float value3 = fitModeResult.currentStartWidth;
        float value4 = (value2 - value3);
        float value5 = Math.abs(value4);
        float value6 = rectF.left;
        float value7 = (value5 / 2.0f);
        float value8 = (value7 * value);
        float value9 = (value6 + value8);
        rectF.left = value9;
        float value10 = rectF.right;
        float value11 = (value10 - value8);
        rectF.right = value11;
    }

    public com.google.android.material.transition.platform.FitModeResult evaluate(float value, float value2, float value3, float value4, float value5, float value6, float value7) {
        float value8 = com.google.android.material.transition.platform.TransitionUtils.lerp(value5, value7, value2, value3, value, true);
        float value9 = (value8 / value5);
        float value10 = (value8 / value7);
        float value11 = (value4 * value9);
        float value12 = (value6 * value10);
        com.google.android.material.transition.platform.FitModeResult fitModeResult = new com.google.android.material.transition.platform.FitModeResult(value9, value10, value11, value8, value12, value8);
        return fitModeResult;
    }

    public boolean shouldMaskStartBounds(com.google.android.material.transition.platform.FitModeResult fitModeResult) {
        float value = fitModeResult.currentStartWidth;
        float value2 = fitModeResult.currentEndWidth;
        int value3 = (value == value2 ? 0 : value > value2 ? 1 : -1);
        if (value3 <= 0) {
            return false;
        }
        return true;
    }
}
