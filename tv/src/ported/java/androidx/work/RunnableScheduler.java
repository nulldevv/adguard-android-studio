package androidx.work;

/** RunnableScheduler.java */
public interface RunnableScheduler {
    void cancel(Runnable runnable);

    void scheduleWithDelay(long value, Runnable runnable);
}
