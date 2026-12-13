package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.transport.RateLimiter;

/* JADX INFO: renamed from: io.sentry.O, reason: use source file name */
/* JADX INFO: compiled from: IHub.java */
/* JADX INFO: loaded from: classes2.dex */
public interface IHub {
    /* JADX INFO: renamed from: b */
    void mo16020b(boolean z9);

    /* JADX INFO: renamed from: d */
    RateLimiter mo16021d();

    /* JADX INFO: renamed from: e */
    boolean mo16022e();

    /* JADX INFO: renamed from: g */
    void mo16023g(long j9);

    /* JADX INFO: renamed from: h */
    void mo16024h(Breadcrumb breadcrumb, Hint hint);

    /* JADX INFO: renamed from: i */
    ISpan mo16025i();

    boolean isEnabled();

    /* JADX INFO: renamed from: j */
    IHub clone();

    /* JADX INFO: renamed from: k */
    ITransaction mo16027k();

    /* JADX INFO: renamed from: l */
    void mo16028l(Breadcrumb breadcrumb);

    /* JADX INFO: renamed from: m */
    SentryId mo16029m(SentryEnvelope sentryEnvelope, Hint hint);

    /* JADX INFO: renamed from: n */
    void mo16030n();

    /* JADX INFO: renamed from: o */
    default SentryId m16136o(SentryEnvelope sentryEnvelope) {
        return mo16029m(sentryEnvelope, new Hint());
    }

    /* JADX INFO: renamed from: p */
    void mo16031p();

    /* JADX INFO: renamed from: q */
    ITransaction mo16032q(TransactionContext transactionContext, TransactionOptions transactionOptions);

    /* JADX INFO: renamed from: r */
    default SentryId m16137r(SentryTransaction sentryTransaction, TraceContext traceContext, Hint hint) {
        return mo16038y(sentryTransaction, traceContext, hint, null);
    }

    /* JADX INFO: renamed from: s */
    void mo16033s(ScopeCallback scopeCallback);

    /* JADX INFO: renamed from: t */
    SentryId mo16034t(SentryReplayEvent sentryReplayEvent, Hint hint);

    /* JADX INFO: renamed from: u */
    void mo16035u(Throwable th, ISpan iSpan, String str);

    /* JADX INFO: renamed from: v */
    SentryOptions mo16036v();

    /* JADX INFO: renamed from: w */
    default SentryId m16138w(Throwable th) {
        return mo16037x(th, new Hint());
    }

    /* JADX INFO: renamed from: x */
    SentryId mo16037x(Throwable th, Hint hint);

    /* JADX INFO: renamed from: y */
    SentryId mo16038y(SentryTransaction sentryTransaction, TraceContext traceContext, Hint hint, ProfilingTraceData profilingTraceData);

    /* JADX INFO: renamed from: z */
    SentryId mo16039z(SentryEvent sentryEvent, Hint hint);
}
