package io.sentry.transport;

/** R8$$SyntheticClass */
public final class a implements java.util.concurrent.RejectedExecutionHandler {
    public final io.sentry.cache.g a;
    public final io.sentry.ILogger b;

    public a(io.sentry.cache.g item, io.sentry.ILogger iLogger) {
        this.a = item;
        this.b = iLogger;
    }

    public final void rejectedExecution(Runnable runnable, java.util.concurrent.ThreadPoolExecutor threadPoolExecutor) {
        io.sentry.cache.g item = this.a;
        io.sentry.ILogger iLogger = this.b;
        io.sentry.transport.e.o(item, iLogger, runnable, threadPoolExecutor);
    }
}
