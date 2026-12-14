package androidx.preference;

/** PreferenceDialogFragment.java */
class PreferenceDialogFragment$Api30Impl {
    private PreferenceDialogFragment$Api30Impl() {}

    public static void showIme(android.view.Window window) {
        android.view.View view = window.getDecorView();
        android.view.WindowInsetsController windowInsetsController = view.getWindowInsetsController();
        int value = android.view.WindowInsets.Type.ime();
        windowInsetsController.show(value);
    }
}
