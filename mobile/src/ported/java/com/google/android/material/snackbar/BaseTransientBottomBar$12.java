package com.google.android.material.snackbar;

/** BaseTransientBottomBar.java */
class BaseTransientBottomBar$12 implements android.animation.ValueAnimator.AnimatorUpdateListener {
    final com.google.android.material.snackbar.BaseTransientBottomBar this$0;

    public BaseTransientBottomBar$12(com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar) {
        this.this$0 = baseTransientBottomBar;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        Object object = valueAnimator.getAnimatedValue();
        Float item = (Float) object;
        float value = item.floatValue();
        com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar = this.this$0;
        com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout snackbarBaseLayout = baseTransientBottomBar.view;
        ((android.view.View) snackbarBaseLayout).setScaleX(value);
        com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar2 = this.this$0;
        com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout snackbarBaseLayout2 = baseTransientBottomBar2.view;
        ((android.view.View) snackbarBaseLayout2).setScaleY(value);
    }
}
