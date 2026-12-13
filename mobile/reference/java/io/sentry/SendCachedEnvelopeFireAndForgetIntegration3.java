package io.sentry;

import java.io.File;

/* JADX INFO: renamed from: io.sentry.k1, reason: use source file name */
/* JADX INFO: compiled from: SendCachedEnvelopeFireAndForgetIntegration.java */
/* JADX INFO: loaded from: classes3.dex */
public interface SendCachedEnvelopeFireAndForgetIntegration3 {
    /* JADX INFO: renamed from: c */
    static /* synthetic */ void m31825c(ILogger iLogger, String str, DirectoryProcessor directoryProcessor, File file) {
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        iLogger.mo30037c(sentryLevel, "Started processing cached files from %s", str);
        directoryProcessor.mo30337e(file);
        iLogger.mo30037c(sentryLevel, "Finished processing cached files from %s", str);
    }

    /* JADX INFO: renamed from: a */
    default SendCachedEnvelopeFireAndForgetIntegration m31826a(final DirectoryProcessor directoryProcessor, final String str, final ILogger iLogger) {
        final File file = new File(str);
        return new SendCachedEnvelopeFireAndForgetIntegration() { // from class: io.sentry.j1
            @Override // io.sentry.SendCachedEnvelopeFireAndForgetIntegration
            /* JADX INFO: renamed from: a */
            public final void mo31739a() {
                SendCachedEnvelopeFireAndForgetIntegration3.m31825c(iLogger, str, directoryProcessor, file);
            }
        };
    }

    /* JADX INFO: renamed from: d */
    SendCachedEnvelopeFireAndForgetIntegration mo31827d(IHub iHub, SentryOptions sentryOptions);

    /* JADX INFO: renamed from: e */
    default boolean m31828e(String str, ILogger iLogger) {
        if (str != null && !str.isEmpty()) {
            return true;
        }
        iLogger.mo30037c(SentryLevel.INFO, "No cached dir path is defined in options.", new Object[0]);
        return false;
    }
}
