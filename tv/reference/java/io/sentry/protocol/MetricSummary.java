package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.util.CollectionUtils;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.k, reason: use source file name */
/* JADX INFO: compiled from: MetricSummary.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MetricSummary implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public double f15697e;

    /* JADX INFO: renamed from: i */
    public double f15698i;

    /* JADX INFO: renamed from: j */
    public double f15699j;

    /* JADX INFO: renamed from: k */
    public int f15700k;

    /* JADX INFO: renamed from: l */
    public Map<String, String> f15701l;

    /* JADX INFO: renamed from: m */
    public Map<String, Object> f15702m;

    /* JADX INFO: renamed from: io.sentry.protocol.k$a */
    /* JADX INFO: compiled from: MetricSummary.java */
    public static final class a implements JsonDeserializer2<MetricSummary> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MetricSummary mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            MetricSummary metricSummary = new MetricSummary();
            objectReader2.mo16110l();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "max":
                        metricSummary.m17932c(objectReader2.mo16099O());
                        break;
                    case "min":
                        metricSummary.m17933d(objectReader2.mo16099O());
                        break;
                    case "sum":
                        metricSummary.m17934e(objectReader2.mo16099O());
                        break;
                    case "tags":
                        metricSummary.f15701l = CollectionUtils.m18526d((Map) objectReader2.mo16115w0());
                        break;
                    case "count":
                        metricSummary.m17931b(objectReader2.mo16106e0());
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        break;
                }
            }
            metricSummary.m17935f(concurrentHashMap);
            objectReader2.mo16109j();
            return metricSummary;
        }
    }

    public MetricSummary() {
    }

    /* JADX INFO: renamed from: b */
    public void m17931b(int i9) {
        this.f15700k = i9;
    }

    /* JADX INFO: renamed from: c */
    public void m17932c(double d9) {
        this.f15698i = d9;
    }

    /* JADX INFO: renamed from: d */
    public void m17933d(double d9) {
        this.f15697e = d9;
    }

    /* JADX INFO: renamed from: e */
    public void m17934e(double d9) {
        this.f15699j = d9;
    }

    /* JADX INFO: renamed from: f */
    public void m17935f(Map<String, Object> map) {
        this.f15702m = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n("min").mo16121b(this.f15697e);
        objectWriter2.mo16133n("max").mo16121b(this.f15698i);
        objectWriter2.mo16133n("sum").mo16121b(this.f15699j);
        objectWriter2.mo16133n("count").mo16120a(this.f15700k);
        if (this.f15701l != null) {
            objectWriter2.mo16133n("tags");
            objectWriter2.mo16126g(iLogger, this.f15701l);
        }
        objectWriter2.mo16129j();
    }

    public MetricSummary(double d9, double d10, double d11, int i9, Map<String, String> map) {
        this.f15701l = map;
        this.f15697e = d9;
        this.f15698i = d10;
        this.f15700k = i9;
        this.f15699j = d11;
        this.f15702m = null;
    }
}
