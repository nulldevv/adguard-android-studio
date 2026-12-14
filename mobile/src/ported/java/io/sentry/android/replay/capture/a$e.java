package io.sentry.android.replay.capture;

/** BaseCaptureStrategy.kt */
public final class a$e extends kotlin.jvm.internal.r implements t7.a {
    public static final io.sentry.android.replay.capture.a$e e;

    static {
        io.sentry.android.replay.capture.a$e item = new io.sentry.android.replay.capture.a$e();
        e = item;
    }

    public a$e() {
        super(0);
    }

    public final java.util.concurrent.ScheduledExecutorService a() {
        io.sentry.android.replay.capture.a$c item = new io.sentry.android.replay.capture.a$c();
        return java.util.concurrent.Executors.newSingleThreadScheduledExecutor((java.util.concurrent.ThreadFactory) item);
    }

    public Object invoke() {
        java.util.concurrent.ScheduledExecutorService scheduledExecutorService = this.a();
        return scheduledExecutorService;
    }
}
