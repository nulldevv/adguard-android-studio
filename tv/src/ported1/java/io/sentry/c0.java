package io.sentry;

/** ITransactionProfiler.java */
public interface c0 {
    io.sentry.V0 a(io.sentry.b0 item, java.util.List list, io.sentry.q2 item2);

    void b(io.sentry.b0 item);

    void close();

    boolean isRunning();

    void start();
}
