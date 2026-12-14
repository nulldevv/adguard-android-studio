package com.google.android.material.transition;

/** Hold.java */
public final class Hold extends androidx.transition.Visibility {
    public Hold() {
        super();
    }

    public android.animation.Animator onAppear(android.view.ViewGroup viewGroup, android.view.View view, androidx.transition.TransitionValues transitionValues, androidx.transition.TransitionValues transitionValues2) {
        float[] array = new float[1];
        array[0] = 0.0f;
        android.animation.ValueAnimator valueAnimator = android.animation.ValueAnimator.ofFloat(array);
        return valueAnimator;
    }

    public android.animation.Animator onDisappear(android.view.ViewGroup viewGroup, android.view.View view, androidx.transition.TransitionValues transitionValues, androidx.transition.TransitionValues transitionValues2) {
        float[] array = new float[1];
        array[0] = 0.0f;
        android.animation.ValueAnimator valueAnimator = android.animation.ValueAnimator.ofFloat(array);
        return valueAnimator;
    }
}
