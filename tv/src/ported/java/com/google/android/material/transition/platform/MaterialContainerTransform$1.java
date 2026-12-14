package com.google.android.material.transition.platform;

/** MaterialContainerTransform.java */
class MaterialContainerTransform$1 implements android.animation.ValueAnimator.AnimatorUpdateListener {
    final com.google.android.material.transition.platform.MaterialContainerTransform this$0;
    final com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable val$transitionDrawable;

    public MaterialContainerTransform$1(com.google.android.material.transition.platform.MaterialContainerTransform materialContainerTransform, com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable transitionDrawable) {
        this.this$0 = materialContainerTransform;
        this.val$transitionDrawable = transitionDrawable;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable transitionDrawable = this.val$transitionDrawable;
        float value = valueAnimator.getAnimatedFraction();
        com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable.access$200(transitionDrawable, value);
    }
}
