package io.sentry.clientreport;

import io.sentry.DataCategory;
import io.sentry.SentryEnvelope;
import io.sentry.SentryEnvelopeItem;

/* JADX INFO: renamed from: io.sentry.clientreport.j, reason: use source file name */
/* JADX INFO: compiled from: NoOpClientReportRecorder.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NoOpClientReportRecorder implements IClientReportRecorder {
    @Override // io.sentry.clientreport.IClientReportRecorder
    /* JADX INFO: renamed from: d */
    public SentryEnvelope mo31628d(SentryEnvelope sentryEnvelope) {
        return sentryEnvelope;
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    /* JADX INFO: renamed from: a */
    public void mo31625a(DiscardReason discardReason, DataCategory dataCategory) {
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    /* JADX INFO: renamed from: b */
    public void mo31626b(DiscardReason discardReason, SentryEnvelope sentryEnvelope) {
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    /* JADX INFO: renamed from: e */
    public void mo31629e(DiscardReason discardReason, SentryEnvelopeItem sentryEnvelopeItem) {
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    /* JADX INFO: renamed from: c */
    public void mo31627c(DiscardReason discardReason, DataCategory dataCategory, long j10) {
    }
}
