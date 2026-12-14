package com.google.android.material.internal;

/** R8$$SyntheticClass */
public final class a implements android.animation.ValueAnimator.AnimatorUpdateListener {
    public final com.google.android.material.internal.ExpandCollapseAnimationHelper a;
    public final android.graphics.Rect b;

    public a(com.google.android.material.internal.ExpandCollapseAnimationHelper expandCollapseAnimationHelper, android.graphics.Rect rect) {
        this.a = expandCollapseAnimationHelper;
        this.b = rect;
    }

    public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        com.google.android.material.internal.ExpandCollapseAnimationHelper expandCollapseAnimationHelper = this.a;
        android.graphics.Rect rect = this.b;
        com.google.android.material.internal.ExpandCollapseAnimationHelper.a(expandCollapseAnimationHelper, rect, valueAnimator);
    }
}
