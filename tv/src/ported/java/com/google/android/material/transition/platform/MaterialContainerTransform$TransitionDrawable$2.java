package com.google.android.material.transition.platform;

/** MaterialContainerTransform.java */
class MaterialContainerTransform$TransitionDrawable$2 implements com.google.android.material.canvas.CanvasCompat$CanvasOperation {
    final com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable this$0;

    public MaterialContainerTransform$TransitionDrawable$2(com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable transitionDrawable) {
        this.this$0 = transitionDrawable;
    }

    public void run(android.graphics.Canvas canvas) {
        com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable transitionDrawable = this.this$0;
        android.view.View view = com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable.access$900(transitionDrawable);
        view.draw(canvas);
    }
}
