package io.sentry;

/** R8$$SyntheticClass */
public final class B2 implements io.sentry.f1 {
    public final java.util.concurrent.atomic.AtomicReference a;
    public final java.util.concurrent.atomic.AtomicReference b;

    public B2(java.util.concurrent.atomic.AtomicReference atomicReference, java.util.concurrent.atomic.AtomicReference atomicReference2) {
        this.a = atomicReference;
        this.b = atomicReference2;
    }

    public final void a(io.sentry.V item) {
        java.util.concurrent.atomic.AtomicReference atomicReference = this.a;
        java.util.concurrent.atomic.AtomicReference atomicReference2 = this.b;
        io.sentry.D2.A(atomicReference, atomicReference2, item);
    }
}
