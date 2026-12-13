package io.sentry;

import io.sentry.transport.ITransport;
import io.sentry.transport.NoOpTransport;

/* JADX INFO: renamed from: io.sentry.L0, reason: use source file name */
/* JADX INFO: compiled from: NoOpTransportFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class NoOpTransportFactory implements ITransportFactory {

    /* JADX INFO: renamed from: a */
    public static final NoOpTransportFactory f14193a = new NoOpTransportFactory();

    /* JADX INFO: renamed from: b */
    public static NoOpTransportFactory m16074b() {
        return f14193a;
    }

    @Override // io.sentry.ITransportFactory
    /* JADX INFO: renamed from: a */
    public ITransport mo16075a(SentryOptions sentryOptions, RequestDetails requestDetails) {
        return NoOpTransport.m18440f();
    }
}
