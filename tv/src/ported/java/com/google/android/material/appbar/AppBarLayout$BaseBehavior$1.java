package com.google.android.material.appbar;

/** AppBarLayout.java */
class AppBarLayout$BaseBehavior$1 implements android.animation.ValueAnimator.AnimatorUpdateListener {
    final com.google.android.material.appbar.AppBarLayout$BaseBehavior this$0;
    final com.google.android.material.appbar.AppBarLayout val$child;
    final androidx.coordinatorlayout.widget.CoordinatorLayout val$coordinatorLayout;

    public AppBarLayout$BaseBehavior$1(com.google.android.material.appbar.AppBarLayout$BaseBehavior baseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, com.google.android.material.appbar.AppBarLayout appBarLayout) {
        this.this$0 = baseBehavior;
        this.val$coordinatorLayout = coordinatorLayout;
        this.val$child = appBarLayout;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        com.google.android.material.appbar.AppBarLayout$BaseBehavior baseBehavior = this.this$0;
        androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout = this.val$coordinatorLayout;
        com.google.android.material.appbar.AppBarLayout appBarLayout = this.val$child;
        Object object = valueAnimator.getAnimatedValue();
        Integer integer = (Integer) object;
        int value = integer.intValue();
        ((com.google.android.material.appbar.HeaderBehavior) baseBehavior).setHeaderTopBottomOffset(coordinatorLayout, (android.view.View) appBarLayout, value);
    }
}
