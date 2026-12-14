package com.google.android.material.appbar;

/** CollapsingToolbarLayout.java */
class CollapsingToolbarLayout$2 implements android.animation.ValueAnimator.AnimatorUpdateListener {
    final com.google.android.material.appbar.CollapsingToolbarLayout this$0;

    public CollapsingToolbarLayout$2(com.google.android.material.appbar.CollapsingToolbarLayout collapsingToolbarLayout) {
        this.this$0 = collapsingToolbarLayout;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        com.google.android.material.appbar.CollapsingToolbarLayout collapsingToolbarLayout = this.this$0;
        Object object = valueAnimator.getAnimatedValue();
        Integer integer = (Integer) object;
        int value = integer.intValue();
        collapsingToolbarLayout.setScrimAlpha(value);
    }
}
