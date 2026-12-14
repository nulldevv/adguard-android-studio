package androidx.core.os;

/** HandlerCompat.java */
class HandlerCompat$Api29Impl {
    private HandlerCompat$Api29Impl() {}

    public static boolean hasCallbacks(android.os.Handler handler, Runnable runnable) {
        return handler.hasCallbacks(runnable);
    }
}
