package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback;

/** CircularIndeterminateAnimatorDelegate.java */
class CircularIndeterminateAnimatorDelegate$2 extends AnimatorListenerAdapter {
    final CircularIndeterminateAnimatorDelegate this$0;

    public CircularIndeterminateAnimatorDelegate$2(CircularIndeterminateAnimatorDelegate this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.this$0.cancelAnimatorImmediately();
        CircularIndeterminateAnimatorDelegate circularIndeterminateAnimatorDelegate = this.this$0;
        Animatable2Compat$AnimationCallback animationCallback = circularIndeterminateAnimatorDelegate.animatorCompleteCallback;
        if (animationCallback != null) {
            animationCallback.onAnimationEnd(circularIndeterminateAnimatorDelegate.drawable);
        }
    }
}
