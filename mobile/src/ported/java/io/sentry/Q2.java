package io.sentry;

/** R8$$SyntheticClass */
public final class Q2 implements Runnable {
    public final io.sentry.SpotlightIntegration e;
    public final io.sentry.B1 i;

    public Q2(io.sentry.SpotlightIntegration spotlightIntegration, io.sentry.B1 item) {
        this.e = spotlightIntegration;
        this.i = item;
    }

    public final void run() {
        io.sentry.SpotlightIntegration spotlightIntegration = this.e;
        io.sentry.B1 item = this.i;
        io.sentry.SpotlightIntegration.i(spotlightIntegration, item);
    }
}
