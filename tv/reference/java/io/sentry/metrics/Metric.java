package io.sentry.metrics;

import io.sentry.MeasurementUnit;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.metrics.e, reason: use source file name */
/* JADX INFO: compiled from: Metric.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Metric {

    /* JADX INFO: renamed from: a */
    public final MetricType2 f15550a;

    /* JADX INFO: renamed from: b */
    public final String f15551b;

    /* JADX INFO: renamed from: c */
    public final MeasurementUnit f15552c;

    /* JADX INFO: renamed from: d */
    public final Map<String, String> f15553d;

    /* JADX INFO: renamed from: a */
    public String m17685a() {
        return this.f15551b;
    }

    /* JADX INFO: renamed from: b */
    public Map<String, String> m17686b() {
        return this.f15553d;
    }

    /* JADX INFO: renamed from: c */
    public MetricType2 m17687c() {
        return this.f15550a;
    }

    /* JADX INFO: renamed from: d */
    public MeasurementUnit m17688d() {
        return this.f15552c;
    }

    /* JADX INFO: renamed from: e */
    public abstract int mo17677e();

    /* JADX INFO: renamed from: f */
    public abstract Iterable<?> mo17678f();
}
