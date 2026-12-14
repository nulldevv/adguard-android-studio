package androidx.core.view;

/** SoftwareKeyboardControllerCompat.java */
public final class SoftwareKeyboardControllerCompat {
    private final androidx.core.view.SoftwareKeyboardControllerCompat$Impl mImpl;

    public SoftwareKeyboardControllerCompat(android.view.View view) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 30) {
            androidx.core.view.SoftwareKeyboardControllerCompat$Impl20 impl20 = new androidx.core.view.SoftwareKeyboardControllerCompat$Impl20(view);
            this.mImpl = impl20;
            return;
        }
        androidx.core.view.SoftwareKeyboardControllerCompat$Impl30 impl30 = new androidx.core.view.SoftwareKeyboardControllerCompat$Impl30(view);
        this.mImpl = impl30;
    }

    public SoftwareKeyboardControllerCompat(android.view.WindowInsetsController windowInsetsController) {
        androidx.core.view.SoftwareKeyboardControllerCompat$Impl30 impl30 = new androidx.core.view.SoftwareKeyboardControllerCompat$Impl30(windowInsetsController);
        this.mImpl = impl30;
    }

    public void hide() {
        androidx.core.view.SoftwareKeyboardControllerCompat$Impl impl = this.mImpl;
        impl.hide();
    }

    public void show() {
        androidx.core.view.SoftwareKeyboardControllerCompat$Impl impl = this.mImpl;
        impl.show();
    }
}
