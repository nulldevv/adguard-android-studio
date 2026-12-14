package io.sentry.android.replay;

/** ScreenshotRecorder.kt */
public final class q$d extends kotlin.jvm.internal.r implements t7.a {
    public final io.sentry.android.replay.q e;

    public q$d(io.sentry.android.replay.q item) {
        super(0);
        this.e = item;
    }

    public final android.graphics.Matrix a() {
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        io.sentry.android.replay.q item = this.e;
        io.sentry.android.replay.s item2 = item.n();
        float value = item2.e();
        io.sentry.android.replay.s item3 = item.n();
        float value2 = item3.f();
        matrix.preScale(value, value2);
        return matrix;
    }

    public Object invoke() {
        android.graphics.Matrix matrix = this.a();
        return matrix;
    }
}
