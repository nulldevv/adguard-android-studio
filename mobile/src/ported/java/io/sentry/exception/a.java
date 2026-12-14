package io.sentry.exception;

/** ExceptionMechanismException.java */
public final class a extends RuntimeException {
    public final io.sentry.protocol.i e;
    public final Throwable i;
    public final Thread j;
    public final boolean k;

    public a(io.sentry.protocol.i item, Throwable throwable, Thread thread) {
        this(item, throwable, thread, false);
    }

    public a(io.sentry.protocol.i item, Throwable throwable, Thread thread, boolean flag) {
        super();
        Object object = io.sentry.util.p.c((Object) item, "Mechanism is required.");
        io.sentry.protocol.i item2 = (io.sentry.protocol.i) object;
        this.e = item2;
        Object object2 = io.sentry.util.p.c((Object) throwable, "Throwable is required.");
        Throwable throwable2 = (Throwable) object2;
        this.i = throwable2;
        Object object3 = io.sentry.util.p.c((Object) thread, "Thread is required.");
        Thread thread2 = (Thread) object3;
        this.j = thread2;
        this.k = flag;
    }

    public io.sentry.protocol.i a() {
        return this.e;
    }

    public Thread b() {
        return this.j;
    }

    public Throwable c() {
        return this.i;
    }

    public boolean d() {
        return this.k;
    }
}
