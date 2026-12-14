package com.google.android.material.transition.platform;

/** FadeThroughProvider.java */
class FadeThroughProvider$1 implements android.animation.ValueAnimator.AnimatorUpdateListener {
    final float val$endFraction;
    final float val$endValue;
    final float val$startFraction;
    final float val$startValue;
    final android.view.View val$view;

    public FadeThroughProvider$1(android.view.View view, float value, float value2, float value3, float value4) {
        this.val$view = view;
        this.val$startValue = value;
        this.val$endValue = value2;
        this.val$startFraction = value3;
        this.val$endFraction = value4;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        Object object = valueAnimator.getAnimatedValue();
        Float item = (Float) object;
        float value = item.floatValue();
        android.view.View view = this.val$view;
        float value2 = this.val$startValue;
        float value3 = this.val$endValue;
        float value4 = this.val$startFraction;
        float value5 = this.val$endFraction;
        float value6 = com.google.android.material.transition.platform.TransitionUtils.lerp(value2, value3, value4, value5, value);
        view.setAlpha(value6);
    }
}
