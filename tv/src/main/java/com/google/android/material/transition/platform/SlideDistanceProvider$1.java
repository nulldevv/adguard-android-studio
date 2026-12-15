package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/** SlideDistanceProvider.java */
class SlideDistanceProvider$1 extends AnimatorListenerAdapter {
    final float val$originalTranslation;
    final View val$view;

    public SlideDistanceProvider$1(View val$view, float val$originalTranslation) {
        this.val$view = val$view;
        this.val$originalTranslation = val$originalTranslation;
    }

    public void onAnimationEnd(Animator animator) {
        this.val$view.setTranslationX(this.val$originalTranslation);
    }
}
