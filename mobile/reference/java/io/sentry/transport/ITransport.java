package io.sentry.transport;

import io.sentry.Hint;
import io.sentry.SentryEnvelope;
import java.io.Closeable;

/* JADX INFO: renamed from: io.sentry.transport.q, reason: use source file name */
/* JADX INFO: compiled from: ITransport.java */
/* JADX INFO: loaded from: classes3.dex */
public interface ITransport extends Closeable {
    /* JADX INFO: renamed from: Q */
    void mo32582Q(SentryEnvelope sentryEnvelope, Hint hint);

    /* JADX INFO: renamed from: b */
    void mo32583b(boolean z9);

    /* JADX INFO: renamed from: d */
    RateLimiter mo32584d();

    /* JADX INFO: renamed from: e */
    default boolean mo32585e() {
        return true;
    }

    /* JADX INFO: renamed from: g */
    void mo32586g(long j10);

    /* JADX INFO: renamed from: v0 */
    default void m32618v0(SentryEnvelope sentryEnvelope) {
        mo32582Q(sentryEnvelope, new Hint());
    }
}
