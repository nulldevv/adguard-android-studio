package androidx.core.app;

/** DialogCompat.java */
class DialogCompat$Api28Impl {
    private DialogCompat$Api28Impl() {}

    public static Object requireViewById(android.app.Dialog dialog, int value) {
        android.view.View view = dialog.requireViewById(value);
        return view;
    }
}
