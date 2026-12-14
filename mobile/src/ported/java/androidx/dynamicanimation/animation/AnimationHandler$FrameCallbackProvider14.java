package androidx.dynamicanimation.animation;

/** AnimationHandler.java */
class AnimationHandler$FrameCallbackProvider14 extends androidx.dynamicanimation.animation.AnimationHandler$AnimationFrameCallbackProvider {
    private final android.os.Handler mHandler;
    long mLastFrameTime;
    private final Runnable mRunnable;

    public AnimationHandler$FrameCallbackProvider14(androidx.dynamicanimation.animation.AnimationHandler$AnimationCallbackDispatcher animationCallbackDispatcher) {
        super(animationCallbackDispatcher);
        this.mLastFrameTime = -1L;
        androidx.dynamicanimation.animation.AnimationHandler$FrameCallbackProvider14$1 item = new androidx.dynamicanimation.animation.AnimationHandler$FrameCallbackProvider14$1(this);
        this.mRunnable = item;
        android.os.Looper looper = android.os.Looper.myLooper();
        android.os.Handler handler = new android.os.Handler(looper);
        this.mHandler = handler;
    }

    public void postFrameCallback() {
        long value = android.os.SystemClock.uptimeMillis();
        long value2 = this.mLastFrameTime;
        long value3 = (value - value2);
        long value4 = (10L - value3);
        long value5 = Math.max(value4, 0L);
        android.os.Handler handler = this.mHandler;
        Runnable runnable = this.mRunnable;
        handler.postDelayed(runnable, value5);
    }
}
