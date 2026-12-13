package io.sentry;

import io.sentry.util.Objects;

/* JADX INFO: renamed from: io.sentry.m1, reason: use source file name */
/* JADX INFO: compiled from: SendFireAndForgetOutboxSender.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SendFireAndForgetOutboxSender implements SendCachedEnvelopeFireAndForgetIntegration3 {

    /* JADX INFO: renamed from: a */
    public final SendCachedEnvelopeFireAndForgetIntegration2 f35392a;

    public SendFireAndForgetOutboxSender(SendCachedEnvelopeFireAndForgetIntegration2 sendCachedEnvelopeFireAndForgetIntegration2) {
        this.f35392a = (SendCachedEnvelopeFireAndForgetIntegration2) Objects.m32754c(sendCachedEnvelopeFireAndForgetIntegration2, "SendFireAndForgetDirPath is required");
    }

    @Override // io.sentry.SendCachedEnvelopeFireAndForgetIntegration3
    /* JADX INFO: renamed from: d */
    public SendCachedEnvelopeFireAndForgetIntegration mo31827d(IHub iHub, SentryOptions sentryOptions) {
        Objects.m32754c(iHub, "Hub is required");
        Objects.m32754c(sentryOptions, "SentryOptions is required");
        String strMo31131a = this.f35392a.mo31131a();
        if (strMo31131a != null && m31828e(strMo31131a, sentryOptions.getLogger())) {
            return m31826a(new OutboxSender(iHub, sentryOptions.getEnvelopeReader(), sentryOptions.getSerializer(), sentryOptions.getLogger(), sentryOptions.getFlushTimeoutMillis(), sentryOptions.getMaxQueueSize()), strMo31131a, sentryOptions.getLogger());
        }
        sentryOptions.getLogger().mo30037c(SentryLevel.ERROR, "No outbox dir path is defined in options.", new Object[0]);
        return null;
    }
}
