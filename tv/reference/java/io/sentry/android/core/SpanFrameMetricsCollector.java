package io.sentry.android.core;

import io.sentry.DateUtils;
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
/* JADX INFO: loaded from: classes2.dex */
public class SpanFrameMetricsCollector implements IPerformanceContinuousCollector, SentryFrameMetricsCollector.b {

    /* JADX INFO: renamed from: h */
    public static final long f14858h = TimeUnit.SECONDS.toNanos(1);

    /* JADX INFO: renamed from: i */
    public static final SentryNanotimeDate f14859i = new SentryNanotimeDate(new Date(0), 0);

    /* JADX INFO: renamed from: a */
    public final boolean f14860a;

    /* JADX INFO: renamed from: c */
    public final SentryFrameMetricsCollector f14862c;

    /* JADX INFO: renamed from: d */
    public volatile String f14863d;

    /* JADX INFO: renamed from: b */
    public final Object f14861b = new Object();

    /* JADX INFO: renamed from: e */
    public final SortedSet<ISpan> f14864e = new TreeSet(new Comparator() { // from class: io.sentry.android.core.y0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return SpanFrameMetricsCollector.m16968j((ISpan) obj, (ISpan) obj2);
        }
    });

    /* JADX INFO: renamed from: f */
    public final ConcurrentSkipListSet<a> f14865f = new ConcurrentSkipListSet<>();

    /* JADX INFO: renamed from: g */
    public long f14866g = 16666666;

    /* JADX INFO: renamed from: io.sentry.android.core.z0$a */
    /* JADX INFO: compiled from: SpanFrameMetricsCollector.java */
    public static class a implements Comparable<a> {

        /* JADX INFO: renamed from: e */
        public final long f14867e;

        /* JADX INFO: renamed from: i */
        public final long f14868i;

        /* JADX INFO: renamed from: j */
        public final long f14869j;

        /* JADX INFO: renamed from: k */
        public final long f14870k;

        /* JADX INFO: renamed from: l */
        public final boolean f14871l;

        /* JADX INFO: renamed from: m */
        public final boolean f14872m;

        /* JADX INFO: renamed from: n */
        public final long f14873n;

        public a(long j9) {
            this(j9, j9, 0L, 0L, false, false, 0L);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return Long.compare(this.f14868i, aVar.f14868i);
        }

        public a(long j9, long j10, long j11, long j12, boolean z9, boolean z10, long j13) {
            this.f14867e = j9;
            this.f14868i = j10;
            this.f14869j = j11;
            this.f14870k = j12;
            this.f14871l = z9;
            this.f14872m = z10;
            this.f14873n = j13;
        }
    }

    public SpanFrameMetricsCollector(SentryAndroidOptions sentryAndroidOptions, SentryFrameMetricsCollector sentryFrameMetricsCollector) {
        this.f14862c = sentryFrameMetricsCollector;
        this.f14860a = sentryAndroidOptions.isEnablePerformanceV2() && sentryAndroidOptions.isEnableFramesTracking();
    }

    /* JADX INFO: renamed from: g */
    public static int m16966g(SentryFrameMetrics sentryFrameMetrics, long j9, long j10, long j11) {
        long jMax = Math.max(0L, j10 - j11);
        if (!SentryFrameMetricsCollector.m16847h(jMax, j9)) {
            return 0;
        }
        sentryFrameMetrics.m16936a(jMax, Math.max(0L, jMax - j9), true, SentryFrameMetricsCollector.m16846g(jMax));
        return 1;
    }

    /* JADX INFO: renamed from: i */
    public static int m16967i(SentryFrameMetrics sentryFrameMetrics, long j9, long j10) {
        long jM16942g = j10 - sentryFrameMetrics.m16942g();
        if (jM16942g > 0) {
            return (int) Math.ceil(jM16942g / j9);
        }
        return 0;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ int m16968j(ISpan iSpan, ISpan iSpan2) {
        int iCompareTo = iSpan.mo15957x().compareTo(iSpan2.mo15957x());
        return iCompareTo != 0 ? iCompareTo : iSpan.mo15950q().m16083h().toString().compareTo(iSpan2.mo15950q().m16083h().toString());
    }

    /* JADX INFO: renamed from: k */
    public static long m16969k(SentryDate sentryDate) {
        if (sentryDate instanceof SentryNanotimeDate) {
            return sentryDate.mo17650e(f14859i);
        }
        return System.nanoTime() - (DateUtils.m17636h(System.currentTimeMillis()) - sentryDate.mo17505j());
    }

    @Override // io.sentry.IPerformanceContinuousCollector
    /* JADX INFO: renamed from: a */
    public void mo16192a(ISpan iSpan) {
        if (!this.f14860a || (iSpan instanceof NoOpSpan) || (iSpan instanceof NoOpTransaction)) {
            return;
        }
        synchronized (this.f14861b) {
            try {
                if (this.f14864e.contains(iSpan)) {
                    m16970h(iSpan);
                    synchronized (this.f14861b) {
                        try {
                            if (this.f14864e.isEmpty()) {
                                clear();
                            } else {
                                this.f14865f.headSet(new a(m16969k(this.f14864e.first().mo15957x()))).clear();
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
    public void mo16193b(ISpan iSpan) {
        if (!this.f14860a || (iSpan instanceof NoOpSpan) || (iSpan instanceof NoOpTransaction)) {
            return;
        }
        synchronized (this.f14861b) {
            try {
                this.f14864e.add(iSpan);
                if (this.f14863d == null) {
                    this.f14863d = this.f14862c.m16855m(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.sentry.IPerformanceContinuousCollector
    public void clear() {
        synchronized (this.f14861b) {
            try {
                if (this.f14863d != null) {
                    this.f14862c.m16856n(this.f14863d);
                    this.f14863d = null;
                }
                this.f14865f.clear();
                this.f14864e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.sentry.android.core.internal.util.SentryFrameMetricsCollector.b
    /* JADX INFO: renamed from: d */
    public void mo16528d(long j9, long j10, long j11, long j12, boolean z9, boolean z10, float f9) {
        if (this.f14865f.size() > 3600) {
            return;
        }
        long j13 = (long) (f14858h / ((double) f9));
        this.f14866g = j13;
        if (z9 || z10) {
            this.f14865f.add(new a(j9, j10, j11, j12, z9, z10, j13));
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m16970h(ISpan iSpan) {
        synchronized (this.f14861b) {
            try {
                if (this.f14864e.remove(iSpan)) {
                    SentryDate sentryDateMo15952s = iSpan.mo15952s();
                    if (sentryDateMo15952s == null) {
                        return;
                    }
                    long jM16969k = m16969k(iSpan.mo15957x());
                    long jM16969k2 = m16969k(sentryDateMo15952s);
                    long j9 = jM16969k2 - jM16969k;
                    long j10 = 0;
                    if (j9 <= 0) {
                        return;
                    }
                    SentryFrameMetrics sentryFrameMetrics = new SentryFrameMetrics();
                    long j11 = this.f14866g;
                    if (!this.f14865f.isEmpty()) {
                        for (a aVar : this.f14865f.tailSet(new a(jM16969k))) {
                            if (aVar.f14867e > jM16969k2) {
                                break;
                            }
                            if (aVar.f14867e >= jM16969k && aVar.f14868i <= jM16969k2) {
                                sentryFrameMetrics.m16936a(aVar.f14869j, aVar.f14870k, aVar.f14871l, aVar.f14872m);
                            } else if ((jM16969k > aVar.f14867e && jM16969k < aVar.f14868i) || (jM16969k2 > aVar.f14867e && jM16969k2 < aVar.f14868i)) {
                                long jMin = Math.min(aVar.f14870k - Math.max(j10, Math.max(j10, jM16969k - aVar.f14867e) - aVar.f14873n), j9);
                                long jMin2 = Math.min(jM16969k2, aVar.f14868i) - Math.max(jM16969k, aVar.f14867e);
                                sentryFrameMetrics.m16936a(jMin2, jMin, SentryFrameMetricsCollector.m16847h(jMin2, aVar.f14873n), SentryFrameMetricsCollector.m16846g(jMin2));
                            }
                            j11 = aVar.f14873n;
                            j10 = 0;
                        }
                    }
                    long j12 = j11;
                    int iM16941f = sentryFrameMetrics.m16941f();
                    long jM16851f = this.f14862c.m16851f();
                    if (jM16851f != -1) {
                        iM16941f = iM16941f + m16966g(sentryFrameMetrics, j12, jM16969k2, jM16851f) + m16967i(sentryFrameMetrics, j12, j9);
                    }
                    double dM16940e = (sentryFrameMetrics.m16940e() + sentryFrameMetrics.m16938c()) / 1.0E9d;
                    iSpan.mo15928c("frames.total", Integer.valueOf(iM16941f));
                    iSpan.mo15928c("frames.slow", Integer.valueOf(sentryFrameMetrics.m16939d()));
                    iSpan.mo15928c("frames.frozen", Integer.valueOf(sentryFrameMetrics.m16937b()));
                    iSpan.mo15928c("frames.delay", Double.valueOf(dM16940e));
                    if (iSpan instanceof ITransaction) {
                        iSpan.mo15953t("frames_total", Integer.valueOf(iM16941f));
                        iSpan.mo15953t("frames_slow", Integer.valueOf(sentryFrameMetrics.m16939d()));
                        iSpan.mo15953t("frames_frozen", Integer.valueOf(sentryFrameMetrics.m16937b()));
                        iSpan.mo15953t("frames_delay", Double.valueOf(dM16940e));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
