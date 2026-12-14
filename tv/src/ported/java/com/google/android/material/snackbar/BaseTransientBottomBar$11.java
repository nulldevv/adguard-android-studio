package com.google.android.material.snackbar;

/** BaseTransientBottomBar.java */
class BaseTransientBottomBar$11 implements android.animation.ValueAnimator.AnimatorUpdateListener {
    final com.google.android.material.snackbar.BaseTransientBottomBar this$0;

    public BaseTransientBottomBar$11(com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar) {
        this.this$0 = baseTransientBottomBar;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar = this.this$0;
        com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout snackbarBaseLayout = baseTransientBottomBar.view;
        Object object = valueAnimator.getAnimatedValue();
        Float item = (Float) object;
        float value = item.floatValue();
        ((android.view.View) snackbarBaseLayout).setAlpha(value);
    }
}
