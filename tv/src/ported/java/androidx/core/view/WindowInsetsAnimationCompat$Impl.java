package androidx.core.view;

/** WindowInsetsAnimationCompat.java */
class WindowInsetsAnimationCompat$Impl {
    private float mAlpha;
    private final long mDurationMillis;
    private float mFraction;
    private final android.view.animation.Interpolator mInterpolator;
    private final int mTypeMask;

    public WindowInsetsAnimationCompat$Impl(int value, android.view.animation.Interpolator interpolator, long value2) {
        this.mTypeMask = value;
        this.mInterpolator = interpolator;
        this.mDurationMillis = value2;
    }

    public float getAlpha() {
        return this.mAlpha;
    }

    public long getDurationMillis() {
        return this.mDurationMillis;
    }

    public float getFraction() {
        return this.mFraction;
    }

    public float getInterpolatedFraction() {
        android.view.animation.Interpolator interpolator = this.mInterpolator;
        if (interpolator == null) {
            return this.mFraction;
        }
        float value = this.mFraction;
        return ((android.animation.TimeInterpolator) interpolator).getInterpolation(value);
    }

    public android.view.animation.Interpolator getInterpolator() {
        return this.mInterpolator;
    }

    public int getTypeMask() {
        return this.mTypeMask;
    }

    public void setAlpha(float value) {
        this.mAlpha = value;
    }

    public void setFraction(float value) {
        this.mFraction = value;
    }
}
