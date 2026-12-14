package io.sentry.transport;

/** QueuedThreadPoolExecutor.java */
public final class w$a implements java.util.concurrent.Future {
    public w$a() {}

    public boolean cancel(boolean flag) {
        return true;
    }

    public Object get() {
        java.util.concurrent.CancellationException cancellationException = new java.util.concurrent.CancellationException();
        throw cancellationException;
    }

    public Object get(long value, java.util.concurrent.TimeUnit timeUnit) {
        java.util.concurrent.CancellationException cancellationException = new java.util.concurrent.CancellationException();
        throw cancellationException;
    }

    public boolean isCancelled() {
        return true;
    }

    public boolean isDone() {
        return true;
    }
}
