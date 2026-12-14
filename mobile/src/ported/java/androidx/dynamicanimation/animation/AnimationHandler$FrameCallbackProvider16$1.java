package androidx.dynamicanimation.animation;

/** AnimationHandler.java */
class AnimationHandler$FrameCallbackProvider16$1 implements android.view.Choreographer.FrameCallback {
    final androidx.dynamicanimation.animation.AnimationHandler$FrameCallbackProvider16 this$0;

    public AnimationHandler$FrameCallbackProvider16$1(androidx.dynamicanimation.animation.AnimationHandler$FrameCallbackProvider16 frameCallbackProvider16) {
        this.this$0 = frameCallbackProvider16;
    }

    public void doFrame(long value) {
        androidx.dynamicanimation.animation.AnimationHandler$FrameCallbackProvider16 frameCallbackProvider16 = this.this$0;
        androidx.dynamicanimation.animation.AnimationHandler$AnimationCallbackDispatcher animationCallbackDispatcher = ((androidx.dynamicanimation.animation.AnimationHandler$AnimationFrameCallbackProvider) frameCallbackProvider16).mDispatcher;
        animationCallbackDispatcher.dispatchAnimationFrame();
    }
}
