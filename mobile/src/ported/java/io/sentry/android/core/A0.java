package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class A0 implements Runnable {
    public final io.sentry.android.core.SystemEventsBreadcrumbsIntegration e;
    public final io.sentry.O i;
    public final io.sentry.q2 j;

    public A0(io.sentry.android.core.SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration, io.sentry.O item, io.sentry.q2 item2) {
        this.e = systemEventsBreadcrumbsIntegration;
        this.i = item;
        this.j = item2;
    }

    public final void run() {
        io.sentry.android.core.SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration = this.e;
        io.sentry.O item = this.i;
        io.sentry.q2 item2 = this.j;
        io.sentry.android.core.SystemEventsBreadcrumbsIntegration.f(systemEventsBreadcrumbsIntegration, item, item2);
    }
}
