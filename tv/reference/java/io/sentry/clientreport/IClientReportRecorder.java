package io.sentry.clientreport;

import io.sentry.DataCategory;
import io.sentry.SentryEnvelope;
import io.sentry.SentryEnvelopeItem;

/* JADX INFO: renamed from: io.sentry.clientreport.h, reason: use source file name */
/* JADX INFO: compiled from: IClientReportRecorder.java */
/* JADX INFO: loaded from: classes2.dex */
public interface IClientReportRecorder {
    /* JADX INFO: renamed from: a */
    void mo17445a(DiscardReason discardReason, DataCategory dataCategory);

    /* JADX INFO: renamed from: b */
    void mo17446b(DiscardReason discardReason, SentryEnvelope sentryEnvelope);

    /* JADX INFO: renamed from: c */
    void mo17447c(DiscardReason discardReason, DataCategory dataCategory, long j9);

    /* JADX INFO: renamed from: d */
    SentryEnvelope mo17448d(SentryEnvelope sentryEnvelope);

    /* JADX INFO: renamed from: e */
    void mo17449e(DiscardReason discardReason, SentryEnvelopeItem sentryEnvelopeItem);
}
