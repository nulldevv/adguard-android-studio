package androidx.core.view;

/** WindowInsetsCompat.java */
class WindowInsetsCompat$Impl21 extends androidx.core.view.WindowInsetsCompat$Impl20 {
    private androidx.core.graphics.Insets mStableInsets;

    public WindowInsetsCompat$Impl21(androidx.core.view.WindowInsetsCompat windowInsetsCompat, android.view.WindowInsets windowInsets) {
        super(windowInsetsCompat, windowInsets);
        this.mStableInsets = null;
    }

    public WindowInsetsCompat$Impl21(androidx.core.view.WindowInsetsCompat windowInsetsCompat, androidx.core.view.WindowInsetsCompat$Impl21 impl21) {
        super(windowInsetsCompat, (androidx.core.view.WindowInsetsCompat$Impl20) impl21);
        this.mStableInsets = null;
        androidx.core.graphics.Insets insets = impl21.mStableInsets;
        this.mStableInsets = insets;
    }

    public androidx.core.view.WindowInsetsCompat consumeStableInsets() {
        android.view.WindowInsets windowInsets = this.mPlatformInsets;
        android.view.WindowInsets windowInsets2 = windowInsets.consumeStableInsets();
        return androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(windowInsets2);
    }

    public androidx.core.view.WindowInsetsCompat consumeSystemWindowInsets() {
        android.view.WindowInsets windowInsets = this.mPlatformInsets;
        android.view.WindowInsets windowInsets2 = windowInsets.consumeSystemWindowInsets();
        return androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(windowInsets2);
    }

    public final androidx.core.graphics.Insets getStableInsets() {
        androidx.core.graphics.Insets insets = this.mStableInsets;
        if (insets != null) {
            return this.mStableInsets;
        }
        android.view.WindowInsets windowInsets = this.mPlatformInsets;
        int value = windowInsets.getStableInsetLeft();
        android.view.WindowInsets windowInsets2 = this.mPlatformInsets;
        int value2 = windowInsets2.getStableInsetTop();
        android.view.WindowInsets windowInsets3 = this.mPlatformInsets;
        int value3 = windowInsets3.getStableInsetRight();
        android.view.WindowInsets windowInsets4 = this.mPlatformInsets;
        int value4 = windowInsets4.getStableInsetBottom();
        androidx.core.graphics.Insets insets2 = androidx.core.graphics.Insets.of(value, value2, value3, value4);
        this.mStableInsets = insets2;
        return this.mStableInsets;
    }

    public boolean isConsumed() {
        android.view.WindowInsets windowInsets = this.mPlatformInsets;
        return windowInsets.isConsumed();
    }

    public void setStableInsets(androidx.core.graphics.Insets insets) {
        this.mStableInsets = insets;
    }
}
