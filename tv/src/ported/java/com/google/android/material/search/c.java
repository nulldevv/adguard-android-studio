package com.google.android.material.search;

/** R8$$SyntheticClass */
public final class c implements android.animation.ValueAnimator.AnimatorUpdateListener {
    public final android.view.View a;

    public c(android.view.View view) {
        this.a = view;
    }

    public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        android.view.View view = this.a;
        com.google.android.material.search.SearchBarAnimationHelper.a(view, valueAnimator);
    }
}
