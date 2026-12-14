package androidx.core.provider;

/** CalleeHandler.java */
class CalleeHandler {
    private CalleeHandler() {}

    public static android.os.Handler create() {
        android.os.Looper looper = android.os.Looper.myLooper();
        if (looper != null) {
            return new android.os.Handler();
        }
        android.os.Looper looper2 = android.os.Looper.getMainLooper();
        android.os.Handler handler = new android.os.Handler(looper2);
        return handler;
    }
}
