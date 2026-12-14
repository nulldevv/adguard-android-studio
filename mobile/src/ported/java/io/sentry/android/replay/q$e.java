package io.sentry.android.replay;

/** ScreenshotRecorder.kt */
public final class q$e extends kotlin.jvm.internal.r implements t7.a {
    public static final io.sentry.android.replay.q$e e;

    static {
        io.sentry.android.replay.q$e item = new io.sentry.android.replay.q$e();
        e = item;
    }

    public q$e() {
        super(0);
    }

    public final java.util.concurrent.ScheduledExecutorService a() {
        io.sentry.android.replay.q$a item = new io.sentry.android.replay.q$a();
        return java.util.concurrent.Executors.newSingleThreadScheduledExecutor((java.util.concurrent.ThreadFactory) item);
    }

    public Object invoke() {
        java.util.concurrent.ScheduledExecutorService scheduledExecutorService = this.a();
        return scheduledExecutorService;
    }
}
