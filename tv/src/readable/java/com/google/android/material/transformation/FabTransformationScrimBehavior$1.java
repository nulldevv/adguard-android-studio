package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/** FabTransformationScrimBehavior.java */
class FabTransformationScrimBehavior$1 extends AnimatorListenerAdapter {
    final FabTransformationScrimBehavior this$0;
    final View val$child;
    final boolean val$expanded;

    public FabTransformationScrimBehavior$1(FabTransformationScrimBehavior this$0, boolean val$expanded, View val$child) {
        this.this$0 = this$0;
        this.val$expanded = val$expanded;
        this.val$child = val$child;
    }

    public void onAnimationEnd(Animator animator) {
        if (!this.val$expanded) {
            this.val$child.setVisibility(4);
        }
    }

    public void onAnimationStart(Animator animator) {
        if (this.val$expanded) {
            this.val$child.setVisibility(0);
        }
    }
}
