package com.google.android.material.transition.platform;

import android.transition.Transition;
import android.view.Window;

/** MaterialContainerTransformSharedElementCallback.java */
class MaterialContainerTransformSharedElementCallback$3 extends TransitionListenerAdapter {
    final MaterialContainerTransformSharedElementCallback this$0;
    final Window val$window;

    public MaterialContainerTransformSharedElementCallback$3(MaterialContainerTransformSharedElementCallback this$0, Window val$window) {
        this.this$0 = this$0;
        this.val$window = val$window;
    }

    public void onTransitionStart(Transition transition) {
        MaterialContainerTransformSharedElementCallback.access$000(this.val$window);
    }
}
