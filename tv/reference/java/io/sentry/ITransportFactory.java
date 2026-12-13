package io.sentry;

import io.sentry.transport.ITransport;

/* JADX INFO: renamed from: io.sentry.d0, reason: use source file name */
/* JADX INFO: compiled from: ITransportFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public interface ITransportFactory {
    /* JADX INFO: renamed from: a */
    ITransport mo16075a(SentryOptions sentryOptions, RequestDetails requestDetails);
}
