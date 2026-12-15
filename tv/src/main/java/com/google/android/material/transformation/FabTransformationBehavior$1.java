package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/** FabTransformationBehavior.java */
class FabTransformationBehavior$1 extends AnimatorListenerAdapter {
    final FabTransformationBehavior this$0;
    final View val$child;
    final View val$dependency;
    final boolean val$expanded;

    public FabTransformationBehavior$1(FabTransformationBehavior this$0, boolean val$expanded, View val$child, View val$dependency) {
        this.this$0 = this$0;
        this.val$expanded = val$expanded;
        this.val$child = val$child;
        this.val$dependency = val$dependency;
    }

    public void onAnimationEnd(Animator animator) {
        if (!this.val$expanded) {
            this.val$child.setVisibility(4);
            this.val$dependency.setAlpha(1.0F);
            this.val$dependency.setVisibility(0);
        }
    }

    public void onAnimationStart(Animator animator) {
        if (this.val$expanded) {
            this.val$child.setVisibility(0);
            this.val$dependency.setAlpha(0.0F);
            this.val$dependency.setVisibility(4);
        }
    }
}
