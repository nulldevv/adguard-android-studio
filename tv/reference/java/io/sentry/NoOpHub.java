package io.sentry;

import io.sentry.metrics.MetricsApi;
import io.sentry.metrics.NoopMetricsAggregator;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.transport.RateLimiter;

/* JADX INFO: renamed from: io.sentry.z0, reason: use source file name */
/* JADX INFO: compiled from: NoOpHub.java */
/* JADX INFO: loaded from: classes2.dex */
public final class NoOpHub implements IHub {

    /* JADX INFO: renamed from: j */
    public static final NoOpHub f16111j = new NoOpHub();

    /* JADX INFO: renamed from: e */
    public final SentryOptions f16112e = SentryOptions.empty();

    /* JADX INFO: renamed from: i */
    public final MetricsApi f16113i = new MetricsApi(NoopMetricsAggregator.m17697f());

    /* JADX INFO: renamed from: a */
    public static NoOpHub m18737a() {
        return f16111j;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: d */
    public RateLimiter mo16021d() {
        return null;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: e */
    public boolean mo16022e() {
        return true;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: i */
    public ISpan mo16025i() {
        return null;
    }

    @Override // io.sentry.IHub
    public boolean isEnabled() {
        return false;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: j */
    public IHub clone() {
        return f16111j;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: k */
    public ITransaction mo16027k() {
        return null;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: m */
    public SentryId mo16029m(SentryEnvelope sentryEnvelope, Hint hint) {
        return SentryId.f15745i;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: q */
    public ITransaction mo16032q(TransactionContext transactionContext, TransactionOptions transactionOptions) {
        return NoOpTransaction.m16006y();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: t */
    public SentryId mo16034t(SentryReplayEvent sentryReplayEvent, Hint hint) {
        return SentryId.f15745i;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: v */
    public SentryOptions mo16036v() {
        return this.f16112e;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: x */
    public SentryId mo16037x(Throwable th, Hint hint) {
        return SentryId.f15745i;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: y */
    public SentryId mo16038y(SentryTransaction sentryTransaction, TraceContext traceContext, Hint hint, ProfilingTraceData profilingTraceData) {
        return SentryId.f15745i;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: z */
    public SentryId mo16039z(SentryEvent sentryEvent, Hint hint) {
        return SentryId.f15745i;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: n */
    public void mo16030n() {
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: p */
    public void mo16031p() {
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: b */
    public void mo16020b(boolean z9) {
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: g */
    public void mo16023g(long j9) {
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: l */
    public void mo16028l(Breadcrumb breadcrumb) {
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: s */
    public void mo16033s(ScopeCallback scopeCallback) {
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: h */
    public void mo16024h(Breadcrumb breadcrumb, Hint hint) {
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: u */
    public void mo16035u(Throwable th, ISpan iSpan, String str) {
    }
}
