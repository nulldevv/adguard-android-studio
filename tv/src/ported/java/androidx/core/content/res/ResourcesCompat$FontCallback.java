package androidx.core.content.res;

/** ResourcesCompat.java */
public abstract class ResourcesCompat$FontCallback {
    public ResourcesCompat$FontCallback() {}

    public static void a(androidx.core.content.res.ResourcesCompat$FontCallback fontCallback, android.graphics.Typeface typeface) {
        fontCallback.lambda$callbackSuccessAsync$0(typeface);
    }

    public static void b(androidx.core.content.res.ResourcesCompat$FontCallback fontCallback, int value) {
        fontCallback.lambda$callbackFailAsync$1(value);
    }

    public static android.os.Handler getHandler(android.os.Handler handler) {
        if (handler != null) {
            return handler;
        }
        android.os.Looper looper = android.os.Looper.getMainLooper();
        return new android.os.Handler(looper);
    }

    private void lambda$callbackFailAsync$1(int value) {
        this.onFontRetrievalFailed(value);
    }

    private void lambda$callbackSuccessAsync$0(android.graphics.Typeface typeface) {
        this.onFontRetrieved(typeface);
    }

    public final void callbackFailAsync(int value, android.os.Handler handler) {
        android.os.Handler handler2 = androidx.core.content.res.ResourcesCompat$FontCallback.getHandler(handler);
        androidx.core.content.res.b item = new androidx.core.content.res.b(this, value);
        handler2.post((Runnable) item);
    }

    public final void callbackSuccessAsync(android.graphics.Typeface typeface, android.os.Handler handler) {
        android.os.Handler handler2 = androidx.core.content.res.ResourcesCompat$FontCallback.getHandler(handler);
        androidx.core.content.res.a item = new androidx.core.content.res.a(this, typeface);
        handler2.post((Runnable) item);
    }

    public abstract void onFontRetrievalFailed(int value);

    public abstract void onFontRetrieved(android.graphics.Typeface typeface);
}
