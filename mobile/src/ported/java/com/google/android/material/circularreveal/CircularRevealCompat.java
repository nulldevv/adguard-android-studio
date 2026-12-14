package com.google.android.material.circularreveal;

/** CircularRevealCompat.java */
public final class CircularRevealCompat {
    private CircularRevealCompat() {}

    public static android.animation.Animator createCircularReveal(com.google.android.material.circularreveal.CircularRevealWidget circularRevealWidget, float value, float value2, float value3) {
        android.util.Property property = com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealProperty.CIRCULAR_REVEAL;
        android.animation.TypeEvaluator typeEvaluator = com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealEvaluator.CIRCULAR_REVEAL;
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo = new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo(value, value2, value3);
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo[] array = new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo[] {revealInfo};
        android.animation.ObjectAnimator objectAnimator = android.animation.ObjectAnimator.ofObject((Object) circularRevealWidget, property, typeEvaluator, (Object[]) array);
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo2 = circularRevealWidget.getRevealInfo();
        if (revealInfo2 == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
            throw illegalStateException;
        }
        float value4 = revealInfo2.radius;
        android.view.View view = (android.view.View) circularRevealWidget;
        int value5 = (int) value;
        int value6 = (int) value2;
        android.animation.Animator animator = android.view.ViewAnimationUtils.createCircularReveal(view, value5, value6, value4, value3);
        android.animation.AnimatorSet animatorSet = new android.animation.AnimatorSet();
        android.animation.Animator[] array2 = new android.animation.Animator[2];
        array2[0] = objectAnimator;
        array2[1] = animator;
        animatorSet.playTogether(array2);
        return animatorSet;
    }

    public static android.animation.Animator createCircularReveal(com.google.android.material.circularreveal.CircularRevealWidget circularRevealWidget, float value, float value2, float value3, float value4) {
        android.util.Property property = com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealProperty.CIRCULAR_REVEAL;
        android.animation.TypeEvaluator typeEvaluator = com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealEvaluator.CIRCULAR_REVEAL;
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo = new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo(value, value2, value3);
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo2 = new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo(value, value2, value4);
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo[] array = new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo[] {revealInfo, revealInfo2};
        android.animation.ObjectAnimator objectAnimator = android.animation.ObjectAnimator.ofObject((Object) circularRevealWidget, property, typeEvaluator, (Object[]) array);
        android.view.View view = (android.view.View) circularRevealWidget;
        int value5 = (int) value;
        int value6 = (int) value2;
        android.animation.Animator animator = android.view.ViewAnimationUtils.createCircularReveal(view, value5, value6, value3, value4);
        android.animation.AnimatorSet animatorSet = new android.animation.AnimatorSet();
        android.animation.Animator[] array2 = new android.animation.Animator[2];
        array2[0] = objectAnimator;
        array2[1] = animator;
        animatorSet.playTogether(array2);
        return animatorSet;
    }

    public static android.animation.Animator.AnimatorListener createCircularRevealListener(com.google.android.material.circularreveal.CircularRevealWidget circularRevealWidget) {
        com.google.android.material.circularreveal.CircularRevealCompat$1 item = new com.google.android.material.circularreveal.CircularRevealCompat$1(circularRevealWidget);
        return item;
    }
}
