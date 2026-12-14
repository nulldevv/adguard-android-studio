package androidx.core.app;

/** ActivityCompat.java */
class ActivityCompat$Api28Impl {
    private ActivityCompat$Api28Impl() {}

    public static Object requireViewById(android.app.Activity activity, int value) {
        android.view.View view = activity.requireViewById(value);
        return view;
    }
}
