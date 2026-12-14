package androidx.core.view;

/** WindowInsetsCompat.java */
class WindowInsetsCompat$BuilderImpl30 extends androidx.core.view.WindowInsetsCompat$BuilderImpl29 {
    public WindowInsetsCompat$BuilderImpl30() {
        super();
    }

    public WindowInsetsCompat$BuilderImpl30(androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        super(windowInsetsCompat);
    }

    public void setInsets(int value, androidx.core.graphics.Insets insets) {
        android.view.WindowInsets.Builder builder = this.mPlatBuilder;
        int value2 = androidx.core.view.WindowInsetsCompat$TypeImpl30.toPlatformType(value);
        android.graphics.Insets insets2 = insets.toPlatformInsets();
        androidx.core.view.o0.a(builder, value2, insets2);
    }

    public void setInsetsIgnoringVisibility(int value, androidx.core.graphics.Insets insets) {
        android.view.WindowInsets.Builder builder = this.mPlatBuilder;
        int value2 = androidx.core.view.WindowInsetsCompat$TypeImpl30.toPlatformType(value);
        android.graphics.Insets insets2 = insets.toPlatformInsets();
        androidx.core.view.q0.a(builder, value2, insets2);
    }

    public void setVisible(int value, boolean flag) {
        android.view.WindowInsets.Builder builder = this.mPlatBuilder;
        int value2 = androidx.core.view.WindowInsetsCompat$TypeImpl30.toPlatformType(value);
        androidx.core.view.p0.a(builder, value2, flag);
    }
}
