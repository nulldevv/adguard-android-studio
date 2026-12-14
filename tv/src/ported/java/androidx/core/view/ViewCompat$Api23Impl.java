package androidx.core.view;

/** ViewCompat.java */
class ViewCompat$Api23Impl {
    private ViewCompat$Api23Impl() {}

    public static androidx.core.view.WindowInsetsCompat getRootWindowInsets(android.view.View view) {
        android.view.WindowInsets windowInsets = view.getRootWindowInsets();
        if (windowInsets != null) {
            androidx.core.view.WindowInsetsCompat windowInsetsCompat = androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(windowInsets);
            windowInsetsCompat.setRootWindowInsets(windowInsetsCompat);
            android.view.View view2 = view.getRootView();
            windowInsetsCompat.copyRootViewBounds(view2);
            return windowInsetsCompat;
        }
        return null;
    }

    public static int getScrollIndicators(android.view.View view) {
        return view.getScrollIndicators();
    }

    public static void setScrollIndicators(android.view.View view, int value) {
        view.setScrollIndicators(value);
    }

    public static void setScrollIndicators(android.view.View view, int value, int value2) {
        view.setScrollIndicators(value, value2);
    }
}
