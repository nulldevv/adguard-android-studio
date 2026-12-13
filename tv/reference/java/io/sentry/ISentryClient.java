package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.transport.RateLimiter;

/* JADX INFO: renamed from: io.sentry.X, reason: use source file name */
/* JADX INFO: compiled from: ISentryClient.java */
/* JADX INFO: loaded from: classes2.dex */
public interface ISentryClient {
    /* JADX INFO: renamed from: a */
    void mo16301a(Session session, Hint hint);

    /* JADX INFO: renamed from: b */
    void mo16302b(boolean z9);

    /* JADX INFO: renamed from: c */
    SentryId mo16303c(SentryReplayEvent sentryReplayEvent, IScope iScope, Hint hint);

    /* JADX INFO: renamed from: d */
    RateLimiter mo16304d();

    /* JADX INFO: renamed from: e */
    default boolean mo16305e() {
        return true;
    }

    /* JADX INFO: renamed from: g */
    void mo16306g(long j9);

    /* JADX INFO: renamed from: h */
    SentryId mo16307h(SentryTransaction sentryTransaction, TraceContext traceContext, IScope iScope, Hint hint, ProfilingTraceData profilingTraceData);

    /* JADX INFO: renamed from: i */
    SentryId mo16308i(SentryEvent sentryEvent, IScope iScope, Hint hint);

    /* JADX INFO: renamed from: m */
    SentryId mo16309m(SentryEnvelope sentryEnvelope, Hint hint);

    /* JADX INFO: renamed from: o */
    default SentryId m16310o(SentryEnvelope sentryEnvelope) {
        return mo16309m(sentryEnvelope, null);
    }
}
