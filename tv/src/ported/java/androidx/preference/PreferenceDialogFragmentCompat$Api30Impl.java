package androidx.preference;

/** PreferenceDialogFragmentCompat.java */
class PreferenceDialogFragmentCompat$Api30Impl {
    private PreferenceDialogFragmentCompat$Api30Impl() {}

    public static void showIme(android.view.Window window) {
        android.view.View view = window.getDecorView();
        android.view.WindowInsetsController windowInsetsController = view.getWindowInsetsController();
        int value = android.view.WindowInsets.Type.ime();
        windowInsetsController.show(value);
    }
}
