package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.transport.RateLimiter;

/* JADX INFO: renamed from: io.sentry.O, reason: use source file name */
/* JADX INFO: compiled from: IHub.java */
/* JADX INFO: loaded from: classes3.dex */
public interface IHub {
    /* JADX INFO: renamed from: b */
    void mo30200b(boolean z9);

    /* JADX INFO: renamed from: d */
    RateLimiter mo30201d();

    /* JADX INFO: renamed from: e */
    boolean mo30202e();

    /* JADX INFO: renamed from: g */
    void mo30203g(long j10);

    /* JADX INFO: renamed from: h */
    void mo30204h(Breadcrumb breadcrumb, Hint hint);

    /* JADX INFO: renamed from: i */
    ISpan mo30205i();

    boolean isEnabled();

    /* JADX INFO: renamed from: j */
    IHub clone();

    /* JADX INFO: renamed from: k */
    ITransaction mo30207k();

    /* JADX INFO: renamed from: l */
    void mo30208l(Breadcrumb breadcrumb);

    /* JADX INFO: renamed from: m */
    SentryId mo30209m(SentryEnvelope sentryEnvelope, Hint hint);

    /* JADX INFO: renamed from: n */
    void mo30210n();

    /* JADX INFO: renamed from: o */
    default SentryId m30316o(SentryEnvelope sentryEnvelope) {
        return mo30209m(sentryEnvelope, new Hint());
    }

    /* JADX INFO: renamed from: p */
    void mo30211p();

    /* JADX INFO: renamed from: q */
    ITransaction mo30212q(TransactionContext transactionContext, TransactionOptions transactionOptions);

    /* JADX INFO: renamed from: r */
    default SentryId m30317r(SentryTransaction sentryTransaction, TraceContext traceContext, Hint hint) {
        return mo30218y(sentryTransaction, traceContext, hint, null);
    }

    /* JADX INFO: renamed from: s */
    void mo30213s(ScopeCallback scopeCallback);

    /* JADX INFO: renamed from: t */
    SentryId mo30214t(SentryReplayEvent sentryReplayEvent, Hint hint);

    /* JADX INFO: renamed from: u */
    void mo30215u(Throwable th, ISpan iSpan, String str);

    /* JADX INFO: renamed from: v */
    SentryOptions mo30216v();

    /* JADX INFO: renamed from: w */
    default SentryId m30318w(Throwable th) {
        return mo30217x(th, new Hint());
    }

    /* JADX INFO: renamed from: x */
    SentryId mo30217x(Throwable th, Hint hint);

    /* JADX INFO: renamed from: y */
    SentryId mo30218y(SentryTransaction sentryTransaction, TraceContext traceContext, Hint hint, ProfilingTraceData profilingTraceData);

    /* JADX INFO: renamed from: z */
    SentryId mo30219z(SentryEvent sentryEvent, Hint hint);
}
