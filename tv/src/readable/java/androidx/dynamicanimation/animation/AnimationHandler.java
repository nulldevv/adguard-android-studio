package androidx.dynamicanimation.animation;

import android.os.SystemClock;
import androidx.collection.SimpleArrayMap;
import androidx.dynamicanimation.animation.AnimationHandler$AnimationCallbackDispatcher;
import androidx.dynamicanimation.animation.AnimationHandler$AnimationFrameCallback;
import androidx.dynamicanimation.animation.AnimationHandler$AnimationFrameCallbackProvider;
import androidx.dynamicanimation.animation.AnimationHandler$FrameCallbackProvider16;
import java.util.ArrayList;

class AnimationHandler {
    private static final long FRAME_DELAY_MS = 10L;
    public static final ThreadLocal sAnimatorHandler = new ThreadLocal();
    final ArrayList mAnimationCallbacks;
    private final AnimationHandler$AnimationCallbackDispatcher mCallbackDispatcher;
    long mCurrentFrameTime;
    private final SimpleArrayMap mDelayedCallbackStartTime = new SimpleArrayMap();
    private boolean mListDirty;
    private AnimationHandler$AnimationFrameCallbackProvider mProvider;

    public AnimationHandler() {
        this.mAnimationCallbacks = new ArrayList();
        this.mCallbackDispatcher = new AnimationHandler$AnimationCallbackDispatcher(this);
        this.mCurrentFrameTime = 0L;
        this.mListDirty = false;
    }

    private void cleanUpList() {
        if (this.mListDirty) {
            for (int index = this.mAnimationCallbacks.size() - 1; index >= 0; index--) {
                if (this.mAnimationCallbacks.get(index) == null) {
                    this.mAnimationCallbacks.remove(index);
                }
            }

            this.mListDirty = false;
        }
    }

    public static long getFrameTime() {
        ThreadLocal sAnimatorHandler2 = sAnimatorHandler;
        return sAnimatorHandler2.get() == null ? 0L : ((AnimationHandler)sAnimatorHandler2.get()).mCurrentFrameTime;
    }

    public static AnimationHandler getInstance() {
        ThreadLocal sAnimatorHandler2 = sAnimatorHandler;
        if (sAnimatorHandler2.get() == null) {
            sAnimatorHandler2.set(new AnimationHandler());
        }

        return (AnimationHandler)sAnimatorHandler2.get();
    }

    private boolean isCallbackDue(AnimationHandler$AnimationFrameCallback animationFrameCallback, long number) {
        Long value = (Long)this.mDelayedCallbackStartTime.get(animationFrameCallback);
        if (value == null) {
            return true;
        } else if (value < number) {
            this.mDelayedCallbackStartTime.remove(animationFrameCallback);
            return true;
        } else {
            return false;
        }
    }

    public void addAnimationFrameCallback(AnimationHandler$AnimationFrameCallback animationFrameCallback, long number) {
        if (this.mAnimationCallbacks.size() == 0) {
            this.getProvider().postFrameCallback();
        }

        if (!this.mAnimationCallbacks.contains(animationFrameCallback)) {
            this.mAnimationCallbacks.add(animationFrameCallback);
        }

        if (number > 0L) {
            this.mDelayedCallbackStartTime.put(animationFrameCallback, SystemClock.uptimeMillis() + number);
        }
    }

    public void doAnimationFrame(long number) {
        long number2 = SystemClock.uptimeMillis();

        for (int index = 0; index < this.mAnimationCallbacks.size(); index++) {
            AnimationHandler$AnimationFrameCallback animationFrameCallback = (AnimationHandler$AnimationFrameCallback)this.mAnimationCallbacks.get(index);
            if (animationFrameCallback != null && this.isCallbackDue(animationFrameCallback, number2)) {
                animationFrameCallback.doAnimationFrame(number);
            }
        }

        this.cleanUpList();
    }

    public AnimationHandler$AnimationFrameCallbackProvider getProvider() {
        if (this.mProvider == null) {
            this.mProvider = new AnimationHandler$FrameCallbackProvider16(this.mCallbackDispatcher);
        }

        return this.mProvider;
    }

    public void removeCallback(AnimationHandler$AnimationFrameCallback animationFrameCallback) {
        this.mDelayedCallbackStartTime.remove(animationFrameCallback);
        int number = this.mAnimationCallbacks.indexOf(animationFrameCallback);
        if (number >= 0) {
            this.mAnimationCallbacks.set(number, null);
            this.mListDirty = true;
        }
    }

    public void setProvider(AnimationHandler$AnimationFrameCallbackProvider mProvider) {
        this.mProvider = mProvider;
    }
}
