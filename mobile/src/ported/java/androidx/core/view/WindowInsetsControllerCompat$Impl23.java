package androidx.core.view;

/** WindowInsetsControllerCompat.java */
class WindowInsetsControllerCompat$Impl23 extends androidx.core.view.WindowInsetsControllerCompat$Impl20 {
    public WindowInsetsControllerCompat$Impl23(android.view.Window window, androidx.core.view.SoftwareKeyboardControllerCompat softwareKeyboardControllerCompat) {
        super(window, softwareKeyboardControllerCompat);
    }

    public boolean isAppearanceLightStatusBars() {
        android.view.Window window = this.mWindow;
        android.view.View view = window.getDecorView();
        int value = view.getSystemUiVisibility();
        int value2 = (value & 8192);
        if (value2 == 0) {
            return false;
        }
        return true;
    }

    public void setAppearanceLightStatusBars(boolean flag) {
        if (!flag) {
            this.unsetSystemUiFlag(8192);
            return;
        }
        this.unsetWindowFlag(0x4000000);
        this.setWindowFlag(-2147483648);
        this.setSystemUiFlag(8192);
    }
}
