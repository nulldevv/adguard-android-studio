package io.sentry.android.replay;

/** WindowRecorder.kt */
public final class w$c extends kotlin.jvm.internal.r implements B6.a {
    public static final io.sentry.android.replay.w$c e;

    static {
        io.sentry.android.replay.w$c item = new io.sentry.android.replay.w$c();
        e = item;
    }

    public w$c() {
        super(0);
    }

    public final java.util.concurrent.ScheduledExecutorService a() {
        io.sentry.android.replay.w$b item = new io.sentry.android.replay.w$b();
        return java.util.concurrent.Executors.newSingleThreadScheduledExecutor((java.util.concurrent.ThreadFactory) item);
    }

    public Object invoke() {
        java.util.concurrent.ScheduledExecutorService scheduledExecutorService = this.a();
        return scheduledExecutorService;
    }
}
