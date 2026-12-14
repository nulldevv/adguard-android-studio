package com.google.android.material.navigation;

/** NavigationBarItemView.java */
class NavigationBarItemView$3 implements android.animation.ValueAnimator.AnimatorUpdateListener {
    final com.google.android.material.navigation.NavigationBarItemView this$0;
    final float val$newProgress;

    public NavigationBarItemView$3(com.google.android.material.navigation.NavigationBarItemView navigationBarItemView, float value) {
        this.this$0 = navigationBarItemView;
        this.val$newProgress = value;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        Object object = valueAnimator.getAnimatedValue();
        Float item = (Float) object;
        float value = item.floatValue();
        com.google.android.material.navigation.NavigationBarItemView navigationBarItemView = this.this$0;
        float value2 = this.val$newProgress;
        com.google.android.material.navigation.NavigationBarItemView.access$500(navigationBarItemView, value, value2);
    }
}
