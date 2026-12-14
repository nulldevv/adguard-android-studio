package androidx.activity;

/** BackEventCompat.kt */
public final class Api34Impl {
    public static final androidx.activity.Api34Impl INSTANCE;

    static {
        androidx.activity.Api34Impl api34Impl = new androidx.activity.Api34Impl();
        INSTANCE = api34Impl;
    }

    private Api34Impl() {}

    public final android.window.BackEvent createOnBackEvent(float value, float value2, float value3, int value4) {
        return new android.window.BackEvent(value, value2, value3, value4);
    }

    public final float progress(android.window.BackEvent backEvent) {
        kotlin.jvm.internal.p.g((Object) backEvent, "backEvent");
        return backEvent.getProgress();
    }

    public final int swipeEdge(android.window.BackEvent backEvent) {
        kotlin.jvm.internal.p.g((Object) backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    public final float touchX(android.window.BackEvent backEvent) {
        kotlin.jvm.internal.p.g((Object) backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    public final float touchY(android.window.BackEvent backEvent) {
        kotlin.jvm.internal.p.g((Object) backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
