package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class g0 implements io.sentry.f1 {
    public final io.sentry.android.core.LifecycleWatcher a;

    public g0(io.sentry.android.core.LifecycleWatcher lifecycleWatcher) {
        this.a = lifecycleWatcher;
    }

    public final void a(io.sentry.V item) {
        io.sentry.android.core.LifecycleWatcher lifecycleWatcher = this.a;
        io.sentry.android.core.LifecycleWatcher.a(lifecycleWatcher, item);
    }
}
