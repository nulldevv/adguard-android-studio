package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/** FadeThroughProvider.java */
class FadeThroughProvider$2 extends AnimatorListenerAdapter {
    final float val$originalAlpha;
    final View val$view;

    public FadeThroughProvider$2(View val$view, float val$originalAlpha) {
        this.val$view = val$view;
        this.val$originalAlpha = val$originalAlpha;
    }

    public void onAnimationEnd(Animator animator) {
        this.val$view.setAlpha(this.val$originalAlpha);
    }
}
