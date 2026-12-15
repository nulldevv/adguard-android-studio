package com.google.android.material.snackbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** BaseTransientBottomBar.java */
class BaseTransientBottomBar$9 extends AnimatorListenerAdapter {
    final BaseTransientBottomBar this$0;

    public BaseTransientBottomBar$9(BaseTransientBottomBar this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationEnd(Animator animator) {
        this.this$0.onViewShown();
    }
}
