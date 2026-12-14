package androidx.dynamicanimation.animation;

/** AnimationHandler.java */
class AnimationHandler$FrameCallbackProvider16 extends androidx.dynamicanimation.animation.AnimationHandler$AnimationFrameCallbackProvider {
    private final android.view.Choreographer mChoreographer;
    private final android.view.Choreographer.FrameCallback mChoreographerCallback;

    public AnimationHandler$FrameCallbackProvider16(androidx.dynamicanimation.animation.AnimationHandler$AnimationCallbackDispatcher animationCallbackDispatcher) {
        super(animationCallbackDispatcher);
        android.view.Choreographer choreographer = android.view.Choreographer.getInstance();
        this.mChoreographer = choreographer;
        androidx.dynamicanimation.animation.AnimationHandler$FrameCallbackProvider16$1 item = new androidx.dynamicanimation.animation.AnimationHandler$FrameCallbackProvider16$1(this);
        this.mChoreographerCallback = item;
    }

    public void postFrameCallback() {
        android.view.Choreographer choreographer = this.mChoreographer;
        android.view.Choreographer.FrameCallback frameCallback = this.mChoreographerCallback;
        choreographer.postFrameCallback(frameCallback);
    }
}
