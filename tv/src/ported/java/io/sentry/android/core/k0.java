package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class k0 implements Runnable {
    public final io.sentry.android.core.NetworkBreadcrumbsIntegration e;

    public k0(io.sentry.android.core.NetworkBreadcrumbsIntegration networkBreadcrumbsIntegration) {
        this.e = networkBreadcrumbsIntegration;
    }

    public final void run() {
        io.sentry.android.core.NetworkBreadcrumbsIntegration networkBreadcrumbsIntegration = this.e;
        io.sentry.android.core.NetworkBreadcrumbsIntegration.f(networkBreadcrumbsIntegration);
    }
}
