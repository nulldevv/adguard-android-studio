package io.sentry.clientreport;

import io.sentry.DataCategory;
import io.sentry.DateUtils;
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
/* JADX INFO: loaded from: classes2.dex */
public final class ClientReportRecorder implements IClientReportRecorder {

    /* JADX INFO: renamed from: a */
    public final IClientReportStorage f15362a = new AtomicClientReportStorage();

    /* JADX INFO: renamed from: b */
    public final SentryOptions f15363b;

    public ClientReportRecorder(SentryOptions sentryOptions) {
        this.f15363b = sentryOptions;
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    /* JADX INFO: renamed from: a */
    public void mo17445a(DiscardReason discardReason, DataCategory dataCategory) {
        mo17447c(discardReason, dataCategory, 1L);
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    /* JADX INFO: renamed from: b */
    public void mo17446b(DiscardReason discardReason, SentryEnvelope sentryEnvelope) {
        if (sentryEnvelope == null) {
            return;
        }
        try {
            Iterator<SentryEnvelopeItem> it = sentryEnvelope.m15866c().iterator();
            while (it.hasNext()) {
                mo17449e(discardReason, it.next());
            }
        } catch (Throwable th) {
            this.f15363b.getLogger().mo15855a(SentryLevel.ERROR, th, "Unable to record lost envelope.", new Object[0]);
        }
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    /* JADX INFO: renamed from: c */
    public void mo17447c(DiscardReason discardReason, DataCategory dataCategory, long j9) {
        try {
            m17451g(discardReason.getReason(), dataCategory.getCategory(), Long.valueOf(j9));
        } catch (Throwable th) {
            this.f15363b.getLogger().mo15855a(SentryLevel.ERROR, th, "Unable to record lost event.", new Object[0]);
        }
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    /* JADX INFO: renamed from: d */
    public SentryEnvelope mo17448d(SentryEnvelope sentryEnvelope) {
        ClientReport clientReportM17452h = m17452h();
        if (clientReportM17452h == null) {
            return sentryEnvelope;
        }
        try {
            this.f15363b.getLogger().mo15857c(SentryLevel.DEBUG, "Attaching client report to envelope.", new Object[0]);
            ArrayList arrayList = new ArrayList();
            Iterator<SentryEnvelopeItem> it = sentryEnvelope.m15866c().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            arrayList.add(SentryEnvelopeItem.m16372x(this.f15363b.getSerializer(), clientReportM17452h));
            return new SentryEnvelope(sentryEnvelope.m15865b(), arrayList);
        } catch (Throwable th) {
            this.f15363b.getLogger().mo15855a(SentryLevel.ERROR, th, "Unable to attach client report to envelope.", new Object[0]);
            return sentryEnvelope;
        }
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    /* JADX INFO: renamed from: e */
    public void mo17449e(DiscardReason discardReason, SentryEnvelopeItem sentryEnvelopeItem) {
        SentryTransaction sentryTransactionM16378G;
        if (sentryEnvelopeItem == null) {
            return;
        }
        try {
            SentryItemType sentryItemTypeM16389b = sentryEnvelopeItem.m16377F().m16389b();
            if (SentryItemType.ClientReport.equals(sentryItemTypeM16389b)) {
                try {
                    m17453i(sentryEnvelopeItem.m16375D(this.f15363b.getSerializer()));
                } catch (Exception unused) {
                    this.f15363b.getLogger().mo15857c(SentryLevel.ERROR, "Unable to restore counts from previous client report.", new Object[0]);
                }
            } else {
                DataCategory dataCategoryM17450f = m17450f(sentryItemTypeM16389b);
                if (dataCategoryM17450f.equals(DataCategory.Transaction) && (sentryTransactionM16378G = sentryEnvelopeItem.m16378G(this.f15363b.getSerializer())) != null) {
                    m17451g(discardReason.getReason(), DataCategory.Span.getCategory(), Long.valueOf(((long) sentryTransactionM16378G.m18107q0().size()) + 1));
                }
                m17451g(discardReason.getReason(), dataCategoryM17450f.getCategory(), 1L);
            }
        } catch (Throwable th) {
            this.f15363b.getLogger().mo15855a(SentryLevel.ERROR, th, "Unable to record lost envelope item.", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: f */
    public final DataCategory m17450f(SentryItemType sentryItemType) {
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
    public final void m17451g(String str, String str2, Long l9) {
        this.f15362a.mo17438b(new ClientReportKey(str, str2), l9);
    }

    /* JADX INFO: renamed from: h */
    public ClientReport m17452h() {
        Date dateM17631c = DateUtils.m17631c();
        List<DiscardedEvent> listMo17437a = this.f15362a.mo17437a();
        if (listMo17437a.isEmpty()) {
            return null;
        }
        return new ClientReport(dateM17631c, listMo17437a);
    }

    /* JADX INFO: renamed from: i */
    public final void m17453i(ClientReport clientReport) {
        if (clientReport == null) {
            return;
        }
        for (DiscardedEvent discardedEvent : clientReport.m17439a()) {
            m17451g(discardedEvent.m17456c(), discardedEvent.m17454a(), discardedEvent.m17455b());
        }
    }
}
