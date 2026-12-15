package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** DrawableWithAnimatedVisibilityChange.java */
class DrawableWithAnimatedVisibilityChange$1 extends AnimatorListenerAdapter {
    final DrawableWithAnimatedVisibilityChange this$0;

    public DrawableWithAnimatedVisibilityChange$1(DrawableWithAnimatedVisibilityChange this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        DrawableWithAnimatedVisibilityChange.access$000(this.this$0);
    }
}
