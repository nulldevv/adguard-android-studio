package androidx.activity;

/** PipHintTracker.kt */
public final class Api19Impl {
    public static final androidx.activity.Api19Impl INSTANCE;

    static {
        androidx.activity.Api19Impl api19Impl = new androidx.activity.Api19Impl();
        INSTANCE = api19Impl;
    }

    private Api19Impl() {}

    public final boolean isAttachedToWindow(android.view.View view) {
        return view.isAttachedToWindow();
    }
}
