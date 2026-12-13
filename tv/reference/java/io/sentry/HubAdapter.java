package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.transport.RateLimiter;

/* JADX INFO: renamed from: io.sentry.K, reason: use source file name */
/* JADX INFO: compiled from: HubAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class HubAdapter implements IHub {

    /* JADX INFO: renamed from: e */
    public static final HubAdapter f14177e = new HubAdapter();

    /* JADX INFO: renamed from: a */
    public static HubAdapter m16046a() {
        return f14177e;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: b */
    public void mo16020b(boolean z9) {
        Sentry.m18157k();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: d */
    public RateLimiter mo16021d() {
        return Sentry.m18162p().mo16021d();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: e */
    public boolean mo16022e() {
        return Sentry.m18169w();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: g */
    public void mo16023g(long j9) {
        Sentry.m18161o(j9);
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: h */
    public void mo16024h(Breadcrumb breadcrumb, Hint hint) {
        Sentry.m18152f(breadcrumb, hint);
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: i */
    public ISpan mo16025i() {
        return Sentry.m18162p().mo16025i();
    }

    @Override // io.sentry.IHub
    public boolean isEnabled() {
        return Sentry.m18168v();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public IHub clone() {
        return Sentry.m18162p().clone();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: k */
    public ITransaction mo16027k() {
        return Sentry.m18162p().mo16027k();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: l */
    public void mo16028l(Breadcrumb breadcrumb) {
        mo16024h(breadcrumb, new Hint());
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: m */
    public SentryId mo16029m(SentryEnvelope sentryEnvelope, Hint hint) {
        return Sentry.m18162p().mo16029m(sentryEnvelope, hint);
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: n */
    public void mo16030n() {
        Sentry.m18159m();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: p */
    public void mo16031p() {
        Sentry.m18145D();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: q */
    public ITransaction mo16032q(TransactionContext transactionContext, TransactionOptions transactionOptions) {
        return Sentry.m18146E(transactionContext, transactionOptions);
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: s */
    public void mo16033s(ScopeCallback scopeCallback) {
        Sentry.m18158l(scopeCallback);
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: t */
    public SentryId mo16034t(SentryReplayEvent sentryReplayEvent, Hint hint) {
        return Sentry.m18162p().mo16034t(sentryReplayEvent, hint);
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: u */
    public void mo16035u(Throwable th, ISpan iSpan, String str) {
        Sentry.m18162p().mo16035u(th, iSpan, str);
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: v */
    public SentryOptions mo16036v() {
        return Sentry.m18162p().mo16036v();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: x */
    public SentryId mo16037x(Throwable th, Hint hint) {
        return Sentry.m18156j(th, hint);
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: y */
    public SentryId mo16038y(SentryTransaction sentryTransaction, TraceContext traceContext, Hint hint, ProfilingTraceData profilingTraceData) {
        return Sentry.m18162p().mo16038y(sentryTransaction, traceContext, hint, profilingTraceData);
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: z */
    public SentryId mo16039z(SentryEvent sentryEvent, Hint hint) {
        return Sentry.m18154h(sentryEvent, hint);
    }
}
