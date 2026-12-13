package io.sentry.transport;

import io.sentry.Hint;
import io.sentry.SentryEnvelope;

/* JADX INFO: renamed from: io.sentry.transport.t, reason: use source file name */
/* JADX INFO: compiled from: NoOpTransport.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NoOpTransport implements ITransport {

    /* JADX INFO: renamed from: e */
    public static final NoOpTransport f35828e = new NoOpTransport();

    /* JADX INFO: renamed from: f */
    public static NoOpTransport m32620f() {
        return f35828e;
    }

    @Override // io.sentry.transport.ITransport
    /* JADX INFO: renamed from: d */
    public RateLimiter mo32584d() {
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // io.sentry.transport.ITransport
    /* JADX INFO: renamed from: b */
    public void mo32583b(boolean z9) {
    }

    @Override // io.sentry.transport.ITransport
    /* JADX INFO: renamed from: g */
    public void mo32586g(long j10) {
    }

    @Override // io.sentry.transport.ITransport
    /* JADX INFO: renamed from: Q */
    public void mo32582Q(SentryEnvelope sentryEnvelope, Hint hint) {
    }
}
