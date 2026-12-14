package androidx.core.app;

/** DialogCompat.java */
public class DialogCompat {
    private DialogCompat() {}

    public static android.view.View requireViewById(android.app.Dialog dialog, int value) {
        Object object = androidx.core.app.DialogCompat$Api28Impl.requireViewById(dialog, value);
        return (android.view.View) object;
    }
}
