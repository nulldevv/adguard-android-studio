package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** ClockHandView.java */
class ClockHandView$1 extends AnimatorListenerAdapter {
    final ClockHandView this$0;

    public ClockHandView$1(ClockHandView this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationCancel(Animator animator) {
        animator.end();
    }
}
