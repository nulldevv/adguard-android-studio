package io.sentry.android.core;

import io.sentry.IHub;
import io.sentry.ILogger;
import io.sentry.Integration;
import io.sentry.OutboxSender;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.Objects;
import java.io.Closeable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class EnvelopeFileObserverIntegration implements Integration, Closeable {

    /* JADX INFO: renamed from: e */
    public EnvelopeFileObserver f14474e;

    /* JADX INFO: renamed from: i */
    public ILogger f14475i;

    /* JADX INFO: renamed from: j */
    public boolean f14476j = false;

    /* JADX INFO: renamed from: k */
    public final Object f14477k = new Object();

    public static final class OutboxEnvelopeFileObserverIntegration extends EnvelopeFileObserverIntegration {
        private OutboxEnvelopeFileObserverIntegration() {
        }

        @Override // io.sentry.android.core.EnvelopeFileObserverIntegration
        /* JADX INFO: renamed from: m */
        public String mo16542m(SentryOptions sentryOptions) {
            return sentryOptions.getOutboxPath();
        }
    }

    /* JADX INFO: renamed from: i */
    public static EnvelopeFileObserverIntegration m16540i() {
        return new OutboxEnvelopeFileObserverIntegration();
    }

    /* JADX INFO: renamed from: B */
    public final void m16541B(IHub iHub, SentryOptions sentryOptions, String str) {
        EnvelopeFileObserver envelopeFileObserver = new EnvelopeFileObserver(str, new OutboxSender(iHub, sentryOptions.getEnvelopeReader(), sentryOptions.getSerializer(), sentryOptions.getLogger(), sentryOptions.getFlushTimeoutMillis(), sentryOptions.getMaxQueueSize()), sentryOptions.getLogger(), sentryOptions.getFlushTimeoutMillis());
        this.f14474e = envelopeFileObserver;
        try {
            envelopeFileObserver.startWatching();
            sentryOptions.getLogger().mo15857c(SentryLevel.DEBUG, "EnvelopeFileObserverIntegration installed.", new Object[0]);
        } catch (Throwable th) {
            sentryOptions.getLogger().mo15856b(SentryLevel.ERROR, "Failed to initialize EnvelopeFileObserverIntegration.", th);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f14477k) {
            this.f14476j = true;
        }
        EnvelopeFileObserver envelopeFileObserver = this.f14474e;
        if (envelopeFileObserver != null) {
            envelopeFileObserver.stopWatching();
            ILogger iLogger = this.f14475i;
            if (iLogger != null) {
                iLogger.mo15857c(SentryLevel.DEBUG, "EnvelopeFileObserverIntegration removed.", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public abstract String mo16542m(SentryOptions sentryOptions);

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ void m16543o(IHub iHub, SentryOptions sentryOptions, String str) {
        synchronized (this.f14477k) {
            try {
                if (!this.f14476j) {
                    m16541B(iHub, sentryOptions, str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: u */
    public final void mo16184u(final IHub iHub, final SentryOptions sentryOptions) {
        Objects.m18574c(iHub, "Hub is required");
        Objects.m18574c(sentryOptions, "SentryOptions is required");
        this.f14475i = sentryOptions.getLogger();
        final String strMo16542m = mo16542m(sentryOptions);
        if (strMo16542m == null) {
            this.f14475i.mo15857c(SentryLevel.WARNING, "Null given as a path to EnvelopeFileObserverIntegration. Nothing will be registered.", new Object[0]);
            return;
        }
        this.f14475i.mo15857c(SentryLevel.DEBUG, "Registering EnvelopeFileObserverIntegration for path: %s", strMo16542m);
        try {
            sentryOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.d0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14633e.m16543o(iHub, sentryOptions, strMo16542m);
                }
            });
        } catch (Throwable th) {
            this.f14475i.mo15856b(SentryLevel.DEBUG, "Failed to start EnvelopeFileObserverIntegration on executor thread.", th);
        }
    }
}
