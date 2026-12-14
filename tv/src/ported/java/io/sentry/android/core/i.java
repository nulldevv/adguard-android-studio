package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class i implements io.sentry.f1 {
    public final String a;

    public i(String text) {
        this.a = text;
    }

    public final void a(io.sentry.V item) {
        String text = this.a;
        io.sentry.android.core.ActivityLifecycleIntegration.T(text, item);
    }
}
