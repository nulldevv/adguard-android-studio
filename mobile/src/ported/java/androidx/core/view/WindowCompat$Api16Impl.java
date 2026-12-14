package androidx.core.view;

/** WindowCompat.java */
class WindowCompat$Api16Impl {
    private WindowCompat$Api16Impl() {}

    public static void setDecorFitsSystemWindows(android.view.Window window, boolean flag) {
        android.view.View view = window.getDecorView();
        int value = view.getSystemUiVisibility();
        if (!flag) {
            int value2 = (value | 1792);
            view.setSystemUiVisibility(value2);
            return;
        }
        int value3 = (value & -1793);
        view.setSystemUiVisibility(value3);
    }
}
