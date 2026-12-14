package androidx.dynamicanimation.animation;

/** AnimationHandler.java */
class AnimationHandler$AnimationCallbackDispatcher {
    final androidx.dynamicanimation.animation.AnimationHandler this$0;

    public AnimationHandler$AnimationCallbackDispatcher(androidx.dynamicanimation.animation.AnimationHandler animationHandler) {
        this.this$0 = animationHandler;
    }

    public void dispatchAnimationFrame() {
        androidx.dynamicanimation.animation.AnimationHandler animationHandler = this.this$0;
        long value = android.os.SystemClock.uptimeMillis();
        animationHandler.mCurrentFrameTime = value;
        androidx.dynamicanimation.animation.AnimationHandler animationHandler2 = this.this$0;
        long value2 = animationHandler2.mCurrentFrameTime;
        animationHandler2.doAnimationFrame(value2);
        androidx.dynamicanimation.animation.AnimationHandler animationHandler3 = this.this$0;
        java.util.ArrayList arrayList = animationHandler3.mAnimationCallbacks;
        int value3 = arrayList.size();
        if (value3 <= 0) {
            return;
        }
        androidx.dynamicanimation.animation.AnimationHandler animationHandler4 = this.this$0;
        androidx.dynamicanimation.animation.AnimationHandler$AnimationFrameCallbackProvider animationFrameCallbackProvider = animationHandler4.getProvider();
        animationFrameCallbackProvider.postFrameCallback();
    }
}
