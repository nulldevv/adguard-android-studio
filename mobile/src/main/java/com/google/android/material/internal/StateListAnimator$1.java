package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** StateListAnimator.java */
class StateListAnimator$1 extends AnimatorListenerAdapter {
    final StateListAnimator this$0;

    public StateListAnimator$1(StateListAnimator this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationEnd(Animator animator) {
        StateListAnimator stateListAnimator = this.this$0;
        if (stateListAnimator.runningAnimator == animator) {
            stateListAnimator.runningAnimator = null;
        }
    }
}
