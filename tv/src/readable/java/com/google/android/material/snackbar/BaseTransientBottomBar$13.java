package com.google.android.material.snackbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** BaseTransientBottomBar.java */
class BaseTransientBottomBar$13 extends AnimatorListenerAdapter {
    final BaseTransientBottomBar this$0;

    public BaseTransientBottomBar$13(BaseTransientBottomBar this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationEnd(Animator animator) {
        this.this$0.onViewShown();
    }

    public void onAnimationStart(Animator animator) {
        BaseTransientBottomBar.access$1600(this.this$0)
            .animateContentIn(
                BaseTransientBottomBar.access$1400(this.this$0) - BaseTransientBottomBar.access$1500(this.this$0),
                BaseTransientBottomBar.access$1500(this.this$0)
            );
    }
}
