package androidx.core.view;

/** WindowInsetsAnimationControllerCompat.java */
public final class WindowInsetsAnimationControllerCompat {
    private final androidx.core.view.WindowInsetsAnimationControllerCompat$Impl mImpl;

    public WindowInsetsAnimationControllerCompat(android.view.WindowInsetsAnimationController windowInsetsAnimationController) {
        androidx.core.view.WindowInsetsAnimationControllerCompat$Impl30 impl30 = new androidx.core.view.WindowInsetsAnimationControllerCompat$Impl30(windowInsetsAnimationController);
        this.mImpl = impl30;
    }

    public void finish(boolean flag) {
        androidx.core.view.WindowInsetsAnimationControllerCompat$Impl impl = this.mImpl;
        impl.finish(flag);
    }

    public float getCurrentAlpha() {
        androidx.core.view.WindowInsetsAnimationControllerCompat$Impl impl = this.mImpl;
        return impl.getCurrentAlpha();
    }

    public float getCurrentFraction() {
        androidx.core.view.WindowInsetsAnimationControllerCompat$Impl impl = this.mImpl;
        return impl.getCurrentFraction();
    }

    public androidx.core.graphics.Insets getCurrentInsets() {
        androidx.core.view.WindowInsetsAnimationControllerCompat$Impl impl = this.mImpl;
        return impl.getCurrentInsets();
    }

    public androidx.core.graphics.Insets getHiddenStateInsets() {
        androidx.core.view.WindowInsetsAnimationControllerCompat$Impl impl = this.mImpl;
        return impl.getHiddenStateInsets();
    }

    public androidx.core.graphics.Insets getShownStateInsets() {
        androidx.core.view.WindowInsetsAnimationControllerCompat$Impl impl = this.mImpl;
        return impl.getShownStateInsets();
    }

    public int getTypes() {
        androidx.core.view.WindowInsetsAnimationControllerCompat$Impl impl = this.mImpl;
        return impl.getTypes();
    }

    public boolean isCancelled() {
        androidx.core.view.WindowInsetsAnimationControllerCompat$Impl impl = this.mImpl;
        return impl.isCancelled();
    }

    public boolean isFinished() {
        androidx.core.view.WindowInsetsAnimationControllerCompat$Impl impl = this.mImpl;
        return impl.isFinished();
    }

    public boolean isReady() {
        boolean flag = this.isFinished();
        if (flag) {
            return false;
        }
        boolean flag2 = this.isCancelled();
        if (flag2) {
            return false;
        }
        return true;
    }

    public void setInsetsAndAlpha(androidx.core.graphics.Insets insets, float value, float value2) {
        androidx.core.view.WindowInsetsAnimationControllerCompat$Impl impl = this.mImpl;
        impl.setInsetsAndAlpha(insets, value, value2);
    }
}
