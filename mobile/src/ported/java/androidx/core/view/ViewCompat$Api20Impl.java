package androidx.core.view;

/** ViewCompat.java */
class ViewCompat$Api20Impl {
    private ViewCompat$Api20Impl() {}

    public static android.view.WindowInsets dispatchApplyWindowInsets(android.view.View view, android.view.WindowInsets windowInsets) {
        return view.dispatchApplyWindowInsets(windowInsets);
    }

    public static android.view.WindowInsets onApplyWindowInsets(android.view.View view, android.view.WindowInsets windowInsets) {
        return view.onApplyWindowInsets(windowInsets);
    }

    public static void requestApplyInsets(android.view.View view) {
        view.requestApplyInsets();
    }
}
