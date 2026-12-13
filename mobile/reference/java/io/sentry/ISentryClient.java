package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.transport.RateLimiter;

/* JADX INFO: renamed from: io.sentry.X, reason: use source file name */
/* JADX INFO: compiled from: ISentryClient.java */
/* JADX INFO: loaded from: classes3.dex */
public interface ISentryClient {
    /* JADX INFO: renamed from: a */
    void mo30481a(Session session, Hint hint);

    /* JADX INFO: renamed from: b */
    void mo30482b(boolean z9);

    /* JADX INFO: renamed from: c */
    SentryId mo30483c(SentryReplayEvent sentryReplayEvent, IScope iScope, Hint hint);

    /* JADX INFO: renamed from: d */
    RateLimiter mo30484d();

    /* JADX INFO: renamed from: e */
    default boolean mo30485e() {
        return true;
    }

    /* JADX INFO: renamed from: g */
    void mo30486g(long j10);

    /* JADX INFO: renamed from: h */
    SentryId mo30487h(SentryTransaction sentryTransaction, TraceContext traceContext, IScope iScope, Hint hint, ProfilingTraceData profilingTraceData);

    /* JADX INFO: renamed from: i */
    SentryId mo30488i(SentryEvent sentryEvent, IScope iScope, Hint hint);

    /* JADX INFO: renamed from: m */
    SentryId mo30489m(SentryEnvelope sentryEnvelope, Hint hint);

    /* JADX INFO: renamed from: o */
    default SentryId m30490o(SentryEnvelope sentryEnvelope) {
        return mo30489m(sentryEnvelope, null);
    }
}
