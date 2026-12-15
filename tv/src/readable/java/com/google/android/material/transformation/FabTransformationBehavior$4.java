package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.circularreveal.CircularRevealWidget;
import com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo;

/** FabTransformationBehavior.java */
class FabTransformationBehavior$4 extends AnimatorListenerAdapter {
    final FabTransformationBehavior this$0;
    final CircularRevealWidget val$circularRevealChild;

    public FabTransformationBehavior$4(FabTransformationBehavior this$0, CircularRevealWidget val$circularRevealChild) {
        this.this$0 = this$0;
        this.val$circularRevealChild = val$circularRevealChild;
    }

    public void onAnimationEnd(Animator animator) {
        CircularRevealWidget$RevealInfo revealInfo = this.val$circularRevealChild.getRevealInfo();
        revealInfo.radius = Float.MAX_VALUE;
        this.val$circularRevealChild.setRevealInfo(revealInfo);
    }
}
