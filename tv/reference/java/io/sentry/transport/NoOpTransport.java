package io.sentry.transport;

import io.sentry.Hint;
import io.sentry.SentryEnvelope;

/* JADX INFO: renamed from: io.sentry.transport.t, reason: use source file name */
/* JADX INFO: compiled from: NoOpTransport.java */
/* JADX INFO: loaded from: classes2.dex */
public final class NoOpTransport implements ITransport {

    /* JADX INFO: renamed from: e */
    public static final NoOpTransport f15976e = new NoOpTransport();

    /* JADX INFO: renamed from: f */
    public static NoOpTransport m18440f() {
        return f15976e;
    }

    @Override // io.sentry.transport.ITransport
    /* JADX INFO: renamed from: d */
    public RateLimiter mo18404d() {
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // io.sentry.transport.ITransport
    /* JADX INFO: renamed from: b */
    public void mo18403b(boolean z9) {
    }

    @Override // io.sentry.transport.ITransport
    /* JADX INFO: renamed from: g */
    public void mo18406g(long j9) {
    }

    @Override // io.sentry.transport.ITransport
    /* JADX INFO: renamed from: Q */
    public void mo18402Q(SentryEnvelope sentryEnvelope, Hint hint) {
    }
}
