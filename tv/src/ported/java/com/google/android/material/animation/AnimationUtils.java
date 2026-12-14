package com.google.android.material.animation;

/** AnimationUtils.java */
public class AnimationUtils {
    public static final android.animation.TimeInterpolator DECELERATE_INTERPOLATOR;
    public static final android.animation.TimeInterpolator FAST_OUT_LINEAR_IN_INTERPOLATOR;
    public static final android.animation.TimeInterpolator FAST_OUT_SLOW_IN_INTERPOLATOR;
    public static final android.animation.TimeInterpolator LINEAR_INTERPOLATOR;
    public static final android.animation.TimeInterpolator LINEAR_OUT_SLOW_IN_INTERPOLATOR;

    static {
        android.view.animation.LinearInterpolator linearInterpolator = new android.view.animation.LinearInterpolator();
        LINEAR_INTERPOLATOR = linearInterpolator;
        androidx.interpolator.view.animation.FastOutSlowInInterpolator fastOutSlowInInterpolator = new androidx.interpolator.view.animation.FastOutSlowInInterpolator();
        FAST_OUT_SLOW_IN_INTERPOLATOR = fastOutSlowInInterpolator;
        androidx.interpolator.view.animation.FastOutLinearInInterpolator fastOutLinearInInterpolator = new androidx.interpolator.view.animation.FastOutLinearInInterpolator();
        FAST_OUT_LINEAR_IN_INTERPOLATOR = fastOutLinearInInterpolator;
        androidx.interpolator.view.animation.LinearOutSlowInInterpolator linearOutSlowInInterpolator = new androidx.interpolator.view.animation.LinearOutSlowInInterpolator();
        LINEAR_OUT_SLOW_IN_INTERPOLATOR = linearOutSlowInInterpolator;
        android.view.animation.DecelerateInterpolator decelerateInterpolator = new android.view.animation.DecelerateInterpolator();
        DECELERATE_INTERPOLATOR = decelerateInterpolator;
    }

    public AnimationUtils() {}

    public static float lerp(float value, float value2, float value3) {
        float value4 = (value2 - value);
        float value5 = (value3 * value4);
        return (value + value5);
    }

    public static float lerp(float value, float value2, float value3, float value4, float value5) {
        int value6 = (value5 == value3 ? 0 : value5 < value3 ? -1 : 1);
        if (value6 > 0) {
            int value7 = (value5 == value4 ? 0 : value5 > value4 ? 1 : -1);
            if (value7 < 0) {
                float value8 = (value5 - value3);
                float value9 = (value4 - value3);
                float value10 = (value8 / value9);
                return com.google.android.material.animation.AnimationUtils.lerp(value, value2, value10);
            }
            return value2;
        }
        return value;
    }

    public static int lerp(int value, int value2, float value3) {
        int value4 = (value2 - value);
        float value5 = (float) value4;
        float value6 = (value3 * value5);
        int value7 = Math.round(value6);
        return (value + value7);
    }
}
