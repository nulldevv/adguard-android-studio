package io.sentry.clientreport;

import io.sentry.DataCategory;
import io.sentry.SentryEnvelope;
import io.sentry.SentryEnvelopeItem;

/* JADX INFO: renamed from: io.sentry.clientreport.h, reason: use source file name */
/* JADX INFO: compiled from: IClientReportRecorder.java */
/* JADX INFO: loaded from: classes3.dex */
public interface IClientReportRecorder {
    /* JADX INFO: renamed from: a */
    void mo31625a(DiscardReason discardReason, DataCategory dataCategory);

    /* JADX INFO: renamed from: b */
    void mo31626b(DiscardReason discardReason, SentryEnvelope sentryEnvelope);

    /* JADX INFO: renamed from: c */
    void mo31627c(DiscardReason discardReason, DataCategory dataCategory, long j10);

    /* JADX INFO: renamed from: d */
    SentryEnvelope mo31628d(SentryEnvelope sentryEnvelope);

    /* JADX INFO: renamed from: e */
    void mo31629e(DiscardReason discardReason, SentryEnvelopeItem sentryEnvelopeItem);
}
