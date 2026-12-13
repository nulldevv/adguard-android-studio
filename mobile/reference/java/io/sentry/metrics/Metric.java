package io.sentry.metrics;

import io.sentry.MeasurementUnit;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.metrics.e, reason: use source file name */
/* JADX INFO: compiled from: Metric.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Metric {

    /* JADX INFO: renamed from: a */
    public final MetricType2 f35402a;

    /* JADX INFO: renamed from: b */
    public final String f35403b;

    /* JADX INFO: renamed from: c */
    public final MeasurementUnit f35404c;

    /* JADX INFO: renamed from: d */
    public final Map<String, String> f35405d;

    /* JADX INFO: renamed from: a */
    public String m31865a() {
        return this.f35403b;
    }

    /* JADX INFO: renamed from: b */
    public Map<String, String> m31866b() {
        return this.f35405d;
    }

    /* JADX INFO: renamed from: c */
    public MetricType2 m31867c() {
        return this.f35402a;
    }

    /* JADX INFO: renamed from: d */
    public MeasurementUnit m31868d() {
        return this.f35404c;
    }

    /* JADX INFO: renamed from: e */
    public abstract int mo31857e();

    /* JADX INFO: renamed from: f */
    public abstract Iterable<?> mo31858f();
}
