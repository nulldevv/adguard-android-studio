package com.google.android.material.transformation;

/** FabTransformationBehavior.java */
class FabTransformationBehavior$2 implements android.animation.ValueAnimator.AnimatorUpdateListener {
    final com.google.android.material.transformation.FabTransformationBehavior this$0;
    final android.view.View val$child;

    public FabTransformationBehavior$2(com.google.android.material.transformation.FabTransformationBehavior fabTransformationBehavior, android.view.View view) {
        this.this$0 = fabTransformationBehavior;
        this.val$child = view;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        android.view.View view = this.val$child;
        view.invalidate();
    }
}
