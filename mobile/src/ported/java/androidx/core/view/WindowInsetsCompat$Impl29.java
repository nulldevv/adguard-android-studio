package androidx.core.view;

/** WindowInsetsCompat.java */
class WindowInsetsCompat$Impl29 extends androidx.core.view.WindowInsetsCompat$Impl28 {
    private androidx.core.graphics.Insets mMandatorySystemGestureInsets;
    private androidx.core.graphics.Insets mSystemGestureInsets;
    private androidx.core.graphics.Insets mTappableElementInsets;

    public WindowInsetsCompat$Impl29(androidx.core.view.WindowInsetsCompat windowInsetsCompat, android.view.WindowInsets windowInsets) {
        super(windowInsetsCompat, windowInsets);
        this.mSystemGestureInsets = null;
        this.mMandatorySystemGestureInsets = null;
        this.mTappableElementInsets = null;
    }

    public WindowInsetsCompat$Impl29(androidx.core.view.WindowInsetsCompat windowInsetsCompat, androidx.core.view.WindowInsetsCompat$Impl29 impl29) {
        super(windowInsetsCompat, (androidx.core.view.WindowInsetsCompat$Impl28) impl29);
        this.mSystemGestureInsets = null;
        this.mMandatorySystemGestureInsets = null;
        this.mTappableElementInsets = null;
    }

    public androidx.core.graphics.Insets getMandatorySystemGestureInsets() {
        androidx.core.graphics.Insets insets = this.mMandatorySystemGestureInsets;
        if (insets != null) {
            return this.mMandatorySystemGestureInsets;
        }
        android.view.WindowInsets windowInsets = this.mPlatformInsets;
        android.graphics.Insets insets2 = androidx.core.view.t0.a(windowInsets);
        androidx.core.graphics.Insets insets3 = androidx.core.graphics.Insets.toCompatInsets(insets2);
        this.mMandatorySystemGestureInsets = insets3;
        return this.mMandatorySystemGestureInsets;
    }

    public androidx.core.graphics.Insets getSystemGestureInsets() {
        androidx.core.graphics.Insets insets = this.mSystemGestureInsets;
        if (insets != null) {
            return this.mSystemGestureInsets;
        }
        android.view.WindowInsets windowInsets = this.mPlatformInsets;
        android.graphics.Insets insets2 = androidx.core.view.u0.a(windowInsets);
        androidx.core.graphics.Insets insets3 = androidx.core.graphics.Insets.toCompatInsets(insets2);
        this.mSystemGestureInsets = insets3;
        return this.mSystemGestureInsets;
    }

    public androidx.core.graphics.Insets getTappableElementInsets() {
        androidx.core.graphics.Insets insets = this.mTappableElementInsets;
        if (insets != null) {
            return this.mTappableElementInsets;
        }
        android.view.WindowInsets windowInsets = this.mPlatformInsets;
        android.graphics.Insets insets2 = androidx.core.view.r0.a(windowInsets);
        androidx.core.graphics.Insets insets3 = androidx.core.graphics.Insets.toCompatInsets(insets2);
        this.mTappableElementInsets = insets3;
        return this.mTappableElementInsets;
    }

    public androidx.core.view.WindowInsetsCompat inset(int value, int value2, int value3, int value4) {
        android.view.WindowInsets windowInsets = this.mPlatformInsets;
        android.view.WindowInsets windowInsets2 = androidx.core.view.s0.a(windowInsets, value, value2, value3, value4);
        return androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(windowInsets2);
    }

    public void setStableInsets(androidx.core.graphics.Insets insets) {

    }
}
