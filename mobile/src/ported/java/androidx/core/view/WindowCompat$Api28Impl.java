package androidx.core.view;

/** WindowCompat.java */
class WindowCompat$Api28Impl {
    private WindowCompat$Api28Impl() {}

    public static Object requireViewById(android.view.Window window, int value) {
        android.view.View view = window.requireViewById(value);
        return view;
    }
}
