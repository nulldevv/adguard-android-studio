package androidx.core.view;

/** WindowInsetsControllerCompat.java */
public final class WindowInsetsControllerCompat {
    public static final int BEHAVIOR_DEFAULT = 1;
    public static final int BEHAVIOR_SHOW_BARS_BY_SWIPE = 1;
    public static final int BEHAVIOR_SHOW_BARS_BY_TOUCH = 0;
    public static final int BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE = 2;
    private final androidx.core.view.WindowInsetsControllerCompat$Impl mImpl;

    public WindowInsetsControllerCompat(android.view.Window window, android.view.View view) {
        androidx.core.view.SoftwareKeyboardControllerCompat softwareKeyboardControllerCompat = new androidx.core.view.SoftwareKeyboardControllerCompat(view);
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 30) {
            androidx.core.view.WindowInsetsControllerCompat$Impl26 impl26 = new androidx.core.view.WindowInsetsControllerCompat$Impl26(window, softwareKeyboardControllerCompat);
            this.mImpl = impl26;
            return;
        }
        androidx.core.view.WindowInsetsControllerCompat$Impl30 impl30 = new androidx.core.view.WindowInsetsControllerCompat$Impl30(window, this, softwareKeyboardControllerCompat);
        this.mImpl = impl30;
    }

    private WindowInsetsControllerCompat(android.view.WindowInsetsController windowInsetsController) {
        androidx.core.view.SoftwareKeyboardControllerCompat softwareKeyboardControllerCompat = new androidx.core.view.SoftwareKeyboardControllerCompat(windowInsetsController);
        androidx.core.view.WindowInsetsControllerCompat$Impl30 impl30 = new androidx.core.view.WindowInsetsControllerCompat$Impl30(windowInsetsController, this, softwareKeyboardControllerCompat);
        this.mImpl = impl30;
    }

    public static androidx.core.view.WindowInsetsControllerCompat toWindowInsetsControllerCompat(android.view.WindowInsetsController windowInsetsController) {
        return new androidx.core.view.WindowInsetsControllerCompat(windowInsetsController);
    }

    public void addOnControllableInsetsChangedListener(androidx.core.view.WindowInsetsControllerCompat$OnControllableInsetsChangedListener onControllableInsetsChangedListener) {
        androidx.core.view.WindowInsetsControllerCompat$Impl impl = this.mImpl;
        impl.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
    }

    public void controlWindowInsetsAnimation(int value, long value2, android.view.animation.Interpolator interpolator, android.os.CancellationSignal cancellationSignal, androidx.core.view.WindowInsetsAnimationControlListenerCompat windowInsetsAnimationControlListenerCompat) {
        androidx.core.view.WindowInsetsControllerCompat$Impl impl = this.mImpl;
        impl.controlWindowInsetsAnimation(value, value2, interpolator, cancellationSignal, windowInsetsAnimationControlListenerCompat);
    }

    public int getSystemBarsBehavior() {
        androidx.core.view.WindowInsetsControllerCompat$Impl impl = this.mImpl;
        return impl.getSystemBarsBehavior();
    }

    public void hide(int value) {
        androidx.core.view.WindowInsetsControllerCompat$Impl impl = this.mImpl;
        impl.hide(value);
    }

    public boolean isAppearanceLightNavigationBars() {
        androidx.core.view.WindowInsetsControllerCompat$Impl impl = this.mImpl;
        return impl.isAppearanceLightNavigationBars();
    }

    public boolean isAppearanceLightStatusBars() {
        androidx.core.view.WindowInsetsControllerCompat$Impl impl = this.mImpl;
        return impl.isAppearanceLightStatusBars();
    }

    public void removeOnControllableInsetsChangedListener(androidx.core.view.WindowInsetsControllerCompat$OnControllableInsetsChangedListener onControllableInsetsChangedListener) {
        androidx.core.view.WindowInsetsControllerCompat$Impl impl = this.mImpl;
        impl.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
    }

    public void setAppearanceLightNavigationBars(boolean flag) {
        androidx.core.view.WindowInsetsControllerCompat$Impl impl = this.mImpl;
        impl.setAppearanceLightNavigationBars(flag);
    }

    public void setAppearanceLightStatusBars(boolean flag) {
        androidx.core.view.WindowInsetsControllerCompat$Impl impl = this.mImpl;
        impl.setAppearanceLightStatusBars(flag);
    }

    public void setSystemBarsBehavior(int value) {
        androidx.core.view.WindowInsetsControllerCompat$Impl impl = this.mImpl;
        impl.setSystemBarsBehavior(value);
    }

    public void show(int value) {
        androidx.core.view.WindowInsetsControllerCompat$Impl impl = this.mImpl;
        impl.show(value);
    }
}
