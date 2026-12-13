package io.sentry;

import io.sentry.metrics.MetricsApi;
import io.sentry.metrics.NoopMetricsAggregator;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.transport.RateLimiter;

/* JADX INFO: renamed from: io.sentry.z0, reason: use source file name */
/* JADX INFO: compiled from: NoOpHub.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NoOpHub implements IHub {

    /* JADX INFO: renamed from: j */
    public static final NoOpHub f35963j = new NoOpHub();

    /* JADX INFO: renamed from: e */
    public final SentryOptions f35964e = SentryOptions.empty();

    /* JADX INFO: renamed from: i */
    public final MetricsApi f35965i = new MetricsApi(NoopMetricsAggregator.m31877f());

    /* JADX INFO: renamed from: a */
    public static NoOpHub m32917a() {
        return f35963j;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: d */
    public RateLimiter mo30201d() {
        return null;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: e */
    public boolean mo30202e() {
        return true;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: i */
    public ISpan mo30205i() {
        return null;
    }

    @Override // io.sentry.IHub
    public boolean isEnabled() {
        return false;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: j */
    public IHub clone() {
        return f35963j;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: k */
    public ITransaction mo30207k() {
        return null;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: m */
    public SentryId mo30209m(SentryEnvelope sentryEnvelope, Hint hint) {
        return SentryId.f35597i;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: q */
    public ITransaction mo30212q(TransactionContext transactionContext, TransactionOptions transactionOptions) {
        return NoOpTransaction.m30186y();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: t */
    public SentryId mo30214t(SentryReplayEvent sentryReplayEvent, Hint hint) {
        return SentryId.f35597i;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: v */
    public SentryOptions mo30216v() {
        return this.f35964e;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: x */
    public SentryId mo30217x(Throwable th, Hint hint) {
        return SentryId.f35597i;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: y */
    public SentryId mo30218y(SentryTransaction sentryTransaction, TraceContext traceContext, Hint hint, ProfilingTraceData profilingTraceData) {
        return SentryId.f35597i;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: z */
    public SentryId mo30219z(SentryEvent sentryEvent, Hint hint) {
        return SentryId.f35597i;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: n */
    public void mo30210n() {
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: p */
    public void mo30211p() {
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: b */
    public void mo30200b(boolean z9) {
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: g */
    public void mo30203g(long j10) {
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: l */
    public void mo30208l(Breadcrumb breadcrumb) {
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: s */
    public void mo30213s(ScopeCallback scopeCallback) {
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: h */
    public void mo30204h(Breadcrumb breadcrumb, Hint hint) {
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: u */
    public void mo30215u(Throwable th, ISpan iSpan, String str) {
    }
}
