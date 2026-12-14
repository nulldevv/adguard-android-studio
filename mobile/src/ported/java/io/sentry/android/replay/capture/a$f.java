package io.sentry.android.replay.capture;

/** BaseCaptureStrategy.kt */
public final class a$f extends kotlin.jvm.internal.r implements t7.a {
    public final java.util.concurrent.ScheduledExecutorService e;

    public a$f(java.util.concurrent.ScheduledExecutorService scheduledExecutorService) {
        super(0);
        this.e = scheduledExecutorService;
    }

    public final java.util.concurrent.ScheduledExecutorService a() {
        java.util.concurrent.ScheduledExecutorService scheduledExecutorService = this.e;
        if (scheduledExecutorService != null) {
            return scheduledExecutorService;
        }
        io.sentry.android.replay.capture.a$b item = new io.sentry.android.replay.capture.a$b();
        return java.util.concurrent.Executors.newSingleThreadScheduledExecutor((java.util.concurrent.ThreadFactory) item);
    }

    public Object invoke() {
        java.util.concurrent.ScheduledExecutorService scheduledExecutorService = this.a();
        return scheduledExecutorService;
    }
}
