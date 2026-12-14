package androidx.core.view;

/** WindowInsetsCompat.java */
public final class WindowInsetsCompat$Builder {
    private final androidx.core.view.WindowInsetsCompat$BuilderImpl mImpl;

    public WindowInsetsCompat$Builder() {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 30) {
            if (value < 29) {
                androidx.core.view.WindowInsetsCompat$BuilderImpl20 builderImpl20 = new androidx.core.view.WindowInsetsCompat$BuilderImpl20();
                this.mImpl = builderImpl20;
                return;
            }
            androidx.core.view.WindowInsetsCompat$BuilderImpl29 builderImpl29 = new androidx.core.view.WindowInsetsCompat$BuilderImpl29();
            this.mImpl = builderImpl29;
            return;
        }
        androidx.core.view.WindowInsetsCompat$BuilderImpl30 builderImpl30 = new androidx.core.view.WindowInsetsCompat$BuilderImpl30();
        this.mImpl = builderImpl30;
    }

    public WindowInsetsCompat$Builder(androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 30) {
            if (value < 29) {
                androidx.core.view.WindowInsetsCompat$BuilderImpl20 builderImpl20 = new androidx.core.view.WindowInsetsCompat$BuilderImpl20(windowInsetsCompat);
                this.mImpl = builderImpl20;
                return;
            }
            androidx.core.view.WindowInsetsCompat$BuilderImpl29 builderImpl29 = new androidx.core.view.WindowInsetsCompat$BuilderImpl29(windowInsetsCompat);
            this.mImpl = builderImpl29;
            return;
        }
        androidx.core.view.WindowInsetsCompat$BuilderImpl30 builderImpl30 = new androidx.core.view.WindowInsetsCompat$BuilderImpl30(windowInsetsCompat);
        this.mImpl = builderImpl30;
    }

    public androidx.core.view.WindowInsetsCompat build() {
        androidx.core.view.WindowInsetsCompat$BuilderImpl builderImpl = this.mImpl;
        return builderImpl.build();
    }

    public androidx.core.view.WindowInsetsCompat$Builder setDisplayCutout(androidx.core.view.DisplayCutoutCompat displayCutoutCompat) {
        androidx.core.view.WindowInsetsCompat$BuilderImpl builderImpl = this.mImpl;
        builderImpl.setDisplayCutout(displayCutoutCompat);
        return this;
    }

    public androidx.core.view.WindowInsetsCompat$Builder setInsets(int value, androidx.core.graphics.Insets insets) {
        androidx.core.view.WindowInsetsCompat$BuilderImpl builderImpl = this.mImpl;
        builderImpl.setInsets(value, insets);
        return this;
    }

    public androidx.core.view.WindowInsetsCompat$Builder setInsetsIgnoringVisibility(int value, androidx.core.graphics.Insets insets) {
        androidx.core.view.WindowInsetsCompat$BuilderImpl builderImpl = this.mImpl;
        builderImpl.setInsetsIgnoringVisibility(value, insets);
        return this;
    }

    public androidx.core.view.WindowInsetsCompat$Builder setMandatorySystemGestureInsets(androidx.core.graphics.Insets insets) {
        androidx.core.view.WindowInsetsCompat$BuilderImpl builderImpl = this.mImpl;
        builderImpl.setMandatorySystemGestureInsets(insets);
        return this;
    }

    public androidx.core.view.WindowInsetsCompat$Builder setStableInsets(androidx.core.graphics.Insets insets) {
        androidx.core.view.WindowInsetsCompat$BuilderImpl builderImpl = this.mImpl;
        builderImpl.setStableInsets(insets);
        return this;
    }

    public androidx.core.view.WindowInsetsCompat$Builder setSystemGestureInsets(androidx.core.graphics.Insets insets) {
        androidx.core.view.WindowInsetsCompat$BuilderImpl builderImpl = this.mImpl;
        builderImpl.setSystemGestureInsets(insets);
        return this;
    }

    public androidx.core.view.WindowInsetsCompat$Builder setSystemWindowInsets(androidx.core.graphics.Insets insets) {
        androidx.core.view.WindowInsetsCompat$BuilderImpl builderImpl = this.mImpl;
        builderImpl.setSystemWindowInsets(insets);
        return this;
    }

    public androidx.core.view.WindowInsetsCompat$Builder setTappableElementInsets(androidx.core.graphics.Insets insets) {
        androidx.core.view.WindowInsetsCompat$BuilderImpl builderImpl = this.mImpl;
        builderImpl.setTappableElementInsets(insets);
        return this;
    }

    public androidx.core.view.WindowInsetsCompat$Builder setVisible(int value, boolean flag) {
        androidx.core.view.WindowInsetsCompat$BuilderImpl builderImpl = this.mImpl;
        builderImpl.setVisible(value, flag);
        return this;
    }
}
