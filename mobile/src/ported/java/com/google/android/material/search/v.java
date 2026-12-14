package com.google.android.material.search;

/** R8$$SyntheticClass */
public final class v implements android.animation.ValueAnimator.AnimatorUpdateListener {
    public final com.google.android.material.internal.FadeThroughDrawable a;

    public v(com.google.android.material.internal.FadeThroughDrawable fadeThroughDrawable) {
        this.a = fadeThroughDrawable;
    }

    public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        com.google.android.material.internal.FadeThroughDrawable fadeThroughDrawable = this.a;
        com.google.android.material.search.SearchViewAnimationHelper.e(fadeThroughDrawable, valueAnimator);
    }
}
