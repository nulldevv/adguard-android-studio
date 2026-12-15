package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** ClearTextEndIconDelegate.java */
class ClearTextEndIconDelegate$1 extends AnimatorListenerAdapter {
    final ClearTextEndIconDelegate this$0;

    public ClearTextEndIconDelegate$1(ClearTextEndIconDelegate this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationStart(Animator animator) {
        this.this$0.endLayout.setEndIconVisible(true);
    }
}
