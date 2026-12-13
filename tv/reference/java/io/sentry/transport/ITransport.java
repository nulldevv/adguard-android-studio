package io.sentry.transport;

import io.sentry.Hint;
import io.sentry.SentryEnvelope;
import java.io.Closeable;

/* JADX INFO: renamed from: io.sentry.transport.q, reason: use source file name */
/* JADX INFO: compiled from: ITransport.java */
/* JADX INFO: loaded from: classes2.dex */
public interface ITransport extends Closeable {
    /* JADX INFO: renamed from: Q */
    void mo18402Q(SentryEnvelope sentryEnvelope, Hint hint);

    /* JADX INFO: renamed from: b */
    void mo18403b(boolean z9);

    /* JADX INFO: renamed from: d */
    RateLimiter mo18404d();

    /* JADX INFO: renamed from: e */
    default boolean mo18405e() {
        return true;
    }

    /* JADX INFO: renamed from: g */
    void mo18406g(long j9);

    /* JADX INFO: renamed from: t0 */
    default void m18438t0(SentryEnvelope sentryEnvelope) {
        mo18402Q(sentryEnvelope, new Hint());
    }
}
