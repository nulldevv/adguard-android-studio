package io.sentry;

/** R8$$SyntheticClass */
public final class G2 implements Runnable {
    public final io.sentry.ShutdownHookIntegration e;

    public G2(io.sentry.ShutdownHookIntegration shutdownHookIntegration) {
        this.e = shutdownHookIntegration;
    }

    public final void run() {
        io.sentry.ShutdownHookIntegration shutdownHookIntegration = this.e;
        io.sentry.ShutdownHookIntegration.i(shutdownHookIntegration);
    }
}
