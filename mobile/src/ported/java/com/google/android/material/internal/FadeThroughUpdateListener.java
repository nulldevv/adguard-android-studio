package com.google.android.material.internal;

/** FadeThroughUpdateListener.java */
public class FadeThroughUpdateListener implements android.animation.ValueAnimator.AnimatorUpdateListener {
    private final float[] alphas;
    private final android.view.View fadeInView;
    private final android.view.View fadeOutView;

    public FadeThroughUpdateListener(android.view.View view, android.view.View view2) {
        this.fadeOutView = view;
        this.fadeInView = view2;
        float[] array = new float[2];
        this.alphas = array;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        Object object = valueAnimator.getAnimatedValue();
        Float item = (Float) object;
        float value = item.floatValue();
        float[] array = this.alphas;
        com.google.android.material.internal.FadeThroughUtils.calculateFadeOutAndInAlphas(value, array);
        android.view.View view = this.fadeOutView;
        if (view == null) {
            android.view.View view2 = this.fadeInView;
            if (view2 == null) {
                return;
            }
            float[] array2 = this.alphas;
            float value2 = array2[1];
            view2.setAlpha(value2);
            return;
        }
        float[] array3 = this.alphas;
        float value3 = array3[0];
        view.setAlpha(value3);
        android.view.View view3 = this.fadeInView;
        if (view3 == null) {
            return;
        }
        float[] array4 = this.alphas;
        float value4 = array4[1];
        view3.setAlpha(value4);
    }
}
