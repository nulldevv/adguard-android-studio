package m3;

/** DefaultThreading.android.kt */
public final class m$f extends kotlin.jvm.internal.r implements t7.a {
    public static final m3.m$f e;

    static {
        m3.m$f item = new m3.m$f();
        e = item;
    }

    public m$f() {
        super(0);
    }

    public final java.util.concurrent.ScheduledThreadPoolExecutor a() {
        m3.A item = new m3.A("multikit-timer", true);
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
