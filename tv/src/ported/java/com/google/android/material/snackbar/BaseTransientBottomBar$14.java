package com.google.android.material.snackbar;

/** BaseTransientBottomBar.java */
class BaseTransientBottomBar$14 implements android.animation.ValueAnimator.AnimatorUpdateListener {
    private int previousAnimatedIntValue;
    final com.google.android.material.snackbar.BaseTransientBottomBar this$0;
    final int val$translationYBottom;

    public BaseTransientBottomBar$14(com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar, int value) {
        this.this$0 = baseTransientBottomBar;
        this.val$translationYBottom = value;
        this.previousAnimatedIntValue = value;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        Object object = valueAnimator.getAnimatedValue();
        Integer integer = (Integer) object;
        int value = integer.intValue();
        boolean flag = com.google.android.material.snackbar.BaseTransientBottomBar.access$1700();
        if (!flag) {
            com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar = this.this$0;
            com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout snackbarBaseLayout = baseTransientBottomBar.view;
            float value2 = (float) value;
            ((android.view.View) snackbarBaseLayout).setTranslationY(value2);
            this.previousAnimatedIntValue = value;
            return;
        }
        com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar2 = this.this$0;
        com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout snackbarBaseLayout2 = baseTransientBottomBar2.view;
        int value3 = this.previousAnimatedIntValue;
        int value4 = (value - value3);
        androidx.core.view.ViewCompat.offsetTopAndBottom((android.view.View) snackbarBaseLayout2, value4);
        this.previousAnimatedIntValue = value;
    }
}
