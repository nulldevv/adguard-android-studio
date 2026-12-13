package io.sentry;

import java.io.File;

/* JADX INFO: renamed from: io.sentry.k1, reason: use source file name */
/* JADX INFO: compiled from: SendCachedEnvelopeFireAndForgetIntegration.java */
/* JADX INFO: loaded from: classes2.dex */
public interface SendCachedEnvelopeFireAndForgetIntegration3 {
    /* JADX INFO: renamed from: c */
    static /* synthetic */ void m17645c(ILogger iLogger, String str, DirectoryProcessor directoryProcessor, File file) {
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        iLogger.mo15857c(sentryLevel, "Started processing cached files from %s", str);
        directoryProcessor.mo16157e(file);
        iLogger.mo15857c(sentryLevel, "Finished processing cached files from %s", str);
    }

    /* JADX INFO: renamed from: a */
    default SendCachedEnvelopeFireAndForgetIntegration m17646a(final DirectoryProcessor directoryProcessor, final String str, final ILogger iLogger) {
        final File file = new File(str);
        return new SendCachedEnvelopeFireAndForgetIntegration() { // from class: io.sentry.j1
            @Override // io.sentry.SendCachedEnvelopeFireAndForgetIntegration
            /* JADX INFO: renamed from: a */
            public final void mo17559a() {
                SendCachedEnvelopeFireAndForgetIntegration3.m17645c(iLogger, str, directoryProcessor, file);
            }
        };
    }

    /* JADX INFO: renamed from: d */
    SendCachedEnvelopeFireAndForgetIntegration mo17647d(IHub iHub, SentryOptions sentryOptions);

    /* JADX INFO: renamed from: e */
    default boolean m17648e(String str, ILogger iLogger) {
        if (str != null && !str.isEmpty()) {
            return true;
        }
        iLogger.mo15857c(SentryLevel.INFO, "No cached dir path is defined in options.", new Object[0]);
        return false;
    }
}
