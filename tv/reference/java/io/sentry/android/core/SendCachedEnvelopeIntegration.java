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

/* JADX INFO: loaded from: classes2.dex */
final class SendCachedEnvelopeIntegration implements Integration, IConnectionStatusProvider.b, Closeable {

    /* JADX INFO: renamed from: e */
    public final SendCachedEnvelopeFireAndForgetIntegration3 f14546e;

    /* JADX INFO: renamed from: i */
    public final LazyEvaluator<Boolean> f14547i;

    /* JADX INFO: renamed from: k */
    public IConnectionStatusProvider f14549k;

    /* JADX INFO: renamed from: l */
    public IHub f14550l;

    /* JADX INFO: renamed from: m */
    public SentryAndroidOptions f14551m;

    /* JADX INFO: renamed from: n */
    public SendCachedEnvelopeFireAndForgetIntegration f14552n;

    /* JADX INFO: renamed from: j */
    public final AtomicBoolean f14548j = new AtomicBoolean(false);

    /* JADX INFO: renamed from: o */
    public final AtomicBoolean f14553o = new AtomicBoolean(false);

    /* JADX INFO: renamed from: p */
    public final AtomicBoolean f14554p = new AtomicBoolean(false);

    public SendCachedEnvelopeIntegration(SendCachedEnvelopeFireAndForgetIntegration3 sendCachedEnvelopeFireAndForgetIntegration3, LazyEvaluator<Boolean> lazyEvaluator) {
        this.f14546e = (SendCachedEnvelopeFireAndForgetIntegration3) Objects.m18574c(sendCachedEnvelopeFireAndForgetIntegration3, "SendFireAndForgetFactory is required");
        this.f14547i = lazyEvaluator;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f14554p.set(true);
        IConnectionStatusProvider iConnectionStatusProvider = this.f14549k;
        if (iConnectionStatusProvider != null) {
            iConnectionStatusProvider.mo16072d(this);
        }
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ void m16611i(SentryAndroidOptions sentryAndroidOptions, IHub iHub) {
        try {
            if (this.f14554p.get()) {
                sentryAndroidOptions.getLogger().mo15857c(SentryLevel.INFO, "SendCachedEnvelopeIntegration, not trying to send after closing.", new Object[0]);
                return;
            }
            if (!this.f14553o.getAndSet(true)) {
                IConnectionStatusProvider connectionStatusProvider = sentryAndroidOptions.getConnectionStatusProvider();
                this.f14549k = connectionStatusProvider;
                connectionStatusProvider.mo16071c(this);
                this.f14552n = this.f14546e.mo17647d(iHub, sentryAndroidOptions);
            }
            IConnectionStatusProvider iConnectionStatusProvider = this.f14549k;
            if (iConnectionStatusProvider != null && iConnectionStatusProvider.mo16070b() == IConnectionStatusProvider.a.DISCONNECTED) {
                sentryAndroidOptions.getLogger().mo15857c(SentryLevel.INFO, "SendCachedEnvelopeIntegration, no connection.", new Object[0]);
                return;
            }
            RateLimiter rateLimiterMo16021d = iHub.mo16021d();
            if (rateLimiterMo16021d != null && rateLimiterMo16021d.m18455N(DataCategory.All)) {
                sentryAndroidOptions.getLogger().mo15857c(SentryLevel.INFO, "SendCachedEnvelopeIntegration, rate limiting active.", new Object[0]);
                return;
            }
            SendCachedEnvelopeFireAndForgetIntegration sendCachedEnvelopeFireAndForgetIntegration = this.f14552n;
            if (sendCachedEnvelopeFireAndForgetIntegration == null) {
                sentryAndroidOptions.getLogger().mo15857c(SentryLevel.ERROR, "SendCachedEnvelopeIntegration factory is null.", new Object[0]);
            } else {
                sendCachedEnvelopeFireAndForgetIntegration.mo17559a();
            }
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().mo15856b(SentryLevel.ERROR, "Failed trying to send cached events.", th);
        }
    }

    @Override // io.sentry.IConnectionStatusProvider.b
    /* JADX INFO: renamed from: m */
    public void mo16073m(IConnectionStatusProvider.a aVar) {
        SentryAndroidOptions sentryAndroidOptions;
        IHub iHub = this.f14550l;
        if (iHub == null || (sentryAndroidOptions = this.f14551m) == null) {
            return;
        }
        m16612o(iHub, sentryAndroidOptions);
    }

    /* JADX INFO: renamed from: o */
    public final synchronized void m16612o(final IHub iHub, final SentryAndroidOptions sentryAndroidOptions) {
        try {
            try {
                Future<?> futureSubmit = sentryAndroidOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.p0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f14794e.m16611i(sentryAndroidOptions, iHub);
                    }
                });
                if (this.f14547i.m18562a().booleanValue() && this.f14548j.compareAndSet(false, true)) {
                    sentryAndroidOptions.getLogger().mo15857c(SentryLevel.DEBUG, "Startup Crash marker exists, blocking flush.", new Object[0]);
                    try {
                        futureSubmit.get(sentryAndroidOptions.getStartupCrashFlushTimeoutMillis(), TimeUnit.MILLISECONDS);
                    } catch (TimeoutException unused) {
                        sentryAndroidOptions.getLogger().mo15857c(SentryLevel.DEBUG, "Synchronous send timed out, continuing in the background.", new Object[0]);
                    }
                }
                sentryAndroidOptions.getLogger().mo15857c(SentryLevel.DEBUG, "SendCachedEnvelopeIntegration installed.", new Object[0]);
            } catch (Throwable th) {
                throw th;
            }
        } catch (RejectedExecutionException e9) {
            sentryAndroidOptions.getLogger().mo15856b(SentryLevel.ERROR, "Failed to call the executor. Cached events will not be sent. Did you call Sentry.close()?", e9);
        } catch (Throwable th2) {
            sentryAndroidOptions.getLogger().mo15856b(SentryLevel.ERROR, "Failed to call the executor. Cached events will not be sent", th2);
        }
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: u */
    public void mo16184u(IHub iHub, SentryOptions sentryOptions) {
        this.f14550l = (IHub) Objects.m18574c(iHub, "Hub is required");
        this.f14551m = (SentryAndroidOptions) Objects.m18574c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        if (!this.f14546e.m17648e(sentryOptions.getCacheDirPath(), sentryOptions.getLogger())) {
            sentryOptions.getLogger().mo15857c(SentryLevel.ERROR, "No cache dir path is defined in options.", new Object[0]);
        } else {
            IntegrationUtils.m18558a("SendCachedEnvelope");
            m16612o(iHub, this.f14551m);
        }
    }
}
