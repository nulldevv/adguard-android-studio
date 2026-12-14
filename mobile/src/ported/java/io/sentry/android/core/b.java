package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class b implements Runnable {
    public final io.sentry.android.core.c e;
    public final io.sentry.transport.p i;

    public b(io.sentry.android.core.c item, io.sentry.transport.p item2) {
        this.e = item;
        this.i = item2;
    }

    public final void run() {
        io.sentry.android.core.c item = this.e;
        io.sentry.transport.p item2 = this.i;
        io.sentry.android.core.c.a(item, item2);
    }
}
