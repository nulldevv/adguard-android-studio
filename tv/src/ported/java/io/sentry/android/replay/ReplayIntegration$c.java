package io.sentry.android.replay;

/** ReplayIntegration.kt */
public final class ReplayIntegration$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final android.graphics.Bitmap e;
    public final kotlin.jvm.internal.F i;
    public final io.sentry.android.replay.ReplayIntegration j;

    public ReplayIntegration$c(android.graphics.Bitmap bitmap, kotlin.jvm.internal.F item, io.sentry.android.replay.ReplayIntegration replayIntegration) {
        super(2);
        this.e = bitmap;
        this.i = item;
        this.j = replayIntegration;
    }

    public final void a(io.sentry.android.replay.h item, long value) {
        kotlin.jvm.internal.p.f((Object) item, "$this$onScreenshotRecorded");
        android.graphics.Bitmap bitmap = this.e;
        kotlin.jvm.internal.F item2 = this.i;
        Object object = item2.e;
        String text = (String) object;
        item.B(bitmap, value, text);
        io.sentry.android.replay.ReplayIntegration replayIntegration = this.j;
        io.sentry.android.replay.ReplayIntegration.T(replayIntegration);
    }

    public Object invoke(Object object, Object object2) {
        io.sentry.android.replay.h item = (io.sentry.android.replay.h) object;
        Number number = (Number) object2;
        long value = number.longValue();
        this.a(item, value);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
