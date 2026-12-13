package io.sentry.metrics;

import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.metrics.a, reason: use source file name */
/* JADX INFO: compiled from: EncodedMetrics.java */
/* JADX INFO: loaded from: classes2.dex */
public final class EncodedMetrics {

    /* JADX INFO: renamed from: b */
    public static final Charset f15542b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public final Map<Long, Map<String, Metric>> f15543a;

    public EncodedMetrics(Map<Long, Map<String, Metric>> map) {
        this.f15543a = map;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m17676a() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<Long, Map<String, Metric>> entry : this.f15543a.entrySet()) {
            MetricsHelper.m17689a(entry.getKey().longValue(), entry.getValue().values(), sb);
        }
        return sb.toString().getBytes(f15542b);
    }
}
