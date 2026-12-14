package io.sentry.android.core;

/** CurrentActivityIntegration.java */
public final class CurrentActivityIntegration implements io.sentry.f0, java.io.Closeable, android.app.Application.ActivityLifecycleCallbacks {
    public final android.app.Application e;

    public CurrentActivityIntegration(android.app.Application application) {
        Object object = io.sentry.util.p.c((Object) application, "Application is required");
        android.app.Application application2 = (android.app.Application) object;
        this.e = application2;
    }

    public void close() {
        android.app.Application application = this.e;
        application.unregisterActivityLifecycleCallbacks((android.app.Application.ActivityLifecycleCallbacks) this);
        io.sentry.android.core.X item = io.sentry.android.core.X.c();
        item.a();
    }

    public final void f(android.app.Activity activity) {
        io.sentry.android.core.X item = io.sentry.android.core.X.c();
        android.app.Activity activity2 = item.b();
        if (activity2 != activity) {
            return;
        }
        io.sentry.android.core.X item2 = io.sentry.android.core.X.c();
        item2.a();
    }

    public final void i(android.app.Activity activity) {
        io.sentry.android.core.X item = io.sentry.android.core.X.c();
        item.d(activity);
    }

    public void onActivityCreated(android.app.Activity activity, android.os.Bundle bundle) {
        this.i(activity);
    }

    public void onActivityDestroyed(android.app.Activity activity) {
        this.f(activity);
    }

    public void onActivityPaused(android.app.Activity activity) {
        this.f(activity);
    }

    public void onActivityResumed(android.app.Activity activity) {
        this.i(activity);
    }

    public void onActivitySaveInstanceState(android.app.Activity activity, android.os.Bundle bundle) {

    }

    public void onActivityStarted(android.app.Activity activity) {
        this.i(activity);
    }

    public void onActivityStopped(android.app.Activity activity) {
        this.f(activity);
    }

    public void v(io.sentry.O item, io.sentry.q2 item2) {
        android.app.Application application = this.e;
        application.registerActivityLifecycleCallbacks((android.app.Application.ActivityLifecycleCallbacks) this);
    }
}
