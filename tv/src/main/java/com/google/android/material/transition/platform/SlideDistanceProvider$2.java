package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/** SlideDistanceProvider.java */
class SlideDistanceProvider$2 extends AnimatorListenerAdapter {
    final float val$originalTranslation;
    final View val$view;

    public SlideDistanceProvider$2(View val$view, float val$originalTranslation) {
        this.val$view = val$view;
        this.val$originalTranslation = val$originalTranslation;
    }

    public void onAnimationEnd(Animator animator) {
        this.val$view.setTranslationY(this.val$originalTranslation);
    }
}
