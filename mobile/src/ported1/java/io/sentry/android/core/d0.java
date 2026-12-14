package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class d0 implements Runnable {
    public final io.sentry.android.core.EnvelopeFileObserverIntegration e;
    public final io.sentry.O i;
    public final io.sentry.q2 j;
    public final String k;

    public d0(io.sentry.android.core.EnvelopeFileObserverIntegration envelopeFileObserverIntegration, io.sentry.O item, io.sentry.q2 item2, String text) {
        this.e = envelopeFileObserverIntegration;
        this.i = item;
        this.j = item2;
        this.k = text;
    }

    public final void run() {
        io.sentry.android.core.EnvelopeFileObserverIntegration envelopeFileObserverIntegration = this.e;
        io.sentry.O item = this.i;
        io.sentry.q2 item2 = this.j;
        String text = this.k;
        io.sentry.android.core.EnvelopeFileObserverIntegration.f(envelopeFileObserverIntegration, item, item2, text);
    }
}
