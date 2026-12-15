package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import com.google.android.material.R.animator;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$OnChangedCallback;

/** ExtendedFloatingActionButton.java */
class ExtendedFloatingActionButton$HideStrategy extends BaseMotionStrategy {
    private boolean isCancelled;
    final ExtendedFloatingActionButton this$0;

    public ExtendedFloatingActionButton$HideStrategy(ExtendedFloatingActionButton this$0, AnimatorTracker animatorTracker) {
        super(this$0, animatorTracker);
        this.this$0 = this$0;
    }

    public int getDefaultMotionSpecResource() {
        return animator.mtrl_extended_fab_hide_motion_spec;
    }

    public void onAnimationCancel() {
        super.onAnimationCancel();
        this.isCancelled = true;
    }

    public void onAnimationEnd() {
        super.onAnimationEnd();
        ExtendedFloatingActionButton.access$702(this.this$0, 0);
        if (!this.isCancelled) {
            this.this$0.setVisibility(8);
        }
    }

    public void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        this.isCancelled = false;
        this.this$0.setVisibility(0);
        ExtendedFloatingActionButton.access$702(this.this$0, 1);
    }

    public void onChange(ExtendedFloatingActionButton$OnChangedCallback onChangedCallback) {
        if (onChangedCallback != null) {
            onChangedCallback.onHidden(this.this$0);
        }
    }

    public void performNow() {
        this.this$0.setVisibility(8);
    }

    public boolean shouldCancel() {
        return ExtendedFloatingActionButton.access$900(this.this$0);
    }
}
