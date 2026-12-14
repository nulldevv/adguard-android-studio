package io.sentry;

/** UncaughtExceptionHandlerIntegration.java */
public class UncaughtExceptionHandlerIntegration$a extends io.sentry.hints.d implements io.sentry.hints.l, io.sentry.hints.q {
    public final java.util.concurrent.atomic.AtomicReference d;

    public UncaughtExceptionHandlerIntegration$a(long value, io.sentry.ILogger iLogger) {
        super(value, iLogger);
        java.util.concurrent.atomic.AtomicReference atomicReference = new java.util.concurrent.atomic.AtomicReference();
        this.d = atomicReference;
    }

    public boolean f(io.sentry.protocol.r item) {
        java.util.concurrent.atomic.AtomicReference atomicReference = this.d;
        Object object = atomicReference.get();
        io.sentry.protocol.r item2 = (io.sentry.protocol.r) object;
        if (item2 == null) {
            return false;
        }
        boolean flag = item2.equals((Object) item);
        if (!flag) {
            return false;
        }
        return true;
    }

    public void h(io.sentry.protocol.r item) {
        java.util.concurrent.atomic.AtomicReference atomicReference = this.d;
        atomicReference.set((Object) item);
    }
}
