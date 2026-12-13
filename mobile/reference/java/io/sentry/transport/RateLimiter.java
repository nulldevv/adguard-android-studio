package io.sentry.transport;

import io.sentry.DataCategory;
import io.sentry.Hint;
import io.sentry.SentryEnvelope;
import io.sentry.SentryEnvelopeItem;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.clientreport.DiscardReason;
import io.sentry.hints.Retryable;
import io.sentry.hints.SubmissionResult;
import io.sentry.util.CollectionUtils;
import io.sentry.util.HintUtils;
import io.sentry.util.StringUtils;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: io.sentry.transport.z, reason: use source file name */
/* JADX INFO: compiled from: RateLimiter.java */
/* JADX INFO: loaded from: classes3.dex */
public final class RateLimiter implements Closeable {

    /* JADX INFO: renamed from: e */
    public final ICurrentDateProvider f35839e;

    /* JADX INFO: renamed from: i */
    public final SentryOptions f35840i;

    /* JADX INFO: renamed from: j */
    public final Map<DataCategory, Date> f35841j;

    /* JADX INFO: renamed from: k */
    public final List<b> f35842k;

    /* JADX INFO: renamed from: l */
    public Timer f35843l;

    /* JADX INFO: renamed from: m */
    public final Object f35844m;

    /* JADX INFO: renamed from: io.sentry.transport.z$a */
    /* JADX INFO: compiled from: RateLimiter.java */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            RateLimiter.this.m32639s0();
        }
    }

    /* JADX INFO: renamed from: io.sentry.transport.z$b */
    /* JADX INFO: compiled from: RateLimiter.java */
    public interface b {
        /* JADX INFO: renamed from: p */
        void mo31196p(RateLimiter rateLimiter);
    }

    public RateLimiter(ICurrentDateProvider iCurrentDateProvider, SentryOptions sentryOptions) {
        this.f35841j = new ConcurrentHashMap();
        this.f35842k = new CopyOnWriteArrayList();
        this.f35843l = null;
        this.f35844m = new Object();
        this.f35839e = iCurrentDateProvider;
        this.f35840i = sentryOptions;
    }

    /* JADX INFO: renamed from: p0 */
    public static void m32630p0(Hint hint, final boolean z9) {
        HintUtils.m32731o(hint, SubmissionResult.class, new HintUtils.a() { // from class: io.sentry.transport.x
            @Override // io.sentry.util.HintUtils.a
            public final void accept(Object obj) {
                ((SubmissionResult) obj).mo30890b(false);
            }
        });
        HintUtils.m32731o(hint, Retryable.class, new HintUtils.a() { // from class: io.sentry.transport.y
            @Override // io.sentry.util.HintUtils.a
            public final void accept(Object obj) {
                ((Retryable) obj).mo30891c(z9);
            }
        });
    }

    /* JADX INFO: renamed from: D */
    public SentryEnvelope m32631D(SentryEnvelope sentryEnvelope, Hint hint) {
        ArrayList arrayList = null;
        for (SentryEnvelopeItem sentryEnvelopeItem : sentryEnvelope.m30046c()) {
            if (m32637X(sentryEnvelopeItem.m30557F().m30569b().getItemType())) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(sentryEnvelopeItem);
                this.f35840i.getClientReportRecorder().mo31629e(DiscardReason.RATELIMIT_BACKOFF, sentryEnvelopeItem);
            }
        }
        if (arrayList == null) {
            return sentryEnvelope;
        }
        this.f35840i.getLogger().mo30037c(SentryLevel.INFO, "%d items will be dropped due rate limiting.", Integer.valueOf(arrayList.size()));
        ArrayList arrayList2 = new ArrayList();
        for (SentryEnvelopeItem sentryEnvelopeItem2 : sentryEnvelope.m30046c()) {
            if (!arrayList.contains(sentryEnvelopeItem2)) {
                arrayList2.add(sentryEnvelopeItem2);
            }
        }
        if (!arrayList2.isEmpty()) {
            return new SentryEnvelope(sentryEnvelope.m30045b(), arrayList2);
        }
        this.f35840i.getLogger().mo30037c(SentryLevel.INFO, "Envelope discarded due all items rate limited.", new Object[0]);
        m32630p0(hint, false);
        return null;
    }

    /* JADX INFO: renamed from: E0 */
    public void m32632E0(b bVar) {
        this.f35842k.remove(bVar);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00c8 A[PHI: r2 r3
  0x00c8: PHI (r2v6 java.lang.String[]) = (r2v5 java.lang.String[]), (r2v5 java.lang.String[]), (r2v11 java.lang.String[]) binds: [B:11:0x002b, B:13:0x0035, B:62:0x00c8] A[DONT_GENERATE, DONT_INLINE]
  0x00c8: PHI (r3v2 int) = (r3v1 int), (r3v1 int), (r3v4 int) binds: [B:11:0x002b, B:13:0x0035, B:62:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: I0 */
    public void m32633I0(String str, String str2, int i10) {
        String[] strArr;
        int i11;
        String[] strArr2;
        int i12;
        if (str == null) {
            if (i10 == 429) {
                m32640v(DataCategory.All, new Date(this.f35839e.mo30862a() + m32641x0(str2)));
                return;
            }
            return;
        }
        int i13 = -1;
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        int i14 = 0;
        int i15 = 0;
        while (i15 < length) {
            String[] strArrSplit2 = strArrSplit[i15].replace(" ", "").split(":", i13);
            String str3 = strArrSplit2.length > 4 ? strArrSplit2[4] : null;
            if (strArrSplit2.length > 0) {
                long jM32641x0 = m32641x0(strArrSplit2[i14]);
                if (strArrSplit2.length > 1) {
                    String str4 = strArrSplit2[1];
                    Date date = new Date(this.f35839e.mo30862a() + jM32641x0);
                    if (str4 == null || str4.isEmpty()) {
                        strArr = strArrSplit;
                        i11 = i13;
                        m32640v(DataCategory.All, date);
                    } else {
                        String[] strArrSplit3 = str4.split(";", i13);
                        int length2 = strArrSplit3.length;
                        int i16 = i14;
                        while (i16 < length2) {
                            String str5 = strArrSplit3[i16];
                            DataCategory dataCategoryValueOf = DataCategory.Unknown;
                            try {
                                String strM32778c = StringUtils.m32778c(str5);
                                if (strM32778c != null) {
                                    dataCategoryValueOf = DataCategory.valueOf(strM32778c);
                                    strArr2 = strArrSplit;
                                } else {
                                    strArr2 = strArrSplit;
                                    try {
                                        this.f35840i.getLogger().mo30037c(SentryLevel.ERROR, "Couldn't capitalize: %s", str5);
                                    } catch (IllegalArgumentException e10) {
                                        e = e10;
                                        this.f35840i.getLogger().mo30035a(SentryLevel.INFO, e, "Unknown category: %s", str5);
                                    }
                                }
                            } catch (IllegalArgumentException e11) {
                                e = e11;
                                strArr2 = strArrSplit;
                            }
                            if (DataCategory.Unknown.equals(dataCategoryValueOf)) {
                                i12 = -1;
                            } else {
                                if (!DataCategory.MetricBucket.equals(dataCategoryValueOf) || str3 == null || str3.equals("")) {
                                    i12 = -1;
                                } else {
                                    i12 = -1;
                                    String[] strArrSplit4 = str3.split(";", -1);
                                    if (strArrSplit4.length <= 0 || CollectionUtils.m32703a(strArrSplit4, "custom")) {
                                    }
                                }
                                m32640v(dataCategoryValueOf, date);
                            }
                            i16++;
                            i13 = i12;
                            strArrSplit = strArr2;
                        }
                        strArr = strArrSplit;
                        i11 = i13;
                    }
                } else {
                    strArr = strArrSplit;
                    i11 = i13;
                }
            } else {
                strArr = strArrSplit;
                i11 = i13;
            }
            i15++;
            i13 = i11;
            i14 = 0;
            strArrSplit = strArr;
        }
    }

    /* JADX INFO: renamed from: K */
    public final DataCategory m32634K(String str) {
        str.hashCode();
        switch (str) {
            case "attachment":
                return DataCategory.Attachment;
            case "replay_video":
                return DataCategory.Replay;
            case "statsd":
                return DataCategory.MetricBucket;
            case "profile":
                return DataCategory.Profile;
            case "event":
                return DataCategory.Error;
            case "check_in":
                return DataCategory.Monitor;
            case "session":
                return DataCategory.Session;
            case "transaction":
                return DataCategory.Transaction;
            default:
                return DataCategory.Unknown;
        }
    }

    /* JADX INFO: renamed from: N */
    public boolean m32635N(DataCategory dataCategory) {
        Date date;
        Date date2 = new Date(this.f35839e.mo30862a());
        Date date3 = this.f35841j.get(DataCategory.All);
        if (date3 != null && !date2.after(date3)) {
            return true;
        }
        if (DataCategory.Unknown.equals(dataCategory) || (date = this.f35841j.get(dataCategory)) == null) {
            return false;
        }
        return !date2.after(date);
    }

    /* JADX INFO: renamed from: R */
    public boolean m32636R() {
        Date date = new Date(this.f35839e.mo30862a());
        Iterator<DataCategory> it = this.f35841j.keySet().iterator();
        while (it.hasNext()) {
            Date date2 = this.f35841j.get(it.next());
            if (date2 != null && !date.after(date2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: X */
    public final boolean m32637X(String str) {
        return m32635N(m32634K(str));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f35844m) {
            try {
                Timer timer = this.f35843l;
                if (timer != null) {
                    timer.cancel();
                    this.f35843l = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f35842k.clear();
    }

    /* JADX INFO: renamed from: p */
    public void m32638p(b bVar) {
        this.f35842k.add(bVar);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m32639s0() {
        Iterator<b> it = this.f35842k.iterator();
        while (it.hasNext()) {
            it.next().mo31196p(this);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m32640v(DataCategory dataCategory, Date date) {
        Date date2 = this.f35841j.get(dataCategory);
        if (date2 == null || date.after(date2)) {
            this.f35841j.put(dataCategory, date);
            m32639s0();
            synchronized (this.f35844m) {
                try {
                    if (this.f35843l == null) {
                        this.f35843l = new Timer(true);
                    }
                    this.f35843l.schedule(new a(), date);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final long m32641x0(String str) {
        if (str != null) {
            try {
                return (long) (Double.parseDouble(str) * 1000.0d);
            } catch (NumberFormatException unused) {
            }
        }
        return 60000L;
    }

    public RateLimiter(SentryOptions sentryOptions) {
        this(CurrentDateProvider.m32608b(), sentryOptions);
    }
}
