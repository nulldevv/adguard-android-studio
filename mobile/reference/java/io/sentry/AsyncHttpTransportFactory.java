package io.sentry;

import io.sentry.transport.AsyncHttpTransport;
import io.sentry.transport.ITransport;
import io.sentry.transport.RateLimiter;
import io.sentry.util.Objects;

/* JADX INFO: renamed from: io.sentry.a, reason: use source file name */
/* JADX INFO: compiled from: AsyncHttpTransportFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AsyncHttpTransportFactory implements ITransportFactory {
    @Override // io.sentry.ITransportFactory
    /* JADX INFO: renamed from: a */
    public ITransport mo30255a(SentryOptions sentryOptions, RequestDetails requestDetails) {
        Objects.m32754c(sentryOptions, "options is required");
        Objects.m32754c(requestDetails, "requestDetails is required");
        return new AsyncHttpTransport(sentryOptions, new RateLimiter(sentryOptions), sentryOptions.getTransportGate(), requestDetails);
    }
}
