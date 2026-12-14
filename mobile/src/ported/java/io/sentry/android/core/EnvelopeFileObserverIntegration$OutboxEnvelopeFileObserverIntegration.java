package io.sentry.android.core;

/** EnvelopeFileObserverIntegration.java */
final class EnvelopeFileObserverIntegration$OutboxEnvelopeFileObserverIntegration extends io.sentry.android.core.EnvelopeFileObserverIntegration {
    private EnvelopeFileObserverIntegration$OutboxEnvelopeFileObserverIntegration() {
        super();
    }

    public EnvelopeFileObserverIntegration$OutboxEnvelopeFileObserverIntegration(io.sentry.android.core.EnvelopeFileObserverIntegration$a item) {
        this();
    }

    public String n(io.sentry.q2 item) {
        return item.getOutboxPath();
    }
}
