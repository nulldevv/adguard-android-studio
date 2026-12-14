package androidx.core.view;

/** WindowInsetsCompat.java */
class WindowInsetsCompat$Impl30 extends androidx.core.view.WindowInsetsCompat$Impl29 {
    static final androidx.core.view.WindowInsetsCompat CONSUMED;

    static {
        android.view.WindowInsets windowInsets = androidx.core.view.x0.a();
        androidx.core.view.WindowInsetsCompat windowInsetsCompat = androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(windowInsets);
        CONSUMED = windowInsetsCompat;
    }

    public WindowInsetsCompat$Impl30(androidx.core.view.WindowInsetsCompat windowInsetsCompat, android.view.WindowInsets windowInsets) {
        super(windowInsetsCompat, windowInsets);
    }

    public WindowInsetsCompat$Impl30(androidx.core.view.WindowInsetsCompat windowInsetsCompat, androidx.core.view.WindowInsetsCompat$Impl30 impl30) {
        super(windowInsetsCompat, (androidx.core.view.WindowInsetsCompat$Impl29) impl30);
    }

    public final void copyRootViewBounds(android.view.View view) {

    }

    public androidx.core.graphics.Insets getInsets(int value) {
        android.view.WindowInsets windowInsets = this.mPlatformInsets;
        int value2 = androidx.core.view.WindowInsetsCompat$TypeImpl30.toPlatformType(value);
        android.graphics.Insets insets = androidx.core.view.w0.a(windowInsets, value2);
        return androidx.core.graphics.Insets.toCompatInsets(insets);
    }

    public androidx.core.graphics.Insets getInsetsIgnoringVisibility(int value) {
        android.view.WindowInsets windowInsets = this.mPlatformInsets;
        int value2 = androidx.core.view.WindowInsetsCompat$TypeImpl30.toPlatformType(value);
        android.graphics.Insets insets = androidx.core.view.v0.a(windowInsets, value2);
        return androidx.core.graphics.Insets.toCompatInsets(insets);
    }

    public boolean isVisible(int value) {
        android.view.WindowInsets windowInsets = this.mPlatformInsets;
        int value2 = androidx.core.view.WindowInsetsCompat$TypeImpl30.toPlatformType(value);
        return androidx.core.view.y0.a(windowInsets, value2);
    }
}
