package com.google.android.material.floatingactionbutton;

/** FloatingActionButtonImpl.java */
class FloatingActionButtonImpl$4 implements android.animation.ValueAnimator.AnimatorUpdateListener {
    final com.google.android.material.floatingactionbutton.FloatingActionButtonImpl this$0;
    final android.graphics.Matrix val$matrix;
    final float val$startAlpha;
    final float val$startImageMatrixScale;
    final float val$startScaleX;
    final float val$startScaleY;
    final float val$targetIconScale;
    final float val$targetOpacity;
    final float val$targetScale;

    public FloatingActionButtonImpl$4(com.google.android.material.floatingactionbutton.FloatingActionButtonImpl floatingActionButtonImpl, float value, float value2, float value3, float value4, float value5, float value6, float value7, android.graphics.Matrix matrix) {
        this.this$0 = floatingActionButtonImpl;
        this.val$startAlpha = value;
        this.val$targetOpacity = value2;
        this.val$startScaleX = value3;
        this.val$targetScale = value4;
        this.val$startScaleY = value5;
        this.val$startImageMatrixScale = value6;
        this.val$targetIconScale = value7;
        this.val$matrix = matrix;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        Object object = valueAnimator.getAnimatedValue();
        Float item = (Float) object;
        float value = item.floatValue();
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl floatingActionButtonImpl = this.this$0;
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton = floatingActionButtonImpl.view;
        float value2 = this.val$startAlpha;
        float value3 = this.val$targetOpacity;
        float value4 = com.google.android.material.animation.AnimationUtils.lerp(value2, value3, 0.0f, 0.20000000298023224f, value);
        ((android.view.View) floatingActionButton).setAlpha(value4);
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl floatingActionButtonImpl2 = this.this$0;
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton2 = floatingActionButtonImpl2.view;
        float value5 = this.val$startScaleX;
        float value6 = this.val$targetScale;
        float value7 = com.google.android.material.animation.AnimationUtils.lerp(value5, value6, value);
        floatingActionButton2.setScaleX(value7);
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl floatingActionButtonImpl3 = this.this$0;
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton3 = floatingActionButtonImpl3.view;
        float value8 = this.val$startScaleY;
        float value9 = this.val$targetScale;
        float value10 = com.google.android.material.animation.AnimationUtils.lerp(value8, value9, value);
        floatingActionButton3.setScaleY(value10);
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl floatingActionButtonImpl4 = this.this$0;
        float value11 = this.val$startImageMatrixScale;
        float value12 = this.val$targetIconScale;
        float value13 = com.google.android.material.animation.AnimationUtils.lerp(value11, value12, value);
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.access$202(floatingActionButtonImpl4, value13);
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl floatingActionButtonImpl5 = this.this$0;
        float value14 = this.val$startImageMatrixScale;
        float value15 = this.val$targetIconScale;
        float value16 = com.google.android.material.animation.AnimationUtils.lerp(value14, value15, value);
        android.graphics.Matrix matrix = this.val$matrix;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.access$300(floatingActionButtonImpl5, value16, matrix);
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl floatingActionButtonImpl6 = this.this$0;
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton4 = floatingActionButtonImpl6.view;
        android.graphics.Matrix matrix2 = this.val$matrix;
        ((android.widget.ImageView) floatingActionButton4).setImageMatrix(matrix2);
    }
}
