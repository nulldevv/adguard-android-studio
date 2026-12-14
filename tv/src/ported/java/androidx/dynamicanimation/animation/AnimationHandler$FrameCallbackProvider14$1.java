package androidx.dynamicanimation.animation;

/** AnimationHandler.java */
class AnimationHandler$FrameCallbackProvider14$1 implements Runnable {
    final androidx.dynamicanimation.animation.AnimationHandler$FrameCallbackProvider14 this$0;

    public AnimationHandler$FrameCallbackProvider14$1(androidx.dynamicanimation.animation.AnimationHandler$FrameCallbackProvider14 frameCallbackProvider14) {
        this.this$0 = frameCallbackProvider14;
    }

    public void run() {
        androidx.dynamicanimation.animation.AnimationHandler$FrameCallbackProvider14 frameCallbackProvider14 = this.this$0;
        long value = android.os.SystemClock.uptimeMillis();
        frameCallbackProvider14.mLastFrameTime = value;
        androidx.dynamicanimation.animation.AnimationHandler$FrameCallbackProvider14 frameCallbackProvider142 = this.this$0;
        androidx.dynamicanimation.animation.AnimationHandler$AnimationCallbackDispatcher animationCallbackDispatcher = ((androidx.dynamicanimation.animation.AnimationHandler$AnimationFrameCallbackProvider) frameCallbackProvider142).mDispatcher;
        animationCallbackDispatcher.dispatchAnimationFrame();
    }
}
