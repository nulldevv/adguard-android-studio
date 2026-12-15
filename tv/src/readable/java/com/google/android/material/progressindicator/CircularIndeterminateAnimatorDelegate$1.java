package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** CircularIndeterminateAnimatorDelegate.java */
class CircularIndeterminateAnimatorDelegate$1 extends AnimatorListenerAdapter {
    final CircularIndeterminateAnimatorDelegate this$0;

    public CircularIndeterminateAnimatorDelegate$1(CircularIndeterminateAnimatorDelegate this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        CircularIndeterminateAnimatorDelegate circularIndeterminateAnimatorDelegate = this.this$0;
        CircularIndeterminateAnimatorDelegate.access$002(
            circularIndeterminateAnimatorDelegate,
            (CircularIndeterminateAnimatorDelegate.access$000(circularIndeterminateAnimatorDelegate) + 4) % CircularIndeterminateAnimatorDelegate.access$100(this.this$0).indicatorColors.length
        );
    }
}
