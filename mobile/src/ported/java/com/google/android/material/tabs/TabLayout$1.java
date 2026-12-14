package com.google.android.material.tabs;

/** TabLayout.java */
class TabLayout$1 implements android.animation.ValueAnimator.AnimatorUpdateListener {
    final com.google.android.material.tabs.TabLayout this$0;

    public TabLayout$1(com.google.android.material.tabs.TabLayout tabLayout) {
        this.this$0 = tabLayout;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        com.google.android.material.tabs.TabLayout tabLayout = this.this$0;
        Object object = valueAnimator.getAnimatedValue();
        Integer integer = (Integer) object;
        int value = integer.intValue();
        ((android.view.View) tabLayout).scrollTo(value, 0);
    }
}
