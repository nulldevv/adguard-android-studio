package com.google.android.material.transition.platform;

import android.transition.Transition;
import android.view.View;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable;

/** MaterialContainerTransform.java */
class MaterialContainerTransform$2 extends TransitionListenerAdapter {
    final MaterialContainerTransform this$0;
    final View val$drawingView;
    final View val$endView;
    final View val$startView;
    final MaterialContainerTransform$TransitionDrawable val$transitionDrawable;

    public MaterialContainerTransform$2(MaterialContainerTransform this$0, View val$drawingView, MaterialContainerTransform$TransitionDrawable val$transitionDrawable, View val$startView, View val$endView) {
        this.this$0 = this$0;
        this.val$drawingView = val$drawingView;
        this.val$transitionDrawable = val$transitionDrawable;
        this.val$startView = val$startView;
        this.val$endView = val$endView;
    }

    public void onTransitionEnd(Transition transition) {
        this.this$0.removeListener(this);
        if (!MaterialContainerTransform.access$300(this.this$0)) {
            this.val$startView.setAlpha(1.0F);
            this.val$endView.setAlpha(1.0F);
            ViewUtils.getOverlay(this.val$drawingView).remove(this.val$transitionDrawable);
        }
    }

    public void onTransitionStart(Transition transition) {
        ViewUtils.getOverlay(this.val$drawingView).add(this.val$transitionDrawable);
        this.val$startView.setAlpha(0.0F);
        this.val$endView.setAlpha(0.0F);
    }
}
