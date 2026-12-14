package io.sentry;

/** R8$$SyntheticClass */
public final class y2 implements io.sentry.M2 {
    public final io.sentry.D2 a;
    public final io.sentry.M2 b;
    public final java.util.concurrent.atomic.AtomicReference c;

    public y2(io.sentry.D2 item, io.sentry.M2 item2, java.util.concurrent.atomic.AtomicReference atomicReference) {
        this.a = item;
        this.b = item2;
        this.c = atomicReference;
    }

    public final void a(io.sentry.K2 item) {
        io.sentry.D2 item2 = this.a;
        io.sentry.M2 item3 = this.b;
        java.util.concurrent.atomic.AtomicReference atomicReference = this.c;
        io.sentry.D2.C(item2, item3, atomicReference, item);
    }
}
