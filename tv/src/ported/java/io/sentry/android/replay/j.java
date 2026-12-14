package io.sentry.android.replay;

/** R8$$SyntheticClass */
public final class j implements Runnable {
    public final io.sentry.android.replay.ReplayIntegration e;

    public j(io.sentry.android.replay.ReplayIntegration replayIntegration) {
        this.e = replayIntegration;
    }

    public final void run() {
        io.sentry.android.replay.ReplayIntegration replayIntegration = this.e;
        io.sentry.android.replay.ReplayIntegration.S(replayIntegration);
    }
}
