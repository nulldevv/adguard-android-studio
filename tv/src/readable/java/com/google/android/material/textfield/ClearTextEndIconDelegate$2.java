package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** ClearTextEndIconDelegate.java */
class ClearTextEndIconDelegate$2 extends AnimatorListenerAdapter {
    final ClearTextEndIconDelegate this$0;

    public ClearTextEndIconDelegate$2(ClearTextEndIconDelegate this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationEnd(Animator animator) {
        this.this$0.endLayout.setEndIconVisible(false);
    }
}
