package com.google.android.material.snackbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** BaseTransientBottomBar.java */
class BaseTransientBottomBar$15 extends AnimatorListenerAdapter {
    final BaseTransientBottomBar this$0;
    final int val$event;

    public BaseTransientBottomBar$15(BaseTransientBottomBar this$0, int val$event) {
        this.this$0 = this$0;
        this.val$event = val$event;
    }

    public void onAnimationEnd(Animator animator) {
        this.this$0.onViewHidden(this.val$event);
    }

    public void onAnimationStart(Animator animator) {
        BaseTransientBottomBar.access$1600(this.this$0).animateContentOut(0, BaseTransientBottomBar.access$1800(this.this$0));
    }
}
