package io.sentry.metrics;

import io.sentry.protocol.MetricSummary;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: io.sentry.metrics.d, reason: use source file name */
/* JADX INFO: compiled from: LocalMetricsAggregator.java */
/* JADX INFO: loaded from: classes2.dex */
public final class LocalMetricsAggregator {

    /* JADX INFO: renamed from: a */
    public final Map<String, Map<String, GaugeMetric>> f15549a = new HashMap();

    /* JADX INFO: renamed from: a */
    public Map<String, List<MetricSummary>> m17684a() {
        HashMap map = new HashMap();
        synchronized (this.f15549a) {
            try {
                for (Map.Entry<String, Map<String, GaugeMetric>> entry : this.f15549a.entrySet()) {
                    String key = entry.getKey();
                    Objects.requireNonNull(key);
                    ArrayList arrayList = new ArrayList();
                    for (GaugeMetric gaugeMetric : entry.getValue().values()) {
                        arrayList.add(new MetricSummary(gaugeMetric.m17681i(), gaugeMetric.m17680h(), gaugeMetric.m17682j(), gaugeMetric.m17679g(), gaugeMetric.m17686b()));
                    }
                    map.put(key, arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return map;
    }
}
