package com.google.android.material.floatingactionbutton;

/** AnimatorTracker.java */
class AnimatorTracker {
    private android.animation.Animator currentAnimator;

    public AnimatorTracker() {}

    public void cancelCurrent() {
        android.animation.Animator animator = this.currentAnimator;
        if (animator == null) {
            return;
        }
        animator.cancel();
    }

    public void clear() {
        this.currentAnimator = null;
    }

    public void onNextAnimationStart(android.animation.Animator animator) {
        this.cancelCurrent();
        this.currentAnimator = animator;
    }
}
