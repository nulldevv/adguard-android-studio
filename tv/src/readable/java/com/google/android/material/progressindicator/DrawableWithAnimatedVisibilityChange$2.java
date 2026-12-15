package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** DrawableWithAnimatedVisibilityChange.java */
class DrawableWithAnimatedVisibilityChange$2 extends AnimatorListenerAdapter {
    final DrawableWithAnimatedVisibilityChange this$0;

    public DrawableWithAnimatedVisibilityChange$2(DrawableWithAnimatedVisibilityChange this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        DrawableWithAnimatedVisibilityChange.access$101(this.this$0, false, false);
        DrawableWithAnimatedVisibilityChange.access$200(this.this$0);
    }
}
