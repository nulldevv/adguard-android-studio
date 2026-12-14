package com.google.android.material.tabs;

/** TabLayout.java */
class TabLayout$SlidingTabIndicator$1 implements android.animation.ValueAnimator.AnimatorUpdateListener {
    final com.google.android.material.tabs.TabLayout$SlidingTabIndicator this$1;
    final android.view.View val$currentView;
    final android.view.View val$targetView;

    public TabLayout$SlidingTabIndicator$1(com.google.android.material.tabs.TabLayout$SlidingTabIndicator slidingTabIndicator, android.view.View view, android.view.View view2) {
        this.this$1 = slidingTabIndicator;
        this.val$currentView = view;
        this.val$targetView = view2;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        com.google.android.material.tabs.TabLayout$SlidingTabIndicator slidingTabIndicator = this.this$1;
        android.view.View view = this.val$currentView;
        android.view.View view2 = this.val$targetView;
        float value = valueAnimator.getAnimatedFraction();
        com.google.android.material.tabs.TabLayout$SlidingTabIndicator.access$1800(slidingTabIndicator, view, view2, value);
    }
}
