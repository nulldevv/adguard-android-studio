package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class x0 implements Runnable {
    public final io.sentry.android.core.SentryPerformanceProvider$a e;
    public final java.util.concurrent.atomic.AtomicBoolean i;

    public x0(io.sentry.android.core.SentryPerformanceProvider$a item, java.util.concurrent.atomic.AtomicBoolean atomicBoolean) {
        this.e = item;
        this.i = atomicBoolean;
    }

    public final void run() {
        io.sentry.android.core.SentryPerformanceProvider$a item = this.e;
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = this.i;
        io.sentry.android.core.SentryPerformanceProvider$a.a(item, atomicBoolean);
    }
}
