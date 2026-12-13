package io.sentry;

import io.sentry.util.Objects;

/* JADX INFO: renamed from: io.sentry.l1, reason: use source file name */
/* JADX INFO: compiled from: SendFireAndForgetEnvelopeSender.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SendFireAndForgetEnvelopeSender implements SendCachedEnvelopeFireAndForgetIntegration3 {

    /* JADX INFO: renamed from: a */
    public final SendCachedEnvelopeFireAndForgetIntegration2 f35374a;

    public SendFireAndForgetEnvelopeSender(SendCachedEnvelopeFireAndForgetIntegration2 sendCachedEnvelopeFireAndForgetIntegration2) {
        this.f35374a = (SendCachedEnvelopeFireAndForgetIntegration2) Objects.m32754c(sendCachedEnvelopeFireAndForgetIntegration2, "SendFireAndForgetDirPath is required");
    }

    @Override // io.sentry.SendCachedEnvelopeFireAndForgetIntegration3
    /* JADX INFO: renamed from: d */
    public SendCachedEnvelopeFireAndForgetIntegration mo31827d(IHub iHub, SentryOptions sentryOptions) {
        Objects.m32754c(iHub, "Hub is required");
        Objects.m32754c(sentryOptions, "SentryOptions is required");
        String strMo31131a = this.f35374a.mo31131a();
        if (strMo31131a != null && m31828e(strMo31131a, sentryOptions.getLogger())) {
            return m31826a(new EnvelopeSender(iHub, sentryOptions.getSerializer(), sentryOptions.getLogger(), sentryOptions.getFlushTimeoutMillis(), sentryOptions.getMaxQueueSize()), strMo31131a, sentryOptions.getLogger());
        }
        sentryOptions.getLogger().mo30037c(SentryLevel.ERROR, "No cache dir path is defined in options.", new Object[0]);
        return null;
    }
}
