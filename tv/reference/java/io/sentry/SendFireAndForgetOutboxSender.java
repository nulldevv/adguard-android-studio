package io.sentry;

import io.sentry.util.Objects;

/* JADX INFO: renamed from: io.sentry.m1, reason: use source file name */
/* JADX INFO: compiled from: SendFireAndForgetOutboxSender.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SendFireAndForgetOutboxSender implements SendCachedEnvelopeFireAndForgetIntegration3 {

    /* JADX INFO: renamed from: a */
    public final SendCachedEnvelopeFireAndForgetIntegration2 f15540a;

    public SendFireAndForgetOutboxSender(SendCachedEnvelopeFireAndForgetIntegration2 sendCachedEnvelopeFireAndForgetIntegration2) {
        this.f15540a = (SendCachedEnvelopeFireAndForgetIntegration2) Objects.m18574c(sendCachedEnvelopeFireAndForgetIntegration2, "SendFireAndForgetDirPath is required");
    }

    @Override // io.sentry.SendCachedEnvelopeFireAndForgetIntegration3
    /* JADX INFO: renamed from: d */
    public SendCachedEnvelopeFireAndForgetIntegration mo17647d(IHub iHub, SentryOptions sentryOptions) {
        Objects.m18574c(iHub, "Hub is required");
        Objects.m18574c(sentryOptions, "SentryOptions is required");
        String strMo16952a = this.f15540a.mo16952a();
        if (strMo16952a != null && m17648e(strMo16952a, sentryOptions.getLogger())) {
            return m17646a(new OutboxSender(iHub, sentryOptions.getEnvelopeReader(), sentryOptions.getSerializer(), sentryOptions.getLogger(), sentryOptions.getFlushTimeoutMillis(), sentryOptions.getMaxQueueSize()), strMo16952a, sentryOptions.getLogger());
        }
        sentryOptions.getLogger().mo15857c(SentryLevel.ERROR, "No outbox dir path is defined in options.", new Object[0]);
        return null;
    }
}
