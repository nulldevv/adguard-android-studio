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
/* JADX INFO: loaded from: classes3.dex */
public final class MetricsAggregator implements IMetricsAggregator, Runnable, Closeable {

    /* JADX INFO: renamed from: q */
    public static final Charset f35930q = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: e */
    public final ILogger f35931e;

    /* JADX INFO: renamed from: i */
    public final IMetricsClient f35932i;

    /* JADX INFO: renamed from: j */
    public final SentryDateProvider f35933j;

    /* JADX INFO: renamed from: k */
    public volatile ISentryExecutorService f35934k;

    /* JADX INFO: renamed from: l */
    public volatile boolean f35935l;

    /* JADX INFO: renamed from: m */
    public volatile boolean f35936m;

    /* JADX INFO: renamed from: n */
    public final NavigableMap<Long, Map<String, Metric>> f35937n;

    /* JADX INFO: renamed from: o */
    public final AtomicInteger f35938o;

    /* JADX INFO: renamed from: p */
    public final int f35939p;

    /* JADX WARN: Illegal instructions before constructor call */
    public MetricsAggregator(SentryOptions sentryOptions, IMetricsClient iMetricsClient) {
        ILogger logger = sentryOptions.getLogger();
        SentryDateProvider dateProvider = sentryOptions.getDateProvider();
        sentryOptions.getBeforeEmitMetricCallback();
        this(iMetricsClient, logger, dateProvider, 100000, null, NoOpSentryExecutorService.m30154e());
    }

    /* JADX INFO: renamed from: i */
    public static int m32863i(Map<String, Metric> map) {
        Iterator<Metric> it = map.values().iterator();
        int iMo31857e = 0;
        while (it.hasNext()) {
            iMo31857e += it.next().mo31857e();
        }
        return iMo31857e;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            this.f35935l = true;
            this.f35934k.mo30157a(0L);
        }
        m32864f(true);
    }

    /* JADX INFO: renamed from: f */
    public void m32864f(boolean z9) {
        if (!z9 && m32866p()) {
            this.f35931e.mo30037c(SentryLevel.INFO, "Metrics: total weight exceeded, flushing all buckets", new Object[0]);
            z9 = true;
        }
        this.f35936m = false;
        Set<Long> setM32865n = m32865n(z9);
        if (setM32865n.isEmpty()) {
            this.f35931e.mo30037c(SentryLevel.DEBUG, "Metrics: nothing to flush", new Object[0]);
            return;
        }
        this.f35931e.mo30037c(SentryLevel.DEBUG, "Metrics: flushing " + setM32865n.size() + " buckets", new Object[0]);
        HashMap map = new HashMap();
        int size = 0;
        for (Long l10 : setM32865n) {
            l10.longValue();
            Map<String, Metric> mapRemove = this.f35937n.remove(l10);
            if (mapRemove != null) {
                synchronized (mapRemove) {
                    this.f35938o.addAndGet(-m32863i(mapRemove));
                    size += mapRemove.size();
                    map.put(l10, mapRemove);
                }
            }
        }
        if (size == 0) {
            this.f35931e.mo30037c(SentryLevel.DEBUG, "Metrics: only empty buckets found", new Object[0]);
        } else {
            this.f35931e.mo30037c(SentryLevel.DEBUG, "Metrics: capturing metrics", new Object[0]);
            this.f35932i.mo31863f(new EncodedMetrics(map));
        }
    }

    /* JADX INFO: renamed from: n */
    public final Set<Long> m32865n(boolean z9) {
        if (z9) {
            return this.f35937n.keySet();
        }
        return this.f35937n.headMap(Long.valueOf(MetricsHelper.m31871c(MetricsHelper.m31870b(m32867v()))), true).keySet();
    }

    /* JADX INFO: renamed from: p */
    public final boolean m32866p() {
        return this.f35937n.size() + this.f35938o.get() >= this.f35939p;
    }

    @Override // java.lang.Runnable
    public void run() {
        m32864f(false);
        synchronized (this) {
            try {
                if (!this.f35935l && !this.f35937n.isEmpty()) {
                    this.f35934k.mo30158b(this, 5000L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final long m32867v() {
        return TimeUnit.NANOSECONDS.toMillis(this.f35933j.now().mo31685j());
    }

    public MetricsAggregator(IMetricsClient iMetricsClient, ILogger iLogger, SentryDateProvider sentryDateProvider, int i10, SentryOptions.b bVar, ISentryExecutorService iSentryExecutorService) {
        this.f35935l = false;
        this.f35936m = false;
        this.f35937n = new ConcurrentSkipListMap();
        this.f35938o = new AtomicInteger();
        this.f35932i = iMetricsClient;
        this.f35931e = iLogger;
        this.f35933j = sentryDateProvider;
        this.f35939p = i10;
        this.f35934k = iSentryExecutorService;
    }
}
