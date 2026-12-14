package com.google.android.material.internal;

/** TextScale.java */
class TextScale$1 implements android.animation.ValueAnimator.AnimatorUpdateListener {
    final com.google.android.material.internal.TextScale this$0;
    final android.widget.TextView val$view;

    public TextScale$1(com.google.android.material.internal.TextScale textScale, android.widget.TextView textView) {
        this.this$0 = textScale;
        this.val$view = textView;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        Object object = valueAnimator.getAnimatedValue();
        Float item = (Float) object;
        float value = item.floatValue();
        android.widget.TextView textView = this.val$view;
        ((android.view.View) textView).setScaleX(value);
        android.widget.TextView textView2 = this.val$view;
        ((android.view.View) textView2).setScaleY(value);
    }
}
