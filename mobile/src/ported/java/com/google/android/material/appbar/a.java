package com.google.android.material.appbar;

/** R8$$SyntheticClass */
public final class a implements android.animation.ValueAnimator.AnimatorUpdateListener {
    public final com.google.android.material.appbar.AppBarLayout a;
    public final com.google.android.material.shape.MaterialShapeDrawable b;

    public a(com.google.android.material.appbar.AppBarLayout appBarLayout, com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable) {
        this.a = appBarLayout;
        this.b = materialShapeDrawable;
    }

    public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        com.google.android.material.appbar.AppBarLayout appBarLayout = this.a;
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable = this.b;
        com.google.android.material.appbar.AppBarLayout.a(appBarLayout, materialShapeDrawable, valueAnimator);
    }
}
