package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.Drawable;
import com.google.android.material.circularreveal.CircularRevealWidget;

/** FabTransformationBehavior.java */
class FabTransformationBehavior$3 extends AnimatorListenerAdapter {
    final FabTransformationBehavior this$0;
    final CircularRevealWidget val$circularRevealChild;
    final Drawable val$icon;

    public FabTransformationBehavior$3(FabTransformationBehavior this$0, CircularRevealWidget val$circularRevealChild, Drawable val$icon) {
        this.this$0 = this$0;
        this.val$circularRevealChild = val$circularRevealChild;
        this.val$icon = val$icon;
    }

    public void onAnimationEnd(Animator animator) {
        this.val$circularRevealChild.setCircularRevealOverlayDrawable(null);
    }

    public void onAnimationStart(Animator animator) {
        this.val$circularRevealChild.setCircularRevealOverlayDrawable(this.val$icon);
    }
}
