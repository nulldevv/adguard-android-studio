package io.sentry.android.replay;

/** ScreenshotRecorder.kt */
public final class q$g extends kotlin.jvm.internal.r implements t7.a {
    public final io.sentry.android.replay.q e;

    public q$g(io.sentry.android.replay.q item) {
        super(0);
        this.e = item;
    }

    public final android.graphics.Canvas a() {
        io.sentry.android.replay.q item = this.e;
        android.graphics.Bitmap bitmap = io.sentry.android.replay.q.f(item);
        return new android.graphics.Canvas(bitmap);
    }

    public Object invoke() {
        android.graphics.Canvas canvas = this.a();
        return canvas;
    }
}
