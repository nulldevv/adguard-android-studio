package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/** ScaleProvider.java */
class ScaleProvider$1 extends AnimatorListenerAdapter {
    final float val$originalScaleX;
    final float val$originalScaleY;
    final View val$view;

    public ScaleProvider$1(View val$view, float val$originalScaleX, float val$originalScaleY) {
        this.val$view = val$view;
        this.val$originalScaleX = val$originalScaleX;
        this.val$originalScaleY = val$originalScaleY;
    }

    public void onAnimationEnd(Animator animator) {
        this.val$view.setScaleX(this.val$originalScaleX);
        this.val$view.setScaleY(this.val$originalScaleY);
    }
}
