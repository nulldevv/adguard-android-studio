package com.google.android.material.transition.platform;

import android.app.Activity;
import android.transition.Transition;
import android.view.View;

/** MaterialContainerTransformSharedElementCallback.java */
class MaterialContainerTransformSharedElementCallback$2 extends TransitionListenerAdapter {
    final MaterialContainerTransformSharedElementCallback this$0;
    final Activity val$activity;

    public MaterialContainerTransformSharedElementCallback$2(MaterialContainerTransformSharedElementCallback this$0, Activity val$activity) {
        this.this$0 = this$0;
        this.val$activity = val$activity;
    }

    public void onTransitionEnd(Transition transition) {
        if (MaterialContainerTransformSharedElementCallback.access$200() != null) {
            View view = (View)MaterialContainerTransformSharedElementCallback.access$200().get();
            if (view != null) {
                view.setAlpha(1.0F);
                MaterialContainerTransformSharedElementCallback.access$202(null);
            }
        }

        this.val$activity.finish();
        this.val$activity.overridePendingTransition(0, 0);
    }
}
