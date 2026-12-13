package io.sentry.android.core;

import io.sentry.IHub;
import io.sentry.ILogger;
import io.sentry.Integration;
import io.sentry.OutboxSender;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.Objects;
import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class EnvelopeFileObserverIntegration implements Integration, Closeable {

    /* JADX INFO: renamed from: e */
    public EnvelopeFileObserver f34326e;

    /* JADX INFO: renamed from: i */
    public ILogger f34327i;

    /* JADX INFO: renamed from: j */
    public boolean f34328j = false;

    /* JADX INFO: renamed from: k */
    public final Object f34329k = new Object();

    public static final class OutboxEnvelopeFileObserverIntegration extends EnvelopeFileObserverIntegration {
        private OutboxEnvelopeFileObserverIntegration() {
        }

        @Override // io.sentry.android.core.EnvelopeFileObserverIntegration
        /* JADX INFO: renamed from: n */
        public String mo30722n(SentryOptions sentryOptions) {
            return sentryOptions.getOutboxPath();
        }
    }

    /* JADX INFO: renamed from: i */
    public static EnvelopeFileObserverIntegration m30720i() {
        return new OutboxEnvelopeFileObserverIntegration();
    }

    /* JADX INFO: renamed from: D */
    public final void m30721D(IHub iHub, SentryOptions sentryOptions, String str) {
        EnvelopeFileObserver envelopeFileObserver = new EnvelopeFileObserver(str, new OutboxSender(iHub, sentryOptions.getEnvelopeReader(), sentryOptions.getSerializer(), sentryOptions.getLogger(), sentryOptions.getFlushTimeoutMillis(), sentryOptions.getMaxQueueSize()), sentryOptions.getLogger(), sentryOptions.getFlushTimeoutMillis());
        this.f34326e = envelopeFileObserver;
        try {
            envelopeFileObserver.startWatching();
            sentryOptions.getLogger().mo30037c(SentryLevel.DEBUG, "EnvelopeFileObserverIntegration installed.", new Object[0]);
        } catch (Throwable th) {
            sentryOptions.getLogger().mo30036b(SentryLevel.ERROR, "Failed to initialize EnvelopeFileObserverIntegration.", th);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f34329k) {
            this.f34328j = true;
        }
        EnvelopeFileObserver envelopeFileObserver = this.f34326e;
        if (envelopeFileObserver != null) {
            envelopeFileObserver.stopWatching();
            ILogger iLogger = this.f34327i;
            if (iLogger != null) {
                iLogger.mo30037c(SentryLevel.DEBUG, "EnvelopeFileObserverIntegration removed.", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public abstract String mo30722n(SentryOptions sentryOptions);

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ void m30723p(IHub iHub, SentryOptions sentryOptions, String str) {
        synchronized (this.f34329k) {
            try {
                if (!this.f34328j) {
                    m30721D(iHub, sentryOptions, str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: v */
    public final void mo30364v(final IHub iHub, final SentryOptions sentryOptions) {
        Objects.m32754c(iHub, "Hub is required");
        Objects.m32754c(sentryOptions, "SentryOptions is required");
        this.f34327i = sentryOptions.getLogger();
        final String strMo30722n = mo30722n(sentryOptions);
        if (strMo30722n == null) {
            this.f34327i.mo30037c(SentryLevel.WARNING, "Null given as a path to EnvelopeFileObserverIntegration. Nothing will be registered.", new Object[0]);
            return;
        }
        this.f34327i.mo30037c(SentryLevel.DEBUG, "Registering EnvelopeFileObserverIntegration for path: %s", strMo30722n);
        try {
            sentryOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.d0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f34485e.m30723p(iHub, sentryOptions, strMo30722n);
                }
            });
        } catch (Throwable th) {
            this.f34327i.mo30036b(SentryLevel.DEBUG, "Failed to start EnvelopeFileObserverIntegration on executor thread.", th);
        }
    }
}
