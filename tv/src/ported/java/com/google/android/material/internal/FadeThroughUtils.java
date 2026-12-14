package com.google.android.material.internal;

/** FadeThroughUtils.java */
final class FadeThroughUtils {
    static final float THRESHOLD_ALPHA = 0.5f;

    private FadeThroughUtils() {}

    public static void calculateFadeOutAndInAlphas(float value, float[] array) {
        int value2 = (value == 0.5f ? 0 : value < 0.5f ? -1 : 1);
        if (value2 > 0) {
            array[0] = 0.0f;
            float value3 = (value * 2.0f);
            float value4 = (value3 - 1.0f);
            array[1] = value4;
            return;
        }
        float value5 = (value * 2.0f);
        float value6 = (1.0f - value5);
        array[0] = value6;
        array[1] = 0.0f;
    }
}
