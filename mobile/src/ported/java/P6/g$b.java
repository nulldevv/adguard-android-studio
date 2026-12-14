package P6;

/** Scheduler.java */
public abstract class g$b implements Q6.b {
    public g$b() {}

    public long a(java.util.concurrent.TimeUnit timeUnit) {
        return P6.g.b(timeUnit);
    }

    public Q6.b b(Runnable runnable) {
        java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.NANOSECONDS;
        return this.c(runnable, 0L, timeUnit);
    }

    public abstract Q6.b c(Runnable runnable, long value, java.util.concurrent.TimeUnit timeUnit);
}
