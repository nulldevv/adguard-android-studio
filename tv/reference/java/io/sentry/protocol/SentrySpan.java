package io.sentry.protocol;

import androidx.core.app.NotificationCompat;
import io.sentry.DateUtils;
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
/* JADX INFO: loaded from: classes2.dex */
public final class SentrySpan implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final Double f15754e;

    /* JADX INFO: renamed from: i */
    public final Double f15755i;

    /* JADX INFO: renamed from: j */
    public final SentryId f15756j;

    /* JADX INFO: renamed from: k */
    public final SpanId f15757k;

    /* JADX INFO: renamed from: l */
    public final SpanId f15758l;

    /* JADX INFO: renamed from: m */
    public final String f15759m;

    /* JADX INFO: renamed from: n */
    public final String f15760n;

    /* JADX INFO: renamed from: o */
    public final SpanStatus f15761o;

    /* JADX INFO: renamed from: p */
    public final String f15762p;

    /* JADX INFO: renamed from: q */
    public final Map<String, String> f15763q;

    /* JADX INFO: renamed from: r */
    public Map<String, Object> f15764r;

    /* JADX INFO: renamed from: s */
    public final Map<String, MeasurementValue> f15765s;

    /* JADX INFO: renamed from: t */
    public final Map<String, List<MetricSummary>> f15766t;

    /* JADX INFO: renamed from: u */
    public Map<String, Object> f15767u;

    /* JADX INFO: renamed from: io.sentry.protocol.u$a */
    /* JADX INFO: compiled from: SentrySpan.java */
    public static final class a implements JsonDeserializer2<SentrySpan> {
        /* JADX INFO: renamed from: c */
        private Exception m18031c(String str, ILogger iLogger) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            iLogger.mo15856b(SentryLevel.ERROR, str2, illegalStateException);
            return illegalStateException;
        }

        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentrySpan mo15893a(ObjectReader2 objectReader2, ILogger iLogger) throws Exception {
            objectReader2.mo16110l();
            Map map = null;
            Double dValueOf = null;
            Double dValueOf2 = null;
            SentryId sentryIdMo15893a = null;
            SpanId spanIdMo15893a = null;
            SpanId spanId = null;
            String strMo16100P = null;
            String strMo16100P2 = null;
            SpanStatus spanStatus = null;
            String strMo16100P3 = null;
            Map mapMo16101U = null;
            ConcurrentHashMap concurrentHashMap = null;
            Map mapMo16118z = null;
            Map map2 = null;
            while (true) {
                String str = strMo16100P3;
                SpanStatus spanStatus2 = spanStatus;
                String str2 = strMo16100P2;
                SpanId spanId2 = spanId;
                if (objectReader2.peek() != JsonToken2.NAME) {
                    if (dValueOf == null) {
                        throw m18031c("start_timestamp", iLogger);
                    }
                    if (sentryIdMo15893a == null) {
                        throw m18031c("trace_id", iLogger);
                    }
                    if (spanIdMo15893a == null) {
                        throw m18031c("span_id", iLogger);
                    }
                    if (strMo16100P == null) {
                        throw m18031c("op", iLogger);
                    }
                    Map map3 = map == null ? new HashMap() : map;
                    Map map4 = mapMo16101U == null ? new HashMap() : mapMo16101U;
                    SentrySpan sentrySpan = new SentrySpan(dValueOf, dValueOf2, sentryIdMo15893a, spanIdMo15893a, spanId2, strMo16100P, str2, spanStatus2, str, map3, map4, mapMo16118z, map2);
                    sentrySpan.m18030i(concurrentHashMap);
                    objectReader2.mo16109j();
                    return sentrySpan;
                }
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "span_id":
                        spanIdMo15893a = new SpanId.a().mo15893a(objectReader2, iLogger);
                        strMo16100P3 = str;
                        spanStatus = spanStatus2;
                        strMo16100P2 = str2;
                        spanId = spanId2;
                        break;
                    case "parent_span_id":
                        spanId = (SpanId) objectReader2.mo16112p0(iLogger, new SpanId.a());
                        strMo16100P3 = str;
                        spanStatus = spanStatus2;
                        strMo16100P2 = str2;
                        break;
                    case "description":
                        strMo16100P2 = objectReader2.mo16100P();
                        strMo16100P3 = str;
                        spanStatus = spanStatus2;
                        spanId = spanId2;
                        break;
                    case "start_timestamp":
                        try {
                            dValueOf = objectReader2.mo16103Y();
                            break;
                        } catch (NumberFormatException unused) {
                            Date dateMo16105d0 = objectReader2.mo16105d0(iLogger);
                            dValueOf = dateMo16105d0 != null ? Double.valueOf(DateUtils.m17630b(dateMo16105d0)) : null;
                        }
                        strMo16100P3 = str;
                        spanStatus = spanStatus2;
                        strMo16100P2 = str2;
                        spanId = spanId2;
                        break;
                    case "origin":
                        strMo16100P3 = objectReader2.mo16100P();
                        spanStatus = spanStatus2;
                        strMo16100P2 = str2;
                        spanId = spanId2;
                        break;
                    case "status":
                        spanStatus = (SpanStatus) objectReader2.mo16112p0(iLogger, new SpanStatus.a());
                        strMo16100P3 = str;
                        strMo16100P2 = str2;
                        spanId = spanId2;
                        break;
                    case "_metrics_summary":
                        mapMo16118z = objectReader2.mo16118z(iLogger, new MetricSummary.a());
                        strMo16100P3 = str;
                        spanStatus = spanStatus2;
                        strMo16100P2 = str2;
                        spanId = spanId2;
                        break;
                    case "measurements":
                        mapMo16101U = objectReader2.mo16101U(iLogger, new MeasurementValue.a());
                        strMo16100P3 = str;
                        spanStatus = spanStatus2;
                        strMo16100P2 = str2;
                        spanId = spanId2;
                        break;
                    case "op":
                        strMo16100P = objectReader2.mo16100P();
                        strMo16100P3 = str;
                        spanStatus = spanStatus2;
                        strMo16100P2 = str2;
                        spanId = spanId2;
                        break;
                    case "data":
                        map2 = (Map) objectReader2.mo16115w0();
                        strMo16100P3 = str;
                        spanStatus = spanStatus2;
                        strMo16100P2 = str2;
                        spanId = spanId2;
                        break;
                    case "tags":
                        map = (Map) objectReader2.mo16115w0();
                        strMo16100P3 = str;
                        spanStatus = spanStatus2;
                        strMo16100P2 = str2;
                        spanId = spanId2;
                        break;
                    case "timestamp":
                        try {
                            dValueOf2 = objectReader2.mo16103Y();
                            break;
                        } catch (NumberFormatException unused2) {
                            Date dateMo16105d1 = objectReader2.mo16105d0(iLogger);
                            dValueOf2 = dateMo16105d1 != null ? Double.valueOf(DateUtils.m17630b(dateMo16105d1)) : null;
                        }
                        strMo16100P3 = str;
                        spanStatus = spanStatus2;
                        strMo16100P2 = str2;
                        spanId = spanId2;
                        break;
                    case "trace_id":
                        sentryIdMo15893a = new SentryId.a().mo15893a(objectReader2, iLogger);
                        strMo16100P3 = str;
                        spanStatus = spanStatus2;
                        strMo16100P2 = str2;
                        spanId = spanId2;
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        strMo16100P3 = str;
                        spanStatus = spanStatus2;
                        strMo16100P2 = str2;
                        spanId = spanId2;
                        break;
                }
            }
        }
    }

    public SentrySpan(Span2 span2) {
        this(span2, span2.m16068z());
    }

    /* JADX INFO: renamed from: a */
    public final BigDecimal m18022a(Double d9) {
        return BigDecimal.valueOf(d9.doubleValue()).setScale(6, RoundingMode.DOWN);
    }

    /* JADX INFO: renamed from: b */
    public Map<String, Object> m18023b() {
        return this.f15764r;
    }

    /* JADX INFO: renamed from: c */
    public Map<String, MeasurementValue> m18024c() {
        return this.f15765s;
    }

    /* JADX INFO: renamed from: d */
    public String m18025d() {
        return this.f15759m;
    }

    /* JADX INFO: renamed from: e */
    public SpanId m18026e() {
        return this.f15757k;
    }

    /* JADX INFO: renamed from: f */
    public Double m18027f() {
        return this.f15754e;
    }

    /* JADX INFO: renamed from: g */
    public Double m18028g() {
        return this.f15755i;
    }

    /* JADX INFO: renamed from: h */
    public void m18029h(Map<String, Object> map) {
        this.f15764r = map;
    }

    /* JADX INFO: renamed from: i */
    public void m18030i(Map<String, Object> map) {
        this.f15767u = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n("start_timestamp").mo16126g(iLogger, m18022a(this.f15754e));
        if (this.f15755i != null) {
            objectWriter2.mo16133n("timestamp").mo16126g(iLogger, m18022a(this.f15755i));
        }
        objectWriter2.mo16133n("trace_id").mo16126g(iLogger, this.f15756j);
        objectWriter2.mo16133n("span_id").mo16126g(iLogger, this.f15757k);
        if (this.f15758l != null) {
            objectWriter2.mo16133n("parent_span_id").mo16126g(iLogger, this.f15758l);
        }
        objectWriter2.mo16133n("op").mo16122c(this.f15759m);
        if (this.f15760n != null) {
            objectWriter2.mo16133n("description").mo16122c(this.f15760n);
        }
        if (this.f15761o != null) {
            objectWriter2.mo16133n(NotificationCompat.CATEGORY_STATUS).mo16126g(iLogger, this.f15761o);
        }
        if (this.f15762p != null) {
            objectWriter2.mo16133n("origin").mo16126g(iLogger, this.f15762p);
        }
        if (!this.f15763q.isEmpty()) {
            objectWriter2.mo16133n("tags").mo16126g(iLogger, this.f15763q);
        }
        if (this.f15764r != null) {
            objectWriter2.mo16133n("data").mo16126g(iLogger, this.f15764r);
        }
        if (!this.f15765s.isEmpty()) {
            objectWriter2.mo16133n("measurements").mo16126g(iLogger, this.f15765s);
        }
        Map<String, List<MetricSummary>> map = this.f15766t;
        if (map != null && !map.isEmpty()) {
            objectWriter2.mo16133n("_metrics_summary").mo16126g(iLogger, this.f15766t);
        }
        Map<String, Object> map2 = this.f15767u;
        if (map2 != null) {
            for (String str : map2.keySet()) {
                Object obj = this.f15767u.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    public SentrySpan(Span2 span2, Map<String, Object> map) {
        Objects.m18574c(span2, "span is required");
        this.f15760n = span2.getDescription();
        this.f15759m = span2.m16055D();
        this.f15757k = span2.m16060I();
        this.f15758l = span2.m16057F();
        this.f15756j = span2.m16062K();
        this.f15761o = span2.mo15951r();
        this.f15762p = span2.mo15950q().m16078c();
        Map<String, String> mapM18526d = CollectionUtils.m18526d(span2.m16061J());
        this.f15763q = mapM18526d == null ? new ConcurrentHashMap<>() : mapM18526d;
        Map<String, MeasurementValue> mapM18526d2 = CollectionUtils.m18526d(span2.m16054C());
        this.f15765s = mapM18526d2 == null ? new ConcurrentHashMap<>() : mapM18526d2;
        this.f15755i = span2.mo15952s() == null ? null : Double.valueOf(DateUtils.m17640l(span2.mo15957x().mo17651i(span2.mo15952s())));
        this.f15754e = Double.valueOf(DateUtils.m17640l(span2.mo15957x().mo17505j()));
        this.f15764r = map;
        LocalMetricsAggregator localMetricsAggregatorM16053B = span2.m16053B();
        if (localMetricsAggregatorM16053B != null) {
            this.f15766t = localMetricsAggregatorM16053B.m17684a();
        } else {
            this.f15766t = null;
        }
    }

    public SentrySpan(Double d9, Double d10, SentryId sentryId, SpanId spanId, SpanId spanId2, String str, String str2, SpanStatus spanStatus, String str3, Map<String, String> map, Map<String, MeasurementValue> map2, Map<String, List<MetricSummary>> map3, Map<String, Object> map4) {
        this.f15754e = d9;
        this.f15755i = d10;
        this.f15756j = sentryId;
        this.f15757k = spanId;
        this.f15758l = spanId2;
        this.f15759m = str;
        this.f15760n = str2;
        this.f15761o = spanStatus;
        this.f15762p = str3;
        this.f15763q = map;
        this.f15765s = map2;
        this.f15766t = map3;
        this.f15764r = map4;
    }
}
