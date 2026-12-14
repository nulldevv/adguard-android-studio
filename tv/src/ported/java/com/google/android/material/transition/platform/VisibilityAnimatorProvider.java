package com.google.android.material.transition.platform;

/** VisibilityAnimatorProvider.java */
public interface VisibilityAnimatorProvider {
    android.animation.Animator createAppear(android.view.ViewGroup viewGroup, android.view.View view);

    android.animation.Animator createDisappear(android.view.ViewGroup viewGroup, android.view.View view);
}
