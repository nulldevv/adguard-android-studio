package androidx.core.os;

/** HandlerCompat.java */
class HandlerCompat$Api28Impl {
    private HandlerCompat$Api28Impl() {}

    public static android.os.Handler createAsync(android.os.Looper looper) {
        return android.os.Handler.createAsync(looper);
    }

    public static android.os.Handler createAsync(android.os.Looper looper, android.os.Handler.Callback callback) {
        return android.os.Handler.createAsync(looper, callback);
    }

    public static boolean postDelayed(android.os.Handler handler, Runnable runnable, Object object, long value) {
        return handler.postDelayed(runnable, object, value);
    }
}
