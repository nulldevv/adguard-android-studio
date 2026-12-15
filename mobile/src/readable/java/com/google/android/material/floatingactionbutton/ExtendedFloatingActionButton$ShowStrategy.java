package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import com.google.android.material.R.animator;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$OnChangedCallback;

/** ExtendedFloatingActionButton.java */
class ExtendedFloatingActionButton$ShowStrategy extends BaseMotionStrategy {
    final ExtendedFloatingActionButton this$0;

    public ExtendedFloatingActionButton$ShowStrategy(ExtendedFloatingActionButton this$0, AnimatorTracker animatorTracker) {
        super(this$0, animatorTracker);
        this.this$0 = this$0;
    }

    public int getDefaultMotionSpecResource() {
        return animator.mtrl_extended_fab_show_motion_spec;
    }

    public void onAnimationEnd() {
        super.onAnimationEnd();
        ExtendedFloatingActionButton.access$702(this.this$0, 0);
    }

    public void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        this.this$0.setVisibility(0);
        ExtendedFloatingActionButton.access$702(this.this$0, 2);
    }

    public void onChange(ExtendedFloatingActionButton$OnChangedCallback onChangedCallback) {
        if (onChangedCallback != null) {
            onChangedCallback.onShown(this.this$0);
        }
    }

    public void performNow() {
        this.this$0.setVisibility(0);
        this.this$0.setAlpha(1.0F);
        this.this$0.setScaleY(1.0F);
        this.this$0.setScaleX(1.0F);
    }

    public boolean shouldCancel() {
        return ExtendedFloatingActionButton.access$800(this.this$0);
    }
}
