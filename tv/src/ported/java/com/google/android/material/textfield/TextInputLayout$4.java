package com.google.android.material.textfield;

/** TextInputLayout.java */
class TextInputLayout$4 implements android.animation.ValueAnimator.AnimatorUpdateListener {
    final com.google.android.material.textfield.TextInputLayout this$0;

    public TextInputLayout$4(com.google.android.material.textfield.TextInputLayout textInputLayout) {
        this.this$0 = textInputLayout;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        com.google.android.material.textfield.TextInputLayout textInputLayout = this.this$0;
        com.google.android.material.internal.CollapsingTextHelper collapsingTextHelper = textInputLayout.collapsingTextHelper;
        Object object = valueAnimator.getAnimatedValue();
        Float item = (Float) object;
        float value = item.floatValue();
        collapsingTextHelper.setExpansionFraction(value);
    }
}
