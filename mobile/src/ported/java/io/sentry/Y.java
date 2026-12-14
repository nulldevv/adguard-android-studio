package io.sentry;

/** ISentryExecutorService.java */
public interface Y {
    void a(long value);

    java.util.concurrent.Future b(Runnable runnable, long value);

    boolean isClosed();

    java.util.concurrent.Future submit(Runnable runnable);
}
