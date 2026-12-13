package io.sentry;

import io.sentry.metrics.EncodedMetrics;
import io.sentry.metrics.IMetricsClient;
import io.sentry.metrics.Metric;
import io.sentry.metrics.MetricsHelper;
import java.io.Closeable;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: io.sentry.w0, reason: use source file name */
/* JADX INFO: compiled from: MetricsAggregator.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MetricsAggregator implements IMetricsAggregator, Runnable, Closeable {

    /* JADX INFO: renamed from: q */
    public static final Charset f16078q = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: e */
    public final ILogger f16079e;

    /* JADX INFO: renamed from: i */
    public final IMetricsClient f16080i;

    /* JADX INFO: renamed from: j */
    public final SentryDateProvider f16081j;

    /* JADX INFO: renamed from: k */
    public volatile ISentryExecutorService f16082k;

    /* JADX INFO: renamed from: l */
    public volatile boolean f16083l;

    /* JADX INFO: renamed from: m */
    public volatile boolean f16084m;

    /* JADX INFO: renamed from: n */
    public final NavigableMap<Long, Map<String, Metric>> f16085n;

    /* JADX INFO: renamed from: o */
    public final AtomicInteger f16086o;

    /* JADX INFO: renamed from: p */
    public final int f16087p;

    /* JADX WARN: Illegal instructions before constructor call */
    public MetricsAggregator(SentryOptions sentryOptions, IMetricsClient iMetricsClient) {
        ILogger logger = sentryOptions.getLogger();
        SentryDateProvider dateProvider = sentryOptions.getDateProvider();
        sentryOptions.getBeforeEmitMetricCallback();
        this(iMetricsClient, logger, dateProvider, 100000, null, NoOpSentryExecutorService.m15974e());
    }

    /* JADX INFO: renamed from: i */
    public static int m18683i(Map<String, Metric> map) {
        Iterator<Metric> it = map.values().iterator();
        int iMo17677e = 0;
        while (it.hasNext()) {
            iMo17677e += it.next().mo17677e();
        }
        return iMo17677e;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            this.f16083l = true;
            this.f16082k.mo15977a(0L);
        }
        m18684f(true);
    }

    /* JADX INFO: renamed from: f */
    public void m18684f(boolean z9) {
        if (!z9 && m18686o()) {
            this.f16079e.mo15857c(SentryLevel.INFO, "Metrics: total weight exceeded, flushing all buckets", new Object[0]);
            z9 = true;
        }
        this.f16084m = false;
        Set<Long> setM18685m = m18685m(z9);
        if (setM18685m.isEmpty()) {
            this.f16079e.mo15857c(SentryLevel.DEBUG, "Metrics: nothing to flush", new Object[0]);
            return;
        }
        this.f16079e.mo15857c(SentryLevel.DEBUG, "Metrics: flushing " + setM18685m.size() + " buckets", new Object[0]);
        HashMap map = new HashMap();
        int size = 0;
        for (Long l9 : setM18685m) {
            l9.longValue();
            Map<String, Metric> mapRemove = this.f16085n.remove(l9);
            if (mapRemove != null) {
                synchronized (mapRemove) {
                    this.f16086o.addAndGet(-m18683i(mapRemove));
                    size += mapRemove.size();
                    map.put(l9, mapRemove);
                }
            }
        }
        if (size == 0) {
            this.f16079e.mo15857c(SentryLevel.DEBUG, "Metrics: only empty buckets found", new Object[0]);
        } else {
            this.f16079e.mo15857c(SentryLevel.DEBUG, "Metrics: capturing metrics", new Object[0]);
            this.f16080i.mo17683f(new EncodedMetrics(map));
        }
    }

    /* JADX INFO: renamed from: m */
    public final Set<Long> m18685m(boolean z9) {
        if (z9) {
            return this.f16085n.keySet();
        }
        return this.f16085n.headMap(Long.valueOf(MetricsHelper.m17691c(MetricsHelper.m17690b(m18687u()))), true).keySet();
    }

    /* JADX INFO: renamed from: o */
    public final boolean m18686o() {
        return this.f16085n.size() + this.f16086o.get() >= this.f16087p;
    }

    @Override // java.lang.Runnable
    public void run() {
        m18684f(false);
        synchronized (this) {
            try {
                if (!this.f16083l && !this.f16085n.isEmpty()) {
                    this.f16082k.mo15978b(this, 5000L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final long m18687u() {
        return TimeUnit.NANOSECONDS.toMillis(this.f16081j.now().mo17505j());
    }

    public MetricsAggregator(IMetricsClient iMetricsClient, ILogger iLogger, SentryDateProvider sentryDateProvider, int i9, SentryOptions.b bVar, ISentryExecutorService iSentryExecutorService) {
        this.f16083l = false;
        this.f16084m = false;
        this.f16085n = new ConcurrentSkipListMap();
        this.f16086o = new AtomicInteger();
        this.f16080i = iMetricsClient;
        this.f16079e = iLogger;
        this.f16081j = sentryDateProvider;
        this.f16087p = i9;
        this.f16082k = iSentryExecutorService;
    }
}
