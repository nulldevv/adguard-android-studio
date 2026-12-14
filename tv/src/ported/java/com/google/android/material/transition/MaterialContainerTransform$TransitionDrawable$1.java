package com.google.android.material.transition;

/** MaterialContainerTransform.java */
class MaterialContainerTransform$TransitionDrawable$1 implements com.google.android.material.canvas.CanvasCompat$CanvasOperation {
    final com.google.android.material.transition.MaterialContainerTransform$TransitionDrawable this$0;

    public MaterialContainerTransform$TransitionDrawable$1(com.google.android.material.transition.MaterialContainerTransform$TransitionDrawable transitionDrawable) {
        this.this$0 = transitionDrawable;
    }

    public void run(android.graphics.Canvas canvas) {
        com.google.android.material.transition.MaterialContainerTransform$TransitionDrawable transitionDrawable = this.this$0;
        android.view.View view = com.google.android.material.transition.MaterialContainerTransform$TransitionDrawable.access$800(transitionDrawable);
        view.draw(canvas);
    }
}
