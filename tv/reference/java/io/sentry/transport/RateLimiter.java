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
/* JADX INFO: loaded from: classes2.dex */
public final class RateLimiter implements Closeable {

    /* JADX INFO: renamed from: e */
    public final ICurrentDateProvider f15987e;

    /* JADX INFO: renamed from: i */
    public final SentryOptions f15988i;

    /* JADX INFO: renamed from: j */
    public final Map<DataCategory, Date> f15989j;

    /* JADX INFO: renamed from: k */
    public final List<b> f15990k;

    /* JADX INFO: renamed from: l */
    public Timer f15991l;

    /* JADX INFO: renamed from: m */
    public final Object f15992m;

    /* JADX INFO: renamed from: io.sentry.transport.z$a */
    /* JADX INFO: compiled from: RateLimiter.java */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            RateLimiter.this.m18459s0();
        }
    }

    /* JADX INFO: renamed from: io.sentry.transport.z$b */
    /* JADX INFO: compiled from: RateLimiter.java */
    public interface b {
        /* JADX INFO: renamed from: o */
        void mo17017o(RateLimiter rateLimiter);
    }

    public RateLimiter(ICurrentDateProvider iCurrentDateProvider, SentryOptions sentryOptions) {
        this.f15989j = new ConcurrentHashMap();
        this.f15990k = new CopyOnWriteArrayList();
        this.f15991l = null;
        this.f15992m = new Object();
        this.f15987e = iCurrentDateProvider;
        this.f15988i = sentryOptions;
    }

    /* JADX INFO: renamed from: o0 */
    public static void m18450o0(Hint hint, final boolean z9) {
        HintUtils.m18551o(hint, SubmissionResult.class, new HintUtils.a() { // from class: io.sentry.transport.x
            @Override // io.sentry.util.HintUtils.a
            public final void accept(Object obj) {
                ((SubmissionResult) obj).mo16710b(false);
            }
        });
        HintUtils.m18551o(hint, Retryable.class, new HintUtils.a() { // from class: io.sentry.transport.y
            @Override // io.sentry.util.HintUtils.a
            public final void accept(Object obj) {
                ((Retryable) obj).mo16711c(z9);
            }
        });
    }

    /* JADX INFO: renamed from: A0 */
    public void m18451A0(b bVar) {
        this.f15990k.remove(bVar);
    }

    /* JADX INFO: renamed from: B */
    public SentryEnvelope m18452B(SentryEnvelope sentryEnvelope, Hint hint) {
        ArrayList arrayList = null;
        for (SentryEnvelopeItem sentryEnvelopeItem : sentryEnvelope.m15866c()) {
            if (m18457T(sentryEnvelopeItem.m16377F().m16389b().getItemType())) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(sentryEnvelopeItem);
                this.f15988i.getClientReportRecorder().mo17449e(DiscardReason.RATELIMIT_BACKOFF, sentryEnvelopeItem);
            }
        }
        if (arrayList == null) {
            return sentryEnvelope;
        }
        this.f15988i.getLogger().mo15857c(SentryLevel.INFO, "%d items will be dropped due rate limiting.", Integer.valueOf(arrayList.size()));
        ArrayList arrayList2 = new ArrayList();
        for (SentryEnvelopeItem sentryEnvelopeItem2 : sentryEnvelope.m15866c()) {
            if (!arrayList.contains(sentryEnvelopeItem2)) {
                arrayList2.add(sentryEnvelopeItem2);
            }
        }
        if (!arrayList2.isEmpty()) {
            return new SentryEnvelope(sentryEnvelope.m15865b(), arrayList2);
        }
        this.f15988i.getLogger().mo15857c(SentryLevel.INFO, "Envelope discarded due all items rate limited.", new Object[0]);
        m18450o0(hint, false);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00c8 A[PHI: r2 r3
  0x00c8: PHI (r2v6 java.lang.String[]) = (r2v5 java.lang.String[]), (r2v5 java.lang.String[]), (r2v11 java.lang.String[]) binds: [B:11:0x002b, B:13:0x0035, B:62:0x00c8] A[DONT_GENERATE, DONT_INLINE]
  0x00c8: PHI (r3v2 int) = (r3v1 int), (r3v1 int), (r3v4 int) binds: [B:11:0x002b, B:13:0x0035, B:62:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: D0 */
    public void m18453D0(String str, String str2, int i9) {
        String[] strArr;
        int i10;
        String[] strArr2;
        int i11;
        if (str == null) {
            if (i9 == 429) {
                m18460u(DataCategory.All, new Date(this.f15987e.mo16682a() + m18461v0(str2)));
                return;
            }
            return;
        }
        int i12 = -1;
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        int i13 = 0;
        int i14 = 0;
        while (i14 < length) {
            String[] strArrSplit2 = strArrSplit[i14].replace(" ", "").split(":", i12);
            String str3 = strArrSplit2.length > 4 ? strArrSplit2[4] : null;
            if (strArrSplit2.length > 0) {
                long jM18461v0 = m18461v0(strArrSplit2[i13]);
                if (strArrSplit2.length > 1) {
                    String str4 = strArrSplit2[1];
                    Date date = new Date(this.f15987e.mo16682a() + jM18461v0);
                    if (str4 == null || str4.isEmpty()) {
                        strArr = strArrSplit;
                        i10 = i12;
                        m18460u(DataCategory.All, date);
                    } else {
                        String[] strArrSplit3 = str4.split(";", i12);
                        int length2 = strArrSplit3.length;
                        int i15 = i13;
                        while (i15 < length2) {
                            String str5 = strArrSplit3[i15];
                            DataCategory dataCategoryValueOf = DataCategory.Unknown;
                            try {
                                String strM18598c = StringUtils.m18598c(str5);
                                if (strM18598c != null) {
                                    dataCategoryValueOf = DataCategory.valueOf(strM18598c);
                                    strArr2 = strArrSplit;
                                } else {
                                    strArr2 = strArrSplit;
                                    try {
                                        this.f15988i.getLogger().mo15857c(SentryLevel.ERROR, "Couldn't capitalize: %s", str5);
                                    } catch (IllegalArgumentException e9) {
                                        e = e9;
                                        this.f15988i.getLogger().mo15855a(SentryLevel.INFO, e, "Unknown category: %s", str5);
                                    }
                                }
                            } catch (IllegalArgumentException e10) {
                                e = e10;
                                strArr2 = strArrSplit;
                            }
                            if (DataCategory.Unknown.equals(dataCategoryValueOf)) {
                                i11 = -1;
                            } else {
                                if (!DataCategory.MetricBucket.equals(dataCategoryValueOf) || str3 == null || str3.equals("")) {
                                    i11 = -1;
                                } else {
                                    i11 = -1;
                                    String[] strArrSplit4 = str3.split(";", -1);
                                    if (strArrSplit4.length <= 0 || CollectionUtils.m18523a(strArrSplit4, "custom")) {
                                    }
                                }
                                m18460u(dataCategoryValueOf, date);
                            }
                            i15++;
                            i12 = i11;
                            strArrSplit = strArr2;
                        }
                        strArr = strArrSplit;
                        i10 = i12;
                    }
                } else {
                    strArr = strArrSplit;
                    i10 = i12;
                }
            } else {
                strArr = strArrSplit;
                i10 = i12;
            }
            i14++;
            i12 = i10;
            i13 = 0;
            strArrSplit = strArr;
        }
    }

    /* JADX INFO: renamed from: J */
    public final DataCategory m18454J(String str) {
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
    public boolean m18455N(DataCategory dataCategory) {
        Date date;
        Date date2 = new Date(this.f15987e.mo16682a());
        Date date3 = this.f15989j.get(DataCategory.All);
        if (date3 != null && !date2.after(date3)) {
            return true;
        }
        if (DataCategory.Unknown.equals(dataCategory) || (date = this.f15989j.get(dataCategory)) == null) {
            return false;
        }
        return !date2.after(date);
    }

    /* JADX INFO: renamed from: S */
    public boolean m18456S() {
        Date date = new Date(this.f15987e.mo16682a());
        Iterator<DataCategory> it = this.f15989j.keySet().iterator();
        while (it.hasNext()) {
            Date date2 = this.f15989j.get(it.next());
            if (date2 != null && !date.after(date2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m18457T(String str) {
        return m18455N(m18454J(str));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f15992m) {
            try {
                Timer timer = this.f15991l;
                if (timer != null) {
                    timer.cancel();
                    this.f15991l = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f15990k.clear();
    }

    /* JADX INFO: renamed from: o */
    public void m18458o(b bVar) {
        this.f15990k.add(bVar);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m18459s0() {
        Iterator<b> it = this.f15990k.iterator();
        while (it.hasNext()) {
            it.next().mo17017o(this);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m18460u(DataCategory dataCategory, Date date) {
        Date date2 = this.f15989j.get(dataCategory);
        if (date2 == null || date.after(date2)) {
            this.f15989j.put(dataCategory, date);
            m18459s0();
            synchronized (this.f15992m) {
                try {
                    if (this.f15991l == null) {
                        this.f15991l = new Timer(true);
                    }
                    this.f15991l.schedule(new a(), date);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final long m18461v0(String str) {
        if (str != null) {
            try {
                return (long) (Double.parseDouble(str) * 1000.0d);
            } catch (NumberFormatException unused) {
            }
        }
        return 60000L;
    }

    public RateLimiter(SentryOptions sentryOptions) {
        this(CurrentDateProvider.m18428b(), sentryOptions);
    }
}
