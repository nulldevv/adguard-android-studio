package io.sentry.clientreport;

import io.sentry.DataCategory;
import io.sentry.DateUtils2;
import io.sentry.SentryEnvelope;
import io.sentry.SentryEnvelopeItem;
import io.sentry.SentryItemType;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.protocol.SentryTransaction;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: io.sentry.clientreport.e, reason: use source file name */
/* JADX INFO: compiled from: ClientReportRecorder.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ClientReportRecorder implements IClientReportRecorder {

    /* JADX INFO: renamed from: a */
    public final IClientReportStorage f35214a = new AtomicClientReportStorage();

    /* JADX INFO: renamed from: b */
    public final SentryOptions f35215b;

    public ClientReportRecorder(SentryOptions sentryOptions) {
        this.f35215b = sentryOptions;
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    /* JADX INFO: renamed from: a */
    public void mo31625a(DiscardReason discardReason, DataCategory dataCategory) {
        mo31627c(discardReason, dataCategory, 1L);
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    /* JADX INFO: renamed from: b */
    public void mo31626b(DiscardReason discardReason, SentryEnvelope sentryEnvelope) {
        if (sentryEnvelope == null) {
            return;
        }
        try {
            Iterator<SentryEnvelopeItem> it = sentryEnvelope.m30046c().iterator();
            while (it.hasNext()) {
                mo31629e(discardReason, it.next());
            }
        } catch (Throwable th) {
            this.f35215b.getLogger().mo30035a(SentryLevel.ERROR, th, "Unable to record lost envelope.", new Object[0]);
        }
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    /* JADX INFO: renamed from: c */
    public void mo31627c(DiscardReason discardReason, DataCategory dataCategory, long j10) {
        try {
            m31631g(discardReason.getReason(), dataCategory.getCategory(), Long.valueOf(j10));
        } catch (Throwable th) {
            this.f35215b.getLogger().mo30035a(SentryLevel.ERROR, th, "Unable to record lost event.", new Object[0]);
        }
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    /* JADX INFO: renamed from: d */
    public SentryEnvelope mo31628d(SentryEnvelope sentryEnvelope) {
        ClientReport clientReportM31632h = m31632h();
        if (clientReportM31632h == null) {
            return sentryEnvelope;
        }
        try {
            this.f35215b.getLogger().mo30037c(SentryLevel.DEBUG, "Attaching client report to envelope.", new Object[0]);
            ArrayList arrayList = new ArrayList();
            Iterator<SentryEnvelopeItem> it = sentryEnvelope.m30046c().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            arrayList.add(SentryEnvelopeItem.m30552x(this.f35215b.getSerializer(), clientReportM31632h));
            return new SentryEnvelope(sentryEnvelope.m30045b(), arrayList);
        } catch (Throwable th) {
            this.f35215b.getLogger().mo30035a(SentryLevel.ERROR, th, "Unable to attach client report to envelope.", new Object[0]);
            return sentryEnvelope;
        }
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    /* JADX INFO: renamed from: e */
    public void mo31629e(DiscardReason discardReason, SentryEnvelopeItem sentryEnvelopeItem) {
        SentryTransaction sentryTransactionM30558G;
        if (sentryEnvelopeItem == null) {
            return;
        }
        try {
            SentryItemType sentryItemTypeM30569b = sentryEnvelopeItem.m30557F().m30569b();
            if (SentryItemType.ClientReport.equals(sentryItemTypeM30569b)) {
                try {
                    m31633i(sentryEnvelopeItem.m30555D(this.f35215b.getSerializer()));
                } catch (Exception unused) {
                    this.f35215b.getLogger().mo30037c(SentryLevel.ERROR, "Unable to restore counts from previous client report.", new Object[0]);
                }
            } else {
                DataCategory dataCategoryM31630f = m31630f(sentryItemTypeM30569b);
                if (dataCategoryM31630f.equals(DataCategory.Transaction) && (sentryTransactionM30558G = sentryEnvelopeItem.m30558G(this.f35215b.getSerializer())) != null) {
                    m31631g(discardReason.getReason(), DataCategory.Span.getCategory(), Long.valueOf(((long) sentryTransactionM30558G.m32287q0().size()) + 1));
                }
                m31631g(discardReason.getReason(), dataCategoryM31630f.getCategory(), 1L);
            }
        } catch (Throwable th) {
            this.f35215b.getLogger().mo30035a(SentryLevel.ERROR, th, "Unable to record lost envelope item.", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: f */
    public final DataCategory m31630f(SentryItemType sentryItemType) {
        if (SentryItemType.Event.equals(sentryItemType)) {
            return DataCategory.Error;
        }
        if (SentryItemType.Session.equals(sentryItemType)) {
            return DataCategory.Session;
        }
        if (SentryItemType.Transaction.equals(sentryItemType)) {
            return DataCategory.Transaction;
        }
        if (SentryItemType.UserFeedback.equals(sentryItemType)) {
            return DataCategory.UserReport;
        }
        if (SentryItemType.Profile.equals(sentryItemType)) {
            return DataCategory.Profile;
        }
        if (SentryItemType.Statsd.equals(sentryItemType)) {
            return DataCategory.MetricBucket;
        }
        if (SentryItemType.Attachment.equals(sentryItemType)) {
            return DataCategory.Attachment;
        }
        if (SentryItemType.CheckIn.equals(sentryItemType)) {
            return DataCategory.Monitor;
        }
        return SentryItemType.ReplayVideo.equals(sentryItemType) ? DataCategory.Replay : DataCategory.Default;
    }

    /* JADX INFO: renamed from: g */
    public final void m31631g(String str, String str2, Long l10) {
        this.f35214a.mo31618b(new ClientReportKey(str, str2), l10);
    }

    /* JADX INFO: renamed from: h */
    public ClientReport m31632h() {
        Date dateM31811c = DateUtils2.m31811c();
        List<DiscardedEvent> listMo31617a = this.f35214a.mo31617a();
        if (listMo31617a.isEmpty()) {
            return null;
        }
        return new ClientReport(dateM31811c, listMo31617a);
    }

    /* JADX INFO: renamed from: i */
    public final void m31633i(ClientReport clientReport) {
        if (clientReport == null) {
            return;
        }
        for (DiscardedEvent discardedEvent : clientReport.m31619a()) {
            m31631g(discardedEvent.m31636c(), discardedEvent.m31634a(), discardedEvent.m31635b());
        }
    }
}
