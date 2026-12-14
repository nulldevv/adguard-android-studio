package androidx.core.view;

/** ViewCompat.java */
class ViewCompat$Api30Impl {
    private ViewCompat$Api30Impl() {}

    public static int getImportantForContentCapture(android.view.View view) {
        return view.getImportantForContentCapture();
    }

    public static CharSequence getStateDescription(android.view.View view) {
        return view.getStateDescription();
    }

    public static androidx.core.view.WindowInsetsControllerCompat getWindowInsetsController(android.view.View view) {
        android.view.WindowInsetsController windowInsetsController = view.getWindowInsetsController();
        if (windowInsetsController == null) {
            return null;
        }
        androidx.core.view.WindowInsetsControllerCompat windowInsetsControllerCompat = androidx.core.view.WindowInsetsControllerCompat.toWindowInsetsControllerCompat(windowInsetsController);
        return windowInsetsControllerCompat;
    }

    public static boolean isImportantForContentCapture(android.view.View view) {
        return view.isImportantForContentCapture();
    }

    public static void setImportantForContentCapture(android.view.View view, int value) {
        view.setImportantForContentCapture(value);
    }

    public static void setStateDescription(android.view.View view, CharSequence charSequence) {
        view.setStateDescription(charSequence);
    }
}
