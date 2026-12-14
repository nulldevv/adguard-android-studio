package io.sentry;

/** R8$$SyntheticClass */
public final class I2 implements Runnable {
    public final io.sentry.ShutdownHookIntegration e;
    public final io.sentry.q2 i;

    public I2(io.sentry.ShutdownHookIntegration shutdownHookIntegration, io.sentry.q2 item) {
        this.e = shutdownHookIntegration;
        this.i = item;
    }

    public final void run() {
        io.sentry.ShutdownHookIntegration shutdownHookIntegration = this.e;
        io.sentry.q2 item = this.i;
        io.sentry.ShutdownHookIntegration.f(shutdownHookIntegration, item);
    }
}
