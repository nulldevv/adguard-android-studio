package com.google.android.material.circularreveal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** CircularRevealCompat.java */
class CircularRevealCompat$1 extends AnimatorListenerAdapter {
    final CircularRevealWidget val$view;

    public CircularRevealCompat$1(CircularRevealWidget val$view) {
        this.val$view = val$view;
    }

    public void onAnimationEnd(Animator animator) {
        this.val$view.destroyCircularRevealCache();
    }

    public void onAnimationStart(Animator animator) {
        this.val$view.buildCircularRevealCache();
    }
}
