package androidx.core.view;

/** WindowCompat.java */
public final class WindowCompat {
    public static final int FEATURE_ACTION_BAR = 8;
    public static final int FEATURE_ACTION_BAR_OVERLAY = 9;
    public static final int FEATURE_ACTION_MODE_OVERLAY = 10;

    private WindowCompat() {}

    public static androidx.core.view.WindowInsetsControllerCompat getInsetsController(android.view.Window window, android.view.View view) {
        return new androidx.core.view.WindowInsetsControllerCompat(window, view);
    }

    public static android.view.View requireViewById(android.view.Window window, int value) {
        Object object = androidx.core.view.WindowCompat$Api28Impl.requireViewById(window, value);
        return (android.view.View) object;
    }

    public static void setDecorFitsSystemWindows(android.view.Window window, boolean flag) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 30) {
            androidx.core.view.WindowCompat$Api16Impl.setDecorFitsSystemWindows(window, flag);
            return;
        }
        androidx.core.view.WindowCompat$Api30Impl.setDecorFitsSystemWindows(window, flag);
    }
}
