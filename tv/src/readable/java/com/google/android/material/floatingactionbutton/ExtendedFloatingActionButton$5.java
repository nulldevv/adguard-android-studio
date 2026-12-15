package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$OnChangedCallback;

/** ExtendedFloatingActionButton.java */
class ExtendedFloatingActionButton$5 extends AnimatorListenerAdapter {
    private boolean cancelled;
    final ExtendedFloatingActionButton this$0;
    final ExtendedFloatingActionButton$OnChangedCallback val$callback;
    final MotionStrategy val$strategy;

    public ExtendedFloatingActionButton$5(ExtendedFloatingActionButton this$0, MotionStrategy val$strategy, ExtendedFloatingActionButton$OnChangedCallback val$callback) {
        this.this$0 = this$0;
        this.val$strategy = val$strategy;
        this.val$callback = val$callback;
    }

    public void onAnimationCancel(Animator animator) {
        this.cancelled = true;
        this.val$strategy.onAnimationCancel();
    }

    public void onAnimationEnd(Animator animator) {
        this.val$strategy.onAnimationEnd();
        if (!this.cancelled) {
            this.val$strategy.onChange(this.val$callback);
        }
    }

    public void onAnimationStart(Animator animator) {
        this.val$strategy.onAnimationStart(animator);
        this.cancelled = false;
    }
}
