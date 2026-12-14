package androidx.core.view;

/** WindowInsetsControllerCompat.java */
class WindowInsetsControllerCompat$Impl26 extends androidx.core.view.WindowInsetsControllerCompat$Impl23 {
    public WindowInsetsControllerCompat$Impl26(android.view.Window window, androidx.core.view.SoftwareKeyboardControllerCompat softwareKeyboardControllerCompat) {
        super(window, softwareKeyboardControllerCompat);
    }

    public boolean isAppearanceLightNavigationBars() {
        android.view.Window window = this.mWindow;
        android.view.View view = window.getDecorView();
        int value = view.getSystemUiVisibility();
        int value2 = (value & 16);
        if (value2 == 0) {
            return false;
        }
        return true;
    }

    public void setAppearanceLightNavigationBars(boolean flag) {
        if (!flag) {
            this.unsetSystemUiFlag(16);
            return;
        }
        this.unsetWindowFlag(0x8000000);
        this.setWindowFlag(-2147483648);
        this.setSystemUiFlag(16);
    }
}
