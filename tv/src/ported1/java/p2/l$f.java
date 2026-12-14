package p2;

/** DefaultThreading.android.kt */
public final class l$f extends kotlin.jvm.internal.r implements B6.a {
    public static final p2.l$f e;

    static {
        p2.l$f item = new p2.l$f();
        e = item;
    }

    public l$f() {
        super(0);
    }

    public final java.util.concurrent.ScheduledThreadPoolExecutor a() {
        p2.z item = new p2.z("multikit-timer", true);
        java.util.concurrent.ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new java.util.concurrent.ScheduledThreadPoolExecutor(1, (java.util.concurrent.ThreadFactory) item);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
        scheduledThreadPoolExecutor.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);
        return scheduledThreadPoolExecutor;
    }

    public Object invoke() {
        java.util.concurrent.ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.a();
        return scheduledThreadPoolExecutor;
    }
}
