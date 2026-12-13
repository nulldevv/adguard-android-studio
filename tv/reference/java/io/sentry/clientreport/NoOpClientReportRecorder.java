package io.sentry.clientreport;

import io.sentry.DataCategory;
import io.sentry.SentryEnvelope;
import io.sentry.SentryEnvelopeItem;

/* JADX INFO: renamed from: io.sentry.clientreport.j, reason: use source file name */
/* JADX INFO: compiled from: NoOpClientReportRecorder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class NoOpClientReportRecorder implements IClientReportRecorder {
    @Override // io.sentry.clientreport.IClientReportRecorder
    /* JADX INFO: renamed from: d */
    public SentryEnvelope mo17448d(SentryEnvelope sentryEnvelope) {
        return sentryEnvelope;
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    /* JADX INFO: renamed from: a */
    public void mo17445a(DiscardReason discardReason, DataCategory dataCategory) {
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    /* JADX INFO: renamed from: b */
    public void mo17446b(DiscardReason discardReason, SentryEnvelope sentryEnvelope) {
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    /* JADX INFO: renamed from: e */
    public void mo17449e(DiscardReason discardReason, SentryEnvelopeItem sentryEnvelopeItem) {
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    /* JADX INFO: renamed from: c */
    public void mo17447c(DiscardReason discardReason, DataCategory dataCategory, long j9) {
    }
}
