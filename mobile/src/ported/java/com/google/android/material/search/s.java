package com.google.android.material.search;

/** R8$$SyntheticClass */
public final class s implements android.animation.ValueAnimator.AnimatorUpdateListener {
    public final com.google.android.material.search.SearchViewAnimationHelper a;
    public final float b;
    public final android.graphics.Rect c;

    public s(com.google.android.material.search.SearchViewAnimationHelper searchViewAnimationHelper, float value, android.graphics.Rect rect) {
        this.a = searchViewAnimationHelper;
        this.b = value;
        this.c = rect;
    }

    public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        com.google.android.material.search.SearchViewAnimationHelper searchViewAnimationHelper = this.a;
        float value = this.b;
        android.graphics.Rect rect = this.c;
        com.google.android.material.search.SearchViewAnimationHelper.b(searchViewAnimationHelper, value, rect, valueAnimator);
    }
}
