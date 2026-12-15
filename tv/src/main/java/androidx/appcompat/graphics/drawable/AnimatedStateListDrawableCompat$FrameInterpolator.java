package androidx.appcompat.graphics.drawable;

import android.animation.TimeInterpolator;
import android.graphics.drawable.AnimationDrawable;

/** AnimatedStateListDrawableCompat.java */
class AnimatedStateListDrawableCompat$FrameInterpolator implements TimeInterpolator {
    private int[] mFrameTimes;
    private int mFrames;
    private int mTotalDuration;

    public AnimatedStateListDrawableCompat$FrameInterpolator(AnimationDrawable animationDrawable, boolean flag) {
        this.updateFrames(animationDrawable, flag);
    }

    public float getInterpolation(float amount) {
        int number = (int)(amount * this.mTotalDuration + 0.5F);
        int mFrames = this.mFrames;
        int[] mFrameTimes = this.mFrameTimes;

        int number2;
        for (number2 = 0; number2 < mFrames; number2++) {
            int number3 = mFrameTimes[number2];
            if (number < number3) {
                break;
            }

            number -= number3;
        }

        if (number2 < mFrames) {
            amount = (float)number / this.mTotalDuration;
        } else {
            amount = 0.0F;
        }

        return (float)number2 / mFrames + amount;
    }

    public int getTotalDuration() {
        return this.mTotalDuration;
    }

    public int updateFrames(AnimationDrawable animationDrawable, boolean flag) {
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        this.mFrames = numberOfFrames;
        int[] mFrameTimes = this.mFrameTimes;
        if (mFrameTimes == null || mFrameTimes.length < numberOfFrames) {
            this.mFrameTimes = new int[numberOfFrames];
        }

        mFrameTimes = this.mFrameTimes;
        int number = 0;

        int number2;
        for (number2 = 0; number < numberOfFrames; number++) {
            int duration;
            if (flag) {
                duration = numberOfFrames - number - 1;
            } else {
                duration = number;
            }

            duration = animationDrawable.getDuration(duration);
            mFrameTimes[number] = duration;
            number2 += duration;
        }

        this.mTotalDuration = number2;
        return number2;
    }
}
