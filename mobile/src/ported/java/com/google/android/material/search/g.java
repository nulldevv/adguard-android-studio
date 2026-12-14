package com.google.android.material.search;

/** R8$$SyntheticClass */
public final class g implements android.animation.ValueAnimator.AnimatorUpdateListener {
    public final com.google.android.material.shape.MaterialShapeDrawable a;
    public final android.view.View b;

    public g(com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable, android.view.View view) {
        this.a = materialShapeDrawable;
        this.b = view;
    }

    public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable = this.a;
        android.view.View view = this.b;
        com.google.android.material.search.SearchBarAnimationHelper.c(materialShapeDrawable, view, valueAnimator);
    }
}
