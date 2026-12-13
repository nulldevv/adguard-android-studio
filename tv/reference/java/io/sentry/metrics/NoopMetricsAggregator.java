package io.sentry.metrics;

import io.sentry.IMetricsAggregator;

/* JADX INFO: renamed from: io.sentry.metrics.i, reason: use source file name */
/* JADX INFO: compiled from: NoopMetricsAggregator.java */
/* JADX INFO: loaded from: classes2.dex */
public final class NoopMetricsAggregator implements IMetricsAggregator, MetricsApi.a {

    /* JADX INFO: renamed from: e */
    public static final NoopMetricsAggregator f15559e = new NoopMetricsAggregator();

    /* JADX INFO: renamed from: f */
    public static NoopMetricsAggregator m17697f() {
        return f15559e;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
