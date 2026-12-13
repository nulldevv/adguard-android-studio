package io.sentry.android.core;

import io.sentry.DateUtils2;
import io.sentry.IPerformanceContinuousCollector;
import io.sentry.ISpan;
import io.sentry.ITransaction;
import io.sentry.NoOpSpan;
import io.sentry.NoOpTransaction;
import io.sentry.SentryDate;
import io.sentry.SentryNanotimeDate;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import java.util.Comparator;
import java.util.Date;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.android.core.z0, reason: use source file name */
/* JADX INFO: compiled from: SpanFrameMetricsCollector.java */
/* JADX INFO: loaded from: classes3.dex */
public class SpanFrameMetricsCollector implements IPerformanceContinuousCollector, SentryFrameMetricsCollector.b {

    /* JADX INFO: renamed from: h */
    public static final long f34710h = TimeUnit.SECONDS.toNanos(1);

    /* JADX INFO: renamed from: i */
    public static final SentryNanotimeDate f34711i = new SentryNanotimeDate(new Date(0), 0);

    /* JADX INFO: renamed from: a */
    public final boolean f34712a;

    /* JADX INFO: renamed from: c */
    public final SentryFrameMetricsCollector f34714c;

    /* JADX INFO: renamed from: d */
    public volatile String f34715d;

    /* JADX INFO: renamed from: b */
    public final Object f34713b = new Object();

