package io.sentry;

import io.sentry.transport.ITransport;
import io.sentry.transport.NoOpTransport;

/* JADX INFO: renamed from: io.sentry.L0, reason: use source file name */
/* JADX INFO: compiled from: NoOpTransportFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NoOpTransportFactory implements ITransportFactory {

    /* JADX INFO: renamed from: a */
    public static final NoOpTransportFactory f34045a = new NoOpTransportFactory();

    /* JADX INFO: renamed from: b */
    public static NoOpTransportFactory m30254b() {
        return f34045a;
    }

    @Override // io.sentry.ITransportFactory
    /* JADX INFO: renamed from: a */
    public ITransport mo30255a(SentryOptions sentryOptions, RequestDetails requestDetails) {
        return NoOpTransport.m32620f();
    }
}
