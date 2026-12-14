package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class o0 implements Runnable {
    public final io.sentry.android.core.PhoneStateBreadcrumbsIntegration e;
    public final io.sentry.O i;
    public final io.sentry.q2 j;

    public o0(io.sentry.android.core.PhoneStateBreadcrumbsIntegration phoneStateBreadcrumbsIntegration, io.sentry.O item, io.sentry.q2 item2) {
        this.e = phoneStateBreadcrumbsIntegration;
        this.i = item;
        this.j = item2;
    }

    public final void run() {
        io.sentry.android.core.PhoneStateBreadcrumbsIntegration phoneStateBreadcrumbsIntegration = this.e;
        io.sentry.O item = this.i;
        io.sentry.q2 item2 = this.j;
        io.sentry.android.core.PhoneStateBreadcrumbsIntegration.f(phoneStateBreadcrumbsIntegration, item, item2);
    }
}
