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
/* JADX INFO: loaded from: classes3.dex */
public final class MetricSummary implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public double f35549e;

    /* JADX INFO: renamed from: i */
    public double f35550i;

    /* JADX INFO: renamed from: j */
    public double f35551j;

    /* JADX INFO: renamed from: k */
    public int f35552k;

    /* JADX INFO: renamed from: l */
    public Map<String, String> f35553l;

    /* JADX INFO: renamed from: m */
    public Map<String, Object> f35554m;

    /* JADX INFO: renamed from: io.sentry.protocol.k$a */
    /* JADX INFO: compiled from: MetricSummary.java */
    public static final class a implements JsonDeserializer2<MetricSummary> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MetricSummary mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            MetricSummary metricSummary = new MetricSummary();
            objectReader2.mo30292m();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "max":
                        metricSummary.m32112c(objectReader2.mo30281O());
                        break;
                    case "min":
                        metricSummary.m32113d(objectReader2.mo30281O());
                        break;
                    case "sum":
                        metricSummary.m32114e(objectReader2.mo30281O());
                        break;
                    case "tags":
                        metricSummary.f35553l = CollectionUtils.m32706d((Map) objectReader2.mo30297y0());
                        break;
                    case "count":
                        metricSummary.m32111b(objectReader2.mo30288e0());
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        break;
                }
            }
            metricSummary.m32115f(concurrentHashMap);
            objectReader2.mo30291k();
            return metricSummary;
        }
    }

    public MetricSummary() {
    }

    /* JADX INFO: renamed from: b */
    public void m32111b(int i10) {
        this.f35552k = i10;
    }

    /* JADX INFO: renamed from: c */
    public void m32112c(double d10) {
        this.f35550i = d10;
    }

    /* JADX INFO: renamed from: d */
    public void m32113d(double d10) {
        this.f35549e = d10;
    }

    /* JADX INFO: renamed from: e */
    public void m32114e(double d10) {
        this.f35551j = d10;
    }

    /* JADX INFO: renamed from: f */
    public void m32115f(Map<String, Object> map) {
        this.f35554m = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n("min").mo30301b(this.f35549e);
        objectWriter2.mo30313n("max").mo30301b(this.f35550i);
        objectWriter2.mo30313n("sum").mo30301b(this.f35551j);
        objectWriter2.mo30313n("count").mo30300a(this.f35552k);
        if (this.f35553l != null) {
            objectWriter2.mo30313n("tags");
            objectWriter2.mo30306g(iLogger, this.f35553l);
        }
        objectWriter2.mo30310k();
    }

    public MetricSummary(double d10, double d11, double d12, int i10, Map<String, String> map) {
        this.f35553l = map;
        this.f35549e = d10;
        this.f35550i = d11;
        this.f35552k = i10;
        this.f35551j = d12;
        this.f35554m = null;
    }
}
