package io.sentry.protocol;

import io.sentry.DateUtils;
import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryTracer;
import io.sentry.Span2;
import io.sentry.SpanContext;
import io.sentry.TracesSamplingDecision;
import io.sentry.metrics.LocalMetricsAggregator;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.y, reason: use source file name */
/* JADX INFO: compiled from: SentryTransaction.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryTransaction extends SentryBaseEvent implements JsonSerializable3 {

    /* JADX INFO: renamed from: A */
    public final String f15801A;

    /* JADX INFO: renamed from: B */
    public final Map<String, MeasurementValue> f15802B;

    /* JADX INFO: renamed from: C */
    public Map<String, List<MetricSummary>> f15803C;

    /* JADX INFO: renamed from: D */
    public TransactionInfo f15804D;

    /* JADX INFO: renamed from: E */
    public Map<String, Object> f15805E;

    /* JADX INFO: renamed from: w */
    public String f15806w;

    /* JADX INFO: renamed from: x */
    public Double f15807x;

    /* JADX INFO: renamed from: y */
    public Double f15808y;

    /* JADX INFO: renamed from: z */
    public final List<SentrySpan> f15809z;

    /* JADX INFO: renamed from: io.sentry.protocol.y$a */
    /* JADX INFO: compiled from: SentryTransaction.java */
    public static final class a implements JsonDeserializer2<SentryTransaction> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryTransaction mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            SentryTransaction sentryTransaction = new SentryTransaction("", Double.valueOf(0.0d), null, new ArrayList(), new HashMap(), null, new TransactionInfo(TransactionNameSource.CUSTOM.apiName()));
            SentryBaseEvent.a aVar = new SentryBaseEvent.a();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "start_timestamp":
                        try {
                            Double dMo16103Y = objectReader2.mo16103Y();
                            if (dMo16103Y != null) {
                                sentryTransaction.f15807x = dMo16103Y;
                            }
                            break;
                        } catch (NumberFormatException unused) {
                            Date dateMo16105d0 = objectReader2.mo16105d0(iLogger);
                            if (dateMo16105d0 != null) {
                                sentryTransaction.f15807x = Double.valueOf(DateUtils.m17630b(dateMo16105d0));
                            }
                            break;
                        }
                        break;
                    case "_metrics_summary":
                        sentryTransaction.f15803C = objectReader2.mo16118z(iLogger, new MetricSummary.a());
                        break;
                    case "measurements":
                        Map mapMo16101U = objectReader2.mo16101U(iLogger, new MeasurementValue.a());
                        if (mapMo16101U != null) {
                            sentryTransaction.f15802B.putAll(mapMo16101U);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "type":
                        objectReader2.mo16113q();
                        break;
                    case "timestamp":
                        try {
                            Double dMo16103Y2 = objectReader2.mo16103Y();
                            if (dMo16103Y2 != null) {
                                sentryTransaction.f15808y = dMo16103Y2;
                            }
                            break;
                        } catch (NumberFormatException unused2) {
                            Date dateMo16105d1 = objectReader2.mo16105d0(iLogger);
                            if (dateMo16105d1 != null) {
                                sentryTransaction.f15808y = Double.valueOf(DateUtils.m17630b(dateMo16105d1));
                            }
                            break;
                        }
                        break;
                    case "spans":
                        List listMo16095C0 = objectReader2.mo16095C0(iLogger, new SentrySpan.a());
                        if (listMo16095C0 != null) {
                            sentryTransaction.f15809z.addAll(listMo16095C0);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "transaction_info":
                        sentryTransaction.f15804D = new TransactionInfo.a().mo15893a(objectReader2, iLogger);
                        break;
                    case "transaction":
                        sentryTransaction.f15806w = objectReader2.mo16100P();
                        break;
                    default:
                        if (aVar.m18520a(sentryTransaction, strMo16104Z, objectReader2, iLogger)) {
                            break;
                        } else {
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                            break;
                        }
                        break;
                }
            }
            sentryTransaction.m18110t0(concurrentHashMap);
            objectReader2.mo16109j();
            return sentryTransaction;
        }
    }

    public SentryTransaction(SentryTracer sentryTracer) {
        super(sentryTracer.mo15947n());
        this.f15809z = new ArrayList();
        this.f15801A = "transaction";
        this.f15802B = new HashMap();
        Objects.m18574c(sentryTracer, "sentryTracer is required");
        this.f15807x = Double.valueOf(DateUtils.m17640l(sentryTracer.mo15957x().mo17505j()));
        this.f15808y = Double.valueOf(DateUtils.m17640l(sentryTracer.mo15957x().mo17651i(sentryTracer.mo15952s())));
        this.f15806w = sentryTracer.getName();
        for (Span2 span2 : sentryTracer.m15910L()) {
            if (Boolean.TRUE.equals(span2.m16064M())) {
                this.f15809z.add(new SentrySpan(span2));
            }
        }
        Contexts contextsM18490C = m18490C();
        contextsM18490C.putAll(sentryTracer.m15911M());
        SpanContext spanContextMo15950q = sentryTracer.mo15950q();
        contextsM18490C.m17812m(new SpanContext(spanContextMo15950q.m16086k(), spanContextMo15950q.m16083h(), spanContextMo15950q.m16079d(), spanContextMo15950q.m16077b(), spanContextMo15950q.m16076a(), spanContextMo15950q.m16082g(), spanContextMo15950q.m16084i(), spanContextMo15950q.m16078c()));
        for (Map.Entry<String, String> entry : spanContextMo15950q.m16085j().entrySet()) {
            m18517d0(entry.getKey(), entry.getValue());
        }
        Map<String, Object> mapM15912N = sentryTracer.m15912N();
        if (mapM15912N != null) {
            for (Map.Entry<String, Object> entry2 : mapM15912N.entrySet()) {
                m18510W(entry2.getKey(), entry2.getValue());
            }
        }
        this.f15804D = new TransactionInfo(sentryTracer.mo15956w().apiName());
        LocalMetricsAggregator localMetricsAggregatorM15913O = sentryTracer.m15913O();
        if (localMetricsAggregatorM15913O != null) {
            this.f15803C = localMetricsAggregatorM15913O.m17684a();
        } else {
            this.f15803C = null;
        }
    }

    /* JADX INFO: renamed from: n0 */
    private BigDecimal m18104n0(Double d9) {
        return BigDecimal.valueOf(d9.doubleValue()).setScale(6, RoundingMode.DOWN);
    }

    /* JADX INFO: renamed from: o0 */
    public Map<String, MeasurementValue> m18105o0() {
        return this.f15802B;
    }

    /* JADX INFO: renamed from: p0 */
    public TracesSamplingDecision m18106p0() {
        SpanContext spanContextM17804e = m18490C().m17804e();
        if (spanContextM17804e == null) {
            return null;
        }
        return spanContextM17804e.m16082g();
    }

    /* JADX INFO: renamed from: q0 */
    public List<SentrySpan> m18107q0() {
        return this.f15809z;
    }

    /* JADX INFO: renamed from: r0 */
    public boolean m18108r0() {
        return this.f15808y != null;
    }

    /* JADX INFO: renamed from: s0 */
    public boolean m18109s0() {
        TracesSamplingDecision tracesSamplingDecisionM18106p0 = m18106p0();
        if (tracesSamplingDecisionM18106p0 == null) {
            return false;
        }
        return tracesSamplingDecisionM18106p0.m16323d().booleanValue();
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15806w != null) {
            objectWriter2.mo16133n("transaction").mo16122c(this.f15806w);
        }
        objectWriter2.mo16133n("start_timestamp").mo16126g(iLogger, m18104n0(this.f15807x));
        if (this.f15808y != null) {
            objectWriter2.mo16133n("timestamp").mo16126g(iLogger, m18104n0(this.f15808y));
        }
        if (!this.f15809z.isEmpty()) {
            objectWriter2.mo16133n("spans").mo16126g(iLogger, this.f15809z);
        }
        objectWriter2.mo16133n("type").mo16122c("transaction");
        if (!this.f15802B.isEmpty()) {
            objectWriter2.mo16133n("measurements").mo16126g(iLogger, this.f15802B);
        }
        Map<String, List<MetricSummary>> map = this.f15803C;
        if (map != null && !map.isEmpty()) {
            objectWriter2.mo16133n("_metrics_summary").mo16126g(iLogger, this.f15803C);
        }
        objectWriter2.mo16133n("transaction_info").mo16126g(iLogger, this.f15804D);
        new SentryBaseEvent.b().m18521a(this, objectWriter2, iLogger);
        Map<String, Object> map2 = this.f15805E;
        if (map2 != null) {
            for (String str : map2.keySet()) {
                Object obj = this.f15805E.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    /* JADX INFO: renamed from: t0 */
    public void m18110t0(Map<String, Object> map) {
        this.f15805E = map;
    }

    public SentryTransaction(String str, Double d9, Double d10, List<SentrySpan> list, Map<String, MeasurementValue> map, Map<String, List<MetricSummary>> map2, TransactionInfo transactionInfo) {
        ArrayList arrayList = new ArrayList();
        this.f15809z = arrayList;
        this.f15801A = "transaction";
        HashMap map3 = new HashMap();
        this.f15802B = map3;
        this.f15806w = str;
        this.f15807x = d9;
        this.f15808y = d10;
        arrayList.addAll(list);
        map3.putAll(map);
        Iterator<SentrySpan> it = list.iterator();
        while (it.hasNext()) {
            this.f15802B.putAll(it.next().m18024c());
        }
        this.f15804D = transactionInfo;
        this.f15803C = map2;
    }
}
