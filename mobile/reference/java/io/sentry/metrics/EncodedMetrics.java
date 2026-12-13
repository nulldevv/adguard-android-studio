package io.sentry.metrics;

import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.metrics.a, reason: use source file name */
/* JADX INFO: compiled from: EncodedMetrics.java */
/* JADX INFO: loaded from: classes3.dex */
public final class EncodedMetrics {

    /* JADX INFO: renamed from: b */
    public static final Charset f35394b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public final Map<Long, Map<String, Metric>> f35395a;

    public EncodedMetrics(Map<Long, Map<String, Metric>> map) {
        this.f35395a = map;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m31856a() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<Long, Map<String, Metric>> entry : this.f35395a.entrySet()) {
            MetricsHelper.m31869a(entry.getKey().longValue(), entry.getValue().values(), sb);
        }
        return sb.toString().getBytes(f35394b);
    }
}
