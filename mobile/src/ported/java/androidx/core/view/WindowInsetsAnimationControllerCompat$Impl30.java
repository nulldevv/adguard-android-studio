package androidx.core.view;

/** WindowInsetsAnimationControllerCompat.java */
class WindowInsetsAnimationControllerCompat$Impl30 extends androidx.core.view.WindowInsetsAnimationControllerCompat$Impl {
    private final android.view.WindowInsetsAnimationController mController;

    public WindowInsetsAnimationControllerCompat$Impl30(android.view.WindowInsetsAnimationController windowInsetsAnimationController) {
        super();
        this.mController = windowInsetsAnimationController;
    }

    public void finish(boolean flag) {
        android.view.WindowInsetsAnimationController windowInsetsAnimationController = this.mController;
        androidx.core.view.X.a(windowInsetsAnimationController, flag);
    }

    public float getCurrentAlpha() {
        android.view.WindowInsetsAnimationController windowInsetsAnimationController = this.mController;
        return androidx.core.view.c0.a(windowInsetsAnimationController);
    }

    public float getCurrentFraction() {
        android.view.WindowInsetsAnimationController windowInsetsAnimationController = this.mController;
        return androidx.core.view.b0.a(windowInsetsAnimationController);
    }

    public androidx.core.graphics.Insets getCurrentInsets() {
        android.view.WindowInsetsAnimationController windowInsetsAnimationController = this.mController;
        android.graphics.Insets insets = androidx.core.view.d0.a(windowInsetsAnimationController);
        return androidx.core.graphics.Insets.toCompatInsets(insets);
    }

    public androidx.core.graphics.Insets getHiddenStateInsets() {
        android.view.WindowInsetsAnimationController windowInsetsAnimationController = this.mController;
        android.graphics.Insets insets = androidx.core.view.g0.a(windowInsetsAnimationController);
        return androidx.core.graphics.Insets.toCompatInsets(insets);
    }

    public androidx.core.graphics.Insets getShownStateInsets() {
        android.view.WindowInsetsAnimationController windowInsetsAnimationController = this.mController;
        android.graphics.Insets insets = androidx.core.view.Y.a(windowInsetsAnimationController);
        return androidx.core.graphics.Insets.toCompatInsets(insets);
    }

    public int getTypes() {
        android.view.WindowInsetsAnimationController windowInsetsAnimationController = this.mController;
        return androidx.core.view.Z.a(windowInsetsAnimationController);
    }

    public boolean isCancelled() {
        android.view.WindowInsetsAnimationController windowInsetsAnimationController = this.mController;
        return androidx.core.view.e0.a(windowInsetsAnimationController);
    }

    public boolean isFinished() {
        android.view.WindowInsetsAnimationController windowInsetsAnimationController = this.mController;
        return androidx.core.view.a0.a(windowInsetsAnimationController);
    }

    public void setInsetsAndAlpha(androidx.core.graphics.Insets insets, float value, float value2) {
        android.view.WindowInsetsAnimationController windowInsetsAnimationController = this.mController;
        if (insets != null) {
            android.graphics.Insets insets2 = insets.toPlatformInsets();
            androidx.core.view.f0.a(windowInsetsAnimationController, insets2, value, value2);
            return;
        }
        androidx.core.view.f0.a(windowInsetsAnimationController, (android.graphics.Insets) null, value, value2);
    }
}
