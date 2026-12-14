package androidx.dynamicanimation.animation;

/** AnimationHandler.java */
abstract class AnimationHandler$AnimationFrameCallbackProvider {
    final androidx.dynamicanimation.animation.AnimationHandler$AnimationCallbackDispatcher mDispatcher;

    public AnimationHandler$AnimationFrameCallbackProvider(androidx.dynamicanimation.animation.AnimationHandler$AnimationCallbackDispatcher animationCallbackDispatcher) {
        this.mDispatcher = animationCallbackDispatcher;
    }

    public abstract void postFrameCallback();
}
