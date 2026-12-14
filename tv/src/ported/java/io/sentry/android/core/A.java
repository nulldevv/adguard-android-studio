package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class A implements Runnable {
    public final io.sentry.android.core.B e;

    public A(io.sentry.android.core.B item) {
        this.e = item;
    }

    public final void run() {
        io.sentry.android.core.B item = this.e;
        io.sentry.android.core.B.a(item);
    }
}
