package com.google.android.material.search;

/** R8$$SyntheticClass */
public final class t implements android.animation.ValueAnimator.AnimatorUpdateListener {
    public final androidx.appcompat.graphics.drawable.DrawerArrowDrawable a;

    public t(androidx.appcompat.graphics.drawable.DrawerArrowDrawable drawerArrowDrawable) {
        this.a = drawerArrowDrawable;
    }

    public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        androidx.appcompat.graphics.drawable.DrawerArrowDrawable drawerArrowDrawable = this.a;
        com.google.android.material.search.SearchViewAnimationHelper.c(drawerArrowDrawable, valueAnimator);
    }
}
