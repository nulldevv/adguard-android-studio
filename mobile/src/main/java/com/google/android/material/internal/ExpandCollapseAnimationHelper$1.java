package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** ExpandCollapseAnimationHelper.java */
class ExpandCollapseAnimationHelper$1 extends AnimatorListenerAdapter {
    final ExpandCollapseAnimationHelper this$0;

    public ExpandCollapseAnimationHelper$1(ExpandCollapseAnimationHelper this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationStart(Animator animator) {
        ExpandCollapseAnimationHelper.access$000(this.this$0).setVisibility(0);
    }
}
