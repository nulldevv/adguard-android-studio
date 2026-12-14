package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class n implements io.sentry.e1$c {
    public final io.sentry.b0 a;
    public final io.sentry.V b;

    public n(io.sentry.b0 item, io.sentry.V item2) {
        this.a = item;
        this.b = item2;
    }

    public final void a(io.sentry.b0 item) {
        io.sentry.b0 item2 = this.a;
        io.sentry.V item3 = this.b;
        io.sentry.android.core.ActivityLifecycleIntegration.S(item2, item3, item);
    }
}
