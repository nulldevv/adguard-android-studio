package androidx.core.app;

/** BundleCompat.java */
public final class BundleCompat {
    private BundleCompat() {}

    public static android.os.IBinder getBinder(android.os.Bundle bundle, String text) {
        return bundle.getBinder(text);
    }

    public static void putBinder(android.os.Bundle bundle, String text, android.os.IBinder iBinder) {
        bundle.putBinder(text, iBinder);
    }
}
