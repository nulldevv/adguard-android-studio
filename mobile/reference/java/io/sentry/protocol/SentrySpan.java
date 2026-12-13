package io.sentry.protocol;

import androidx.core.app.NotificationCompat;
import io.sentry.DateUtils2;
import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.SentryLevel;
import io.sentry.Span2;
import io.sentry.SpanId;
import io.sentry.SpanStatus;
import io.sentry.metrics.LocalMetricsAggregator;
import io.sentry.util.CollectionUtils;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.u, reason: use source file name */
/* JADX INFO: compiled from: SentrySpan.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentrySpan implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final Double f35606e;

    /* JADX INFO: renamed from: i */
    public final Double f35607i;

    /* JADX INFO: renamed from: j */
    public final SentryId f35608j;

    /* JADX INFO: renamed from: k */
    public final SpanId f35609k;

    /* JADX INFO: renamed from: l */
    public final SpanId f35610l;

    /* JADX INFO: renamed from: m */
    public final String f35611m;

    /* JADX INFO: renamed from: n */
    public final String f35612n;

    /* JADX INFO: renamed from: o */
    public final SpanStatus f35613o;

    /* JADX INFO: renamed from: p */
    public final String f35614p;

    /* JADX INFO: renamed from: q */
    public final Map<String, String> f35615q;

    /* JADX INFO: renamed from: r */
    public Map<String, Object> f35616r;

    /* JADX INFO: renamed from: s */
    public final Map<String, MeasurementValue> f35617s;

    /* JADX INFO: renamed from: t */
    public final Map<String, List<MetricSummary>> f35618t;

    /* JADX INFO: renamed from: u */
    public Map<String, Object> f35619u;

    /* JADX INFO: renamed from: io.sentry.protocol.u$a */
    /* JADX INFO: compiled from: SentrySpan.java */
    public static final class a implements JsonDeserializer2<SentrySpan> {
        /* JADX INFO: renamed from: c */
        private Exception m32211c(String str, ILogger iLogger) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            iLogger.mo30036b(SentryLevel.ERROR, str2, illegalStateException);
            return illegalStateException;
        }

        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentrySpan mo30073a(ObjectReader2 objectReader2, ILogger iLogger) throws Exception {
            objectReader2.mo30292m();
            Map map = null;
            Double dValueOf = null;
            Double dValueOf2 = null;
            SentryId sentryIdMo30073a = null;
            SpanId spanIdMo30073a = null;
            SpanId spanId = null;
            String strMo30282P = null;
            String strMo30282P2 = null;
            SpanStatus spanStatus = null;
            String strMo30282P3 = null;
            Map mapMo30283S = null;
            ConcurrentHashMap concurrentHashMap = null;
            Map mapMo30275B = null;
            Map map2 = null;
            while (true) {
                String str = strMo30282P3;
                SpanStatus spanStatus2 = spanStatus;
                String str2 = strMo30282P2;
                SpanId spanId2 = spanId;
                if (objectReader2.peek() != JsonToken2.NAME) {
                    if (dValueOf == null) {
                        throw m32211c("start_timestamp", iLogger);
                    }
                    if (sentryIdMo30073a == null) {
                        throw m32211c("trace_id", iLogger);
                    }
                    if (spanIdMo30073a == null) {
                        throw m32211c("span_id", iLogger);
                    }
                    if (strMo30282P == null) {
                        throw m32211c("op", iLogger);
                    }
                    Map map3 = map == null ? new HashMap() : map;
                    Map map4 = mapMo30283S == null ? new HashMap() : mapMo30283S;
                    SentrySpan sentrySpan = new SentrySpan(dValueOf, dValueOf2, sentryIdMo30073a, spanIdMo30073a, spanId2, strMo30282P, str2, spanStatus2, str, map3, map4, mapMo30275B, map2);
                    sentrySpan.m32210i(concurrentHashMap);
                    objectReader2.mo30291k();
                    return sentrySpan;
                }
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "span_id":
                        spanIdMo30073a = new SpanId.a().mo30073a(objectReader2, iLogger);
                        strMo30282P3 = str;
                        spanStatus = spanStatus2;
                        strMo30282P2 = str2;
                        spanId = spanId2;
                        break;
                    case "parent_span_id":
                        spanId = (SpanId) objectReader2.mo30294q0(iLogger, new SpanId.a());
                        strMo30282P3 = str;
                        spanStatus = spanStatus2;
                        strMo30282P2 = str2;
                        break;
                    case "description":
                        strMo30282P2 = objectReader2.mo30282P();
                        strMo30282P3 = str;
                        spanStatus = spanStatus2;
                        spanId = spanId2;
                        break;
                    case "start_timestamp":
                        try {
                            dValueOf = objectReader2.mo30285Y();
                            break;
                        } catch (NumberFormatException unused) {
                            Date dateMo30287d0 = objectReader2.mo30287d0(iLogger);
                            dValueOf = dateMo30287d0 != null ? Double.valueOf(DateUtils2.m31810b(dateMo30287d0)) : null;
                        }
                        strMo30282P3 = str;
                        spanStatus = spanStatus2;
                        strMo30282P2 = str2;
                        spanId = spanId2;
                        break;
                    case "origin":
                        strMo30282P3 = objectReader2.mo30282P();
                        spanStatus = spanStatus2;
                        strMo30282P2 = str2;
                        spanId = spanId2;
                        break;
                    case "status":
                        spanStatus = (SpanStatus) objectReader2.mo30294q0(iLogger, new SpanStatus.a());
                        strMo30282P3 = str;
                        strMo30282P2 = str2;
                        spanId = spanId2;
                        break;
                    case "_metrics_summary":
                        mapMo30275B = objectReader2.mo30275B(iLogger, new MetricSummary.a());
                        strMo30282P3 = str;
                        spanStatus = spanStatus2;
                        strMo30282P2 = str2;
                        spanId = spanId2;
                        break;
                    case "measurements":
                        mapMo30283S = objectReader2.mo30283S(iLogger, new MeasurementValue.a());
                        strMo30282P3 = str;
                        spanStatus = spanStatus2;
                        strMo30282P2 = str2;
                        spanId = spanId2;
                        break;
                    case "op":
                        strMo30282P = objectReader2.mo30282P();
                        strMo30282P3 = str;
                        spanStatus = spanStatus2;
                        strMo30282P2 = str2;
                        spanId = spanId2;
                        break;
                    case "data":
                        map2 = (Map) objectReader2.mo30297y0();
                        strMo30282P3 = str;
                        spanStatus = spanStatus2;
                        strMo30282P2 = str2;
                        spanId = spanId2;
                        break;
                    case "tags":
                        map = (Map) objectReader2.mo30297y0();
                        strMo30282P3 = str;
                        spanStatus = spanStatus2;
                        strMo30282P2 = str2;
                        spanId = spanId2;
                        break;
                    case "timestamp":
                        try {
                            dValueOf2 = objectReader2.mo30285Y();
                            break;
                        } catch (NumberFormatException unused2) {
                            Date dateMo30287d1 = objectReader2.mo30287d0(iLogger);
                            dValueOf2 = dateMo30287d1 != null ? Double.valueOf(DateUtils2.m31810b(dateMo30287d1)) : null;
                        }
                        strMo30282P3 = str;
                        spanStatus = spanStatus2;
                        strMo30282P2 = str2;
                        spanId = spanId2;
                        break;
                    case "trace_id":
                        sentryIdMo30073a = new SentryId.a().mo30073a(objectReader2, iLogger);
                        strMo30282P3 = str;
                        spanStatus = spanStatus2;
                        strMo30282P2 = str2;
                        spanId = spanId2;
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        strMo30282P3 = str;
                        spanStatus = spanStatus2;
                        strMo30282P2 = str2;
                        spanId = spanId2;
                        break;
                }
            }
        }
    }

    public SentrySpan(Span2 span2) {
        this(span2, span2.m30248z());
    }

    /* JADX INFO: renamed from: a */
    public final BigDecimal m32202a(Double d10) {
        return BigDecimal.valueOf(d10.doubleValue()).setScale(6, RoundingMode.DOWN);
    }

    /* JADX INFO: renamed from: b */
    public Map<String, Object> m32203b() {
        return this.f35616r;
    }

    /* JADX INFO: renamed from: c */
    public Map<String, MeasurementValue> m32204c() {
        return this.f35617s;
    }

    /* JADX INFO: renamed from: d */
    public String m32205d() {
        return this.f35611m;
    }

    /* JADX INFO: renamed from: e */
    public SpanId m32206e() {
        return this.f35609k;
    }

    /* JADX INFO: renamed from: f */
    public Double m32207f() {
        return this.f35606e;
    }

    /* JADX INFO: renamed from: g */
    public Double m32208g() {
        return this.f35607i;
    }

    /* JADX INFO: renamed from: h */
    public void m32209h(Map<String, Object> map) {
        this.f35616r = map;
    }

    /* JADX INFO: renamed from: i */
    public void m32210i(Map<String, Object> map) {
        this.f35619u = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n("start_timestamp").mo30306g(iLogger, m32202a(this.f35606e));
        if (this.f35607i != null) {
            objectWriter2.mo30313n("timestamp").mo30306g(iLogger, m32202a(this.f35607i));
        }
        objectWriter2.mo30313n("trace_id").mo30306g(iLogger, this.f35608j);
        objectWriter2.mo30313n("span_id").mo30306g(iLogger, this.f35609k);
        if (this.f35610l != null) {
            objectWriter2.mo30313n("parent_span_id").mo30306g(iLogger, this.f35610l);
        }
        objectWriter2.mo30313n("op").mo30302c(this.f35611m);
        if (this.f35612n != null) {
            objectWriter2.mo30313n("description").mo30302c(this.f35612n);
        }
        if (this.f35613o != null) {
            objectWriter2.mo30313n(NotificationCompat.CATEGORY_STATUS).mo30306g(iLogger, this.f35613o);
        }
        if (this.f35614p != null) {
            objectWriter2.mo30313n("origin").mo30306g(iLogger, this.f35614p);
        }
        if (!this.f35615q.isEmpty()) {
            objectWriter2.mo30313n("tags").mo30306g(iLogger, this.f35615q);
        }
        if (this.f35616r != null) {
            objectWriter2.mo30313n("data").mo30306g(iLogger, this.f35616r);
        }
        if (!this.f35617s.isEmpty()) {
            objectWriter2.mo30313n("measurements").mo30306g(iLogger, this.f35617s);
        }
        Map<String, List<MetricSummary>> map = this.f35618t;
        if (map != null && !map.isEmpty()) {
            objectWriter2.mo30313n("_metrics_summary").mo30306g(iLogger, this.f35618t);
        }
        Map<String, Object> map2 = this.f35619u;
        if (map2 != null) {
            for (String str : map2.keySet()) {
                Object obj = this.f35619u.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    public SentrySpan(Span2 span2, Map<String, Object> map) {
        Objects.m32754c(span2, "span is required");
        this.f35612n = span2.getDescription();
        this.f35611m = span2.m30235D();
        this.f35609k = span2.m30240I();
        this.f35610l = span2.m30237F();
        this.f35608j = span2.m30242K();
        this.f35613o = span2.mo30131r();
        this.f35614p = span2.mo30130q().m30258c();
        Map<String, String> mapM32706d = CollectionUtils.m32706d(span2.m30241J());
        this.f35615q = mapM32706d == null ? new ConcurrentHashMap<>() : mapM32706d;
        Map<String, MeasurementValue> mapM32706d2 = CollectionUtils.m32706d(span2.m30234C());
        this.f35617s = mapM32706d2 == null ? new ConcurrentHashMap<>() : mapM32706d2;
        this.f35607i = span2.mo30132s() == null ? null : Double.valueOf(DateUtils2.m31820l(span2.mo30137x().mo31831i(span2.mo30132s())));
        this.f35606e = Double.valueOf(DateUtils2.m31820l(span2.mo30137x().mo31685j()));
        this.f35616r = map;
        LocalMetricsAggregator localMetricsAggregatorM30233B = span2.m30233B();
        if (localMetricsAggregatorM30233B != null) {
            this.f35618t = localMetricsAggregatorM30233B.m31864a();
        } else {
            this.f35618t = null;
        }
    }

    public SentrySpan(Double d10, Double d11, SentryId sentryId, SpanId spanId, SpanId spanId2, String str, String str2, SpanStatus spanStatus, String str3, Map<String, String> map, Map<String, MeasurementValue> map2, Map<String, List<MetricSummary>> map3, Map<String, Object> map4) {
        this.f35606e = d10;
        this.f35607i = d11;
        this.f35608j = sentryId;
        this.f35609k = spanId;
        this.f35610l = spanId2;
        this.f35611m = str;
        this.f35612n = str2;
        this.f35613o = spanStatus;
        this.f35614p = str3;
        this.f35615q = map;
        this.f35617s = map2;
        this.f35618t = map3;
        this.f35616r = map4;
    }
}
