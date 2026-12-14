package androidx.core.view;

/** WindowInsetsCompat.java */
class WindowInsetsCompat$BuilderImpl29 extends androidx.core.view.WindowInsetsCompat$BuilderImpl {
    final android.view.WindowInsets.Builder mPlatBuilder;

    public WindowInsetsCompat$BuilderImpl29() {
        super();
        android.view.WindowInsets.Builder builder = androidx.core.splashscreen.h.a();
        this.mPlatBuilder = builder;
    }

    public WindowInsetsCompat$BuilderImpl29(androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        super(windowInsetsCompat);
        android.view.WindowInsets windowInsets = windowInsetsCompat.toWindowInsets();
        if (windowInsets == null) {
            android.view.WindowInsets.Builder builder = androidx.core.splashscreen.h.a();
            this.mPlatBuilder = builder;
            return;
        }
        android.view.WindowInsets.Builder builder2 = androidx.core.view.n0.a(windowInsets);
        this.mPlatBuilder = builder2;
    }

    public androidx.core.view.WindowInsetsCompat build() {
        this.applyInsetTypes();
        android.view.WindowInsets.Builder builder = this.mPlatBuilder;
        android.view.WindowInsets windowInsets = androidx.core.splashscreen.f.a(builder);
        androidx.core.view.WindowInsetsCompat windowInsetsCompat = androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(windowInsets);
        androidx.core.graphics.Insets[] array = this.mInsetsTypeMask;
        windowInsetsCompat.setOverriddenInsets(array);
        return windowInsetsCompat;
    }

    public void setDisplayCutout(androidx.core.view.DisplayCutoutCompat displayCutoutCompat) {
        android.view.WindowInsets.Builder builder = this.mPlatBuilder;
        if (displayCutoutCompat == null) {
            androidx.core.view.m0.a(builder, (android.view.DisplayCutout) null);
            return;
        }
        android.view.DisplayCutout displayCutout = displayCutoutCompat.unwrap();
        androidx.core.view.m0.a(builder, displayCutout);
    }

    public void setMandatorySystemGestureInsets(androidx.core.graphics.Insets insets) {
        android.view.WindowInsets.Builder builder = this.mPlatBuilder;
        android.graphics.Insets insets2 = insets.toPlatformInsets();
        androidx.core.view.k0.a(builder, insets2);
    }

    public void setStableInsets(androidx.core.graphics.Insets insets) {
        android.view.WindowInsets.Builder builder = this.mPlatBuilder;
        android.graphics.Insets insets2 = insets.toPlatformInsets();
        androidx.core.view.i0.a(builder, insets2);
    }

    public void setSystemGestureInsets(androidx.core.graphics.Insets insets) {
        android.view.WindowInsets.Builder builder = this.mPlatBuilder;
        android.graphics.Insets insets2 = insets.toPlatformInsets();
        androidx.core.view.j0.a(builder, insets2);
    }

    public void setSystemWindowInsets(androidx.core.graphics.Insets insets) {
        android.view.WindowInsets.Builder builder = this.mPlatBuilder;
        android.graphics.Insets insets2 = insets.toPlatformInsets();
        androidx.core.view.h0.a(builder, insets2);
    }

    public void setTappableElementInsets(androidx.core.graphics.Insets insets) {
        android.view.WindowInsets.Builder builder = this.mPlatBuilder;
        android.graphics.Insets insets2 = insets.toPlatformInsets();
        androidx.core.view.l0.a(builder, insets2);
    }
}
