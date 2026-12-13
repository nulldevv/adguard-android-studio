package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.transport.RateLimiter;

/* JADX INFO: renamed from: io.sentry.K, reason: use source file name */
/* JADX INFO: compiled from: HubAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public final class HubAdapter implements IHub {

    /* JADX INFO: renamed from: e */
    public static final HubAdapter f34029e = new HubAdapter();

    /* JADX INFO: renamed from: a */
    public static HubAdapter m30226a() {
        return f34029e;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: b */
    public void mo30200b(boolean z9) {
        Sentry.m32337k();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: d */
    public RateLimiter mo30201d() {
        return Sentry.m32342p().mo30201d();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: e */
    public boolean mo30202e() {
        return Sentry.m32349w();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: g */
    public void mo30203g(long j10) {
        Sentry.m32341o(j10);
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: h */
    public void mo30204h(Breadcrumb breadcrumb, Hint hint) {
        Sentry.m32332f(breadcrumb, hint);
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: i */
    public ISpan mo30205i() {
        return Sentry.m32342p().mo30205i();
    }

    @Override // io.sentry.IHub
    public boolean isEnabled() {
        return Sentry.m32348v();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public IHub clone() {
        return Sentry.m32342p().clone();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: k */
    public ITransaction mo30207k() {
        return Sentry.m32342p().mo30207k();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: l */
    public void mo30208l(Breadcrumb breadcrumb) {
        mo30204h(breadcrumb, new Hint());
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: m */
    public SentryId mo30209m(SentryEnvelope sentryEnvelope, Hint hint) {
        return Sentry.m32342p().mo30209m(sentryEnvelope, hint);
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: n */
    public void mo30210n() {
        Sentry.m32339m();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: p */
    public void mo30211p() {
        Sentry.m32325D();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: q */
    public ITransaction mo30212q(TransactionContext transactionContext, TransactionOptions transactionOptions) {
        return Sentry.m32326E(transactionContext, transactionOptions);
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: s */
    public void mo30213s(ScopeCallback scopeCallback) {
        Sentry.m32338l(scopeCallback);
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: t */
    public SentryId mo30214t(SentryReplayEvent sentryReplayEvent, Hint hint) {
        return Sentry.m32342p().mo30214t(sentryReplayEvent, hint);
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: u */
    public void mo30215u(Throwable th, ISpan iSpan, String str) {
        Sentry.m32342p().mo30215u(th, iSpan, str);
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: v */
    public SentryOptions mo30216v() {
        return Sentry.m32342p().mo30216v();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: x */
    public SentryId mo30217x(Throwable th, Hint hint) {
        return Sentry.m32336j(th, hint);
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: y */
    public SentryId mo30218y(SentryTransaction sentryTransaction, TraceContext traceContext, Hint hint, ProfilingTraceData profilingTraceData) {
        return Sentry.m32342p().mo30218y(sentryTransaction, traceContext, hint, profilingTraceData);
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: z */
    public SentryId mo30219z(SentryEvent sentryEvent, Hint hint) {
        return Sentry.m32334h(sentryEvent, hint);
    }
}