    /* JADX INFO: renamed from: e */
    public final SortedSet<ISpan> f34716e = new TreeSet(new Comparator() { // from class: io.sentry.android.core.y0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return SpanFrameMetricsCollector.m31147j((ISpan) obj, (ISpan) obj2);
        }
    });

    /* JADX INFO: renamed from: f */
    public final ConcurrentSkipListSet<a> f34717f = new ConcurrentSkipListSet<>();

    /* JADX INFO: renamed from: g */
    public long f34718g = 16666666;

    /* JADX INFO: renamed from: io.sentry.android.core.z0$a */
    /* JADX INFO: compiled from: SpanFrameMetricsCollector.java */
    public static class a implements Comparable<a> {

        /* JADX INFO: renamed from: e */
        public final long f34719e;

        /* JADX INFO: renamed from: i */
        public final long f34720i;

        /* JADX INFO: renamed from: j */
        public final long f34721j;

        /* JADX INFO: renamed from: k */
        public final long f34722k;

        /* JADX INFO: renamed from: l */
        public final boolean f34723l;

        /* JADX INFO: renamed from: m */
        public final boolean f34724m;

        /* JADX INFO: renamed from: n */
        public final long f34725n;

        public a(long j10) {
            this(j10, j10, 0L, 0L, false, false, 0L);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return Long.compare(this.f34720i, aVar.f34720i);
        }

        public a(long j10, long j11, long j12, long j13, boolean z9, boolean z10, long j14) {
            this.f34719e = j10;
            this.f34720i = j11;
            this.f34721j = j12;
            this.f34722k = j13;
            this.f34723l = z9;
            this.f34724m = z10;
            this.f34725n = j14;
        }
    }

    public SpanFrameMetricsCollector(SentryAndroidOptions sentryAndroidOptions, SentryFrameMetricsCollector sentryFrameMetricsCollector) {
        this.f34714c = sentryFrameMetricsCollector;
        this.f34712a = sentryAndroidOptions.isEnablePerformanceV2() && sentryAndroidOptions.isEnableFramesTracking();
    }

    /* JADX INFO: renamed from: g */
    public static int m31145g(SentryFrameMetrics sentryFrameMetrics, long j10, long j11, long j12) {
        long jMax = Math.max(0L, j11 - j12);
        if (!SentryFrameMetricsCollector.m31026h(jMax, j10)) {
            return 0;
        }
        sentryFrameMetrics.m31115a(jMax, Math.max(0L, jMax - j10), true, SentryFrameMetricsCollector.m31025g(jMax));
        return 1;
    }

    /* JADX INFO: renamed from: i */
    public static int m31146i(SentryFrameMetrics sentryFrameMetrics, long j10, long j11) {
        long jM31121g = j11 - sentryFrameMetrics.m31121g();
        if (jM31121g > 0) {
            return (int) Math.ceil(jM31121g / j10);
        }
        return 0;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ int m31147j(ISpan iSpan, ISpan iSpan2) {
        int iCompareTo = iSpan.mo30137x().compareTo(iSpan2.mo30137x());
        return iCompareTo != 0 ? iCompareTo : iSpan.mo30130q().m30263h().toString().compareTo(iSpan2.mo30130q().m30263h().toString());
    }

    /* JADX INFO: renamed from: k */
    public static long m31148k(SentryDate sentryDate) {
        if (sentryDate instanceof SentryNanotimeDate) {
            return sentryDate.mo31830d(f34711i);
        }
        return System.nanoTime() - (DateUtils2.m31816h(System.currentTimeMillis()) - sentryDate.mo31685j());
    }

    @Override // io.sentry.IPerformanceContinuousCollector
    /* JADX INFO: renamed from: a */
    public void mo30372a(ISpan iSpan) {
        if (!this.f34712a || (iSpan instanceof NoOpSpan) || (iSpan instanceof NoOpTransaction)) {
            return;
        }
        synchronized (this.f34713b) {
            try {
                if (this.f34716e.contains(iSpan)) {
                    m31149h(iSpan);
                    synchronized (this.f34713b) {
                        try {
                            if (this.f34716e.isEmpty()) {
                                clear();
                            } else {
                                this.f34717f.headSet(new a(m31148k(this.f34716e.first().mo30137x()))).clear();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.sentry.IPerformanceContinuousCollector
    /* JADX INFO: renamed from: b */
    public void mo30373b(ISpan iSpan) {
        if (!this.f34712a || (iSpan instanceof NoOpSpan) || (iSpan instanceof NoOpTransaction)) {
            return;
        }
        synchronized (this.f34713b) {
            try {
                this.f34716e.add(iSpan);
                if (this.f34715d == null) {
                    this.f34715d = this.f34714c.m31034m(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.sentry.IPerformanceContinuousCollector
    public void clear() {
        synchronized (this.f34713b) {
            try {
                if (this.f34715d != null) {
                    this.f34714c.m31035n(this.f34715d);
                    this.f34715d = null;
                }
                this.f34717f.clear();
                this.f34716e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.sentry.android.core.internal.util.SentryFrameMetricsCollector.b
    /* JADX INFO: renamed from: d */
    public void mo30708d(long j10, long j11, long j12, long j13, boolean z9, boolean z10, float f10) {
        if (this.f34717f.size() > 3600) {
            return;
        }
        long j14 = (long) (f34710h / ((double) f10));
        this.f34718g = j14;
        if (z9 || z10) {
            this.f34717f.add(new a(j10, j11, j12, j13, z9, z10, j14));
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m31149h(ISpan iSpan) {
        synchronized (this.f34713b) {
            try {
                if (this.f34716e.remove(iSpan)) {
                    SentryDate sentryDateMo30132s = iSpan.mo30132s();
                    if (sentryDateMo30132s == null) {
                        return;
                    }
                    long jM31148k = m31148k(iSpan.mo30137x());
                    long jM31148k2 = m31148k(sentryDateMo30132s);
                    long j10 = jM31148k2 - jM31148k;
                    long j11 = 0;
                    if (j10 <= 0) {
                        return;
                    }
                    SentryFrameMetrics sentryFrameMetrics = new SentryFrameMetrics();
                    long j12 = this.f34718g;
                    if (!this.f34717f.isEmpty()) {
                        for (a aVar : this.f34717f.tailSet(new a(jM31148k))) {
                            if (aVar.f34719e > jM31148k2) {
                                break;
                            }
                            if (aVar.f34719e >= jM31148k && aVar.f34720i <= jM31148k2) {
                                sentryFrameMetrics.m31115a(aVar.f34721j, aVar.f34722k, aVar.f34723l, aVar.f34724m);
                            } else if ((jM31148k > aVar.f34719e && jM31148k < aVar.f34720i) || (jM31148k2 > aVar.f34719e && jM31148k2 < aVar.f34720i)) {
                                long jMin = Math.min(aVar.f34722k - Math.max(j11, Math.max(j11, jM31148k - aVar.f34719e) - aVar.f34725n), j10);
                                long jMin2 = Math.min(jM31148k2, aVar.f34720i) - Math.max(jM31148k, aVar.f34719e);
                                sentryFrameMetrics.m31115a(jMin2, jMin, SentryFrameMetricsCollector.m31026h(jMin2, aVar.f34725n), SentryFrameMetricsCollector.m31025g(jMin2));
                            }
                            j12 = aVar.f34725n;
                            j11 = 0;
                        }
                    }
                    long j13 = j12;
                    int iM31120f = sentryFrameMetrics.m31120f();
                    long jM31030f = this.f34714c.m31030f();
                    if (jM31030f != -1) {
                        iM31120f = iM31120f + m31145g(sentryFrameMetrics, j13, jM31148k2, jM31030f) + m31146i(sentryFrameMetrics, j13, j10);
                    }
                    double dM31119e = (sentryFrameMetrics.m31119e() + sentryFrameMetrics.m31117c()) / 1.0E9d;
                    iSpan.mo30108c("frames.total", Integer.valueOf(iM31120f));
                    iSpan.mo30108c("frames.slow", Integer.valueOf(sentryFrameMetrics.m31118d()));
                    iSpan.mo30108c("frames.frozen", Integer.valueOf(sentryFrameMetrics.m31116b()));
                    iSpan.mo30108c("frames.delay", Double.valueOf(dM31119e));
                    if (iSpan instanceof ITransaction) {
                        iSpan.mo30133t("frames_total", Integer.valueOf(iM31120f));
                        iSpan.mo30133t("frames_slow", Integer.valueOf(sentryFrameMetrics.m31118d()));
                        iSpan.mo30133t("frames_frozen", Integer.valueOf(sentryFrameMetrics.m31116b()));
                        iSpan.mo30133t("frames_delay", Double.valueOf(dM31119e));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
