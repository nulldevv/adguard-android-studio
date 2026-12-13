package io.sentry.android.core;

import io.sentry.DataCategory;
import io.sentry.IConnectionStatusProvider;
import io.sentry.IHub;
import io.sentry.Integration;
import io.sentry.SendCachedEnvelopeFireAndForgetIntegration;
import io.sentry.SendCachedEnvelopeFireAndForgetIntegration3;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.transport.RateLimiter;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.LazyEvaluator;
import io.sentry.util.Objects;
import java.io.Closeable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
final class SendCachedEnvelopeIntegration implements Integration, IConnectionStatusProvider.b, Closeable {

    /* JADX INFO: renamed from: e */
    public final SendCachedEnvelopeFireAndForgetIntegration3 f34398e;

    /* JADX INFO: renamed from: i */
    public final LazyEvaluator<Boolean> f34399i;

    /* JADX INFO: renamed from: k */
    public IConnectionStatusProvider f34401k;

    /* JADX INFO: renamed from: l */
    public IHub f34402l;

    /* JADX INFO: renamed from: m */
    public SentryAndroidOptions f34403m;

    /* JADX INFO: renamed from: n */
    public SendCachedEnvelopeFireAndForgetIntegration f34404n;

    /* JADX INFO: renamed from: j */
    public final AtomicBoolean f34400j = new AtomicBoolean(false);

    /* JADX INFO: renamed from: o */
    public final AtomicBoolean f34405o = new AtomicBoolean(false);

    /* JADX INFO: renamed from: p */
    public final AtomicBoolean f34406p = new AtomicBoolean(false);

    public SendCachedEnvelopeIntegration(SendCachedEnvelopeFireAndForgetIntegration3 sendCachedEnvelopeFireAndForgetIntegration3, LazyEvaluator<Boolean> lazyEvaluator) {
        this.f34398e = (SendCachedEnvelopeFireAndForgetIntegration3) Objects.m32754c(sendCachedEnvelopeFireAndForgetIntegration3, "SendFireAndForgetFactory is required");
        this.f34399i = lazyEvaluator;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f34406p.set(true);
        IConnectionStatusProvider iConnectionStatusProvider = this.f34401k;
        if (iConnectionStatusProvider != null) {
            iConnectionStatusProvider.mo30252d(this);
        }
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ void m30791i(SentryAndroidOptions sentryAndroidOptions, IHub iHub) {
        try {
            if (this.f34406p.get()) {
                sentryAndroidOptions.getLogger().mo30037c(SentryLevel.INFO, "SendCachedEnvelopeIntegration, not trying to send after closing.", new Object[0]);
                return;
            }
            if (!this.f34405o.getAndSet(true)) {
                IConnectionStatusProvider connectionStatusProvider = sentryAndroidOptions.getConnectionStatusProvider();
                this.f34401k = connectionStatusProvider;
                connectionStatusProvider.mo30251c(this);
                this.f34404n = this.f34398e.mo31827d(iHub, sentryAndroidOptions);
            }
            IConnectionStatusProvider iConnectionStatusProvider = this.f34401k;
            if (iConnectionStatusProvider != null && iConnectionStatusProvider.mo30250b() == IConnectionStatusProvider.a.DISCONNECTED) {
                sentryAndroidOptions.getLogger().mo30037c(SentryLevel.INFO, "SendCachedEnvelopeIntegration, no connection.", new Object[0]);
                return;
            }
            RateLimiter rateLimiterMo30201d = iHub.mo30201d();
            if (rateLimiterMo30201d != null && rateLimiterMo30201d.m32635N(DataCategory.All)) {
                sentryAndroidOptions.getLogger().mo30037c(SentryLevel.INFO, "SendCachedEnvelopeIntegration, rate limiting active.", new Object[0]);
                return;
            }
            SendCachedEnvelopeFireAndForgetIntegration sendCachedEnvelopeFireAndForgetIntegration = this.f34404n;
            if (sendCachedEnvelopeFireAndForgetIntegration == null) {
                sentryAndroidOptions.getLogger().mo30037c(SentryLevel.ERROR, "SendCachedEnvelopeIntegration factory is null.", new Object[0]);
            } else {
                sendCachedEnvelopeFireAndForgetIntegration.mo31739a();
            }
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().mo30036b(SentryLevel.ERROR, "Failed trying to send cached events.", th);
        }
    }

    @Override // io.sentry.IConnectionStatusProvider.b
    /* JADX INFO: renamed from: n */
    public void mo30253n(IConnectionStatusProvider.a aVar) {
        SentryAndroidOptions sentryAndroidOptions;
        IHub iHub = this.f34402l;
        if (iHub == null || (sentryAndroidOptions = this.f34403m) == null) {
            return;
        }
        m30792p(iHub, sentryAndroidOptions);
    }

    /* JADX INFO: renamed from: p */
    public final synchronized void m30792p(final IHub iHub, final SentryAndroidOptions sentryAndroidOptions) {
        try {
            try {
                Future<?> futureSubmit = sentryAndroidOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.p0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f34646e.m30791i(sentryAndroidOptions, iHub);
                    }
                });
                if (this.f34399i.m32742a().booleanValue() && this.f34400j.compareAndSet(false, true)) {
                    sentryAndroidOptions.getLogger().mo30037c(SentryLevel.DEBUG, "Startup Crash marker exists, blocking flush.", new Object[0]);
                    try {
                        futureSubmit.get(sentryAndroidOptions.getStartupCrashFlushTimeoutMillis(), TimeUnit.MILLISECONDS);
                    } catch (TimeoutException unused) {
                        sentryAndroidOptions.getLogger().mo30037c(SentryLevel.DEBUG, "Synchronous send timed out, continuing in the background.", new Object[0]);
                    }
                }
                sentryAndroidOptions.getLogger().mo30037c(SentryLevel.DEBUG, "SendCachedEnvelopeIntegration installed.", new Object[0]);
            } catch (Throwable th) {
                throw th;
            }
        } catch (RejectedExecutionException e10) {
            sentryAndroidOptions.getLogger().mo30036b(SentryLevel.ERROR, "Failed to call the executor. Cached events will not be sent. Did you call Sentry.close()?", e10);
        } catch (Throwable th2) {
            sentryAndroidOptions.getLogger().mo30036b(SentryLevel.ERROR, "Failed to call the executor. Cached events will not be sent", th2);
        }
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: v */
    public void mo30364v(IHub iHub, SentryOptions sentryOptions) {
        this.f34402l = (IHub) Objects.m32754c(iHub, "Hub is required");
        this.f34403m = (SentryAndroidOptions) Objects.m32754c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        if (!this.f34398e.m31828e(sentryOptions.getCacheDirPath(), sentryOptions.getLogger())) {
            sentryOptions.getLogger().mo30037c(SentryLevel.ERROR, "No cache dir path is defined in options.", new Object[0]);
        } else {
            IntegrationUtils.m32738a("SendCachedEnvelope");
            m30792p(iHub, this.f34403m);
        }
    }
}
