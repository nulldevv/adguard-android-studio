package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback;

/** LinearIndeterminateDisjointAnimatorDelegate.java */
class LinearIndeterminateDisjointAnimatorDelegate$2 extends AnimatorListenerAdapter {
    final LinearIndeterminateDisjointAnimatorDelegate this$0;

    public LinearIndeterminateDisjointAnimatorDelegate$2(LinearIndeterminateDisjointAnimatorDelegate this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.this$0.cancelAnimatorImmediately();
        LinearIndeterminateDisjointAnimatorDelegate linearIndeterminateDisjointAnimatorDelegate = this.this$0;
        Animatable2Compat$AnimationCallback animationCallback = linearIndeterminateDisjointAnimatorDelegate.animatorCompleteCallback;
        if (animationCallback != null) {
            animationCallback.onAnimationEnd(linearIndeterminateDisjointAnimatorDelegate.drawable);
        }
    }
}
