package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import com.google.android.material.shape.MaterialShapeDrawable;

/** FloatingActionButtonImpl.java */
abstract class FloatingActionButtonImpl$ShadowAnimatorImpl extends AnimatorListenerAdapter implements AnimatorUpdateListener {
    private float shadowSizeEnd;
    private float shadowSizeStart;
    final FloatingActionButtonImpl this$0;
    private boolean validValues;

    private FloatingActionButtonImpl$ShadowAnimatorImpl(FloatingActionButtonImpl this$0) {
        this.this$0 = this$0;
    }

    public FloatingActionButtonImpl$ShadowAnimatorImpl(FloatingActionButtonImpl floatingActionButtonImpl, FloatingActionButtonImpl$1 value) {
        this(floatingActionButtonImpl);
    }

    public abstract float getTargetShadowSize();

    public void onAnimationEnd(Animator animator) {
        this.this$0.updateShapeElevation((int)this.shadowSizeEnd);
        this.validValues = false;
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        if (!this.validValues) {
            MaterialShapeDrawable materialShapeDrawable = this.this$0.shapeDrawable;
            float elevation;
            if (materialShapeDrawable == null) {
                elevation = 0.0F;
            } else {
                elevation = materialShapeDrawable.getElevation();
            }

            this.shadowSizeStart = elevation;
            this.shadowSizeEnd = this.getTargetShadowSize();
            this.validValues = true;
        }

        FloatingActionButtonImpl floatingActionButtonImpl = this.this$0;
        float shadowSizeStart = this.shadowSizeStart;
        floatingActionButtonImpl.updateShapeElevation((int)(shadowSizeStart + (this.shadowSizeEnd - shadowSizeStart) * valueAnimator.getAnimatedFraction()));
    }
}
