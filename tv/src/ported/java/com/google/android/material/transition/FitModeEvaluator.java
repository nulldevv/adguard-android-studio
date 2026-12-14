package com.google.android.material.transition;

/** FitModeEvaluator.java */
interface FitModeEvaluator {
    void applyMask(android.graphics.RectF rectF, float value, com.google.android.material.transition.FitModeResult fitModeResult);

    com.google.android.material.transition.FitModeResult evaluate(float value, float value2, float value3, float value4, float value5, float value6, float value7);

    boolean shouldMaskStartBounds(com.google.android.material.transition.FitModeResult fitModeResult);
}
