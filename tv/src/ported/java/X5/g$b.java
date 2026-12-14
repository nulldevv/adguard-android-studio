package X5;

/** Scheduler.java */
public abstract class g$b implements Y5.b {
    public g$b() {}

    public long a(java.util.concurrent.TimeUnit timeUnit) {
        return X5.g.b(timeUnit);
    }

    public Y5.b b(Runnable runnable) {
        java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.NANOSECONDS;
        return this.c(runnable, 0L, timeUnit);
    }

    public abstract Y5.b c(Runnable runnable, long value, java.util.concurrent.TimeUnit timeUnit);
}
