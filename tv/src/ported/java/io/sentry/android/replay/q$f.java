package io.sentry.android.replay;

/** ScreenshotRecorder.kt */
public final class q$f extends kotlin.jvm.internal.r implements B6.a {
    public static final io.sentry.android.replay.q$f e;

    static {
        io.sentry.android.replay.q$f item = new io.sentry.android.replay.q$f();
        e = item;
    }

    public q$f() {
        super(0);
    }

    public final android.graphics.Bitmap a() {
        android.graphics.Bitmap.Config config = android.graphics.Bitmap.Config.ARGB_8888;
        android.graphics.Bitmap bitmap = android.graphics.Bitmap.createBitmap(1, 1, config);
        kotlin.jvm.internal.p.e((Object) bitmap, "createBitmap(\n          \u2026onfig.ARGB_8888\n        )");
        return bitmap;
    }

    public Object invoke() {
        android.graphics.Bitmap bitmap = this.a();
        return bitmap;
    }
}
