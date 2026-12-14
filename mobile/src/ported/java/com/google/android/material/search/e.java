package com.google.android.material.search;

/** R8$$SyntheticClass */
public final class e implements com.google.android.material.animation.AnimatableView$Listener {
    public final android.animation.Animator a;

    public e(android.animation.Animator animator) {
        this.a = animator;
    }

    public final void onAnimationEnd() {
        android.animation.Animator animator = this.a;
        animator.start();
    }
}
