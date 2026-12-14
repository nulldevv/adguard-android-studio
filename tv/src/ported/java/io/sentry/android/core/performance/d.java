package io.sentry.android.core.performance;

/** R8$$SyntheticClass */
public final class d implements Runnable {
    public final io.sentry.android.core.performance.e e;
    public final android.app.Application i;

    public d(io.sentry.android.core.performance.e item, android.app.Application application) {
        this.e = item;
        this.i = application;
    }

    public final void run() {
        io.sentry.android.core.performance.e item = this.e;
        android.app.Application application = this.i;
        io.sentry.android.core.performance.e.b(item, application);
    }
}
