package io.sentry.protocol;

import io.sentry.DateUtils2;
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
/* JADX INFO: loaded from: classes3.dex */
public final class SentryTransaction extends SentryBaseEvent implements JsonSerializable3 {

    /* JADX INFO: renamed from: A */
    public final String f35653A;

    /* JADX INFO: renamed from: B */
    public final Map<String, MeasurementValue> f35654B;

    /* JADX INFO: renamed from: C */
    public Map<String, List<MetricSummary>> f35655C;

    /* JADX INFO: renamed from: D */
    public TransactionInfo f35656D;

    /* JADX INFO: renamed from: E */
    public Map<String, Object> f35657E;

    /* JADX INFO: renamed from: w */
    public String f35658w;

    /* JADX INFO: renamed from: x */
    public Double f35659x;

    /* JADX INFO: renamed from: y */
    public Double f35660y;

    /* JADX INFO: renamed from: z */
    public final List<SentrySpan> f35661z;

    /* JADX INFO: renamed from: io.sentry.protocol.y$a */
    /* JADX INFO: compiled from: SentryTransaction.java */
    public static final class a implements JsonDeserializer2<SentryTransaction> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryTransaction mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            SentryTransaction sentryTransaction = new SentryTransaction("", Double.valueOf(0.0d), null, new ArrayList(), new HashMap(), null, new TransactionInfo(TransactionNameSource.CUSTOM.apiName()));
            SentryBaseEvent.a aVar = new SentryBaseEvent.a();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "start_timestamp":
                        try {
                            Double dMo30285Y = objectReader2.mo30285Y();
                            if (dMo30285Y != null) {
                                sentryTransaction.f35659x = dMo30285Y;
                            }
                            break;
                        } catch (NumberFormatException unused) {
                            Date dateMo30287d0 = objectReader2.mo30287d0(iLogger);
                            if (dateMo30287d0 != null) {
                                sentryTransaction.f35659x = Double.valueOf(DateUtils2.m31810b(dateMo30287d0));
                            }
                            break;
                        }
                        break;
                    case "_metrics_summary":
                        sentryTransaction.f35655C = objectReader2.mo30275B(iLogger, new MetricSummary.a());
                        break;
                    case "measurements":
                        Map mapMo30283S = objectReader2.mo30283S(iLogger, new MeasurementValue.a());
                        if (mapMo30283S != null) {
                            sentryTransaction.f35654B.putAll(mapMo30283S);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "type":
                        objectReader2.mo30295s();
                        break;
                    case "timestamp":
                        try {
                            Double dMo30285Y2 = objectReader2.mo30285Y();
                            if (dMo30285Y2 != null) {
                                sentryTransaction.f35660y = dMo30285Y2;
                            }
                            break;
                        } catch (NumberFormatException unused2) {
                            Date dateMo30287d1 = objectReader2.mo30287d0(iLogger);
                            if (dateMo30287d1 != null) {
                                sentryTransaction.f35660y = Double.valueOf(DateUtils2.m31810b(dateMo30287d1));
                            }
                            break;
                        }
                        break;
                    case "spans":
                        List listMo30278H0 = objectReader2.mo30278H0(iLogger, new SentrySpan.a());
                        if (listMo30278H0 != null) {
                            sentryTransaction.f35661z.addAll(listMo30278H0);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "transaction_info":
                        sentryTransaction.f35656D = new TransactionInfo.a().mo30073a(objectReader2, iLogger);
                        break;
                    case "transaction":
                        sentryTransaction.f35658w = objectReader2.mo30282P();
                        break;
                    default:
                        if (aVar.m32700a(sentryTransaction, strMo30286a0, objectReader2, iLogger)) {
                            break;
                        } else {
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                            break;
                        }
                        break;
                }
            }
            sentryTransaction.m32290t0(concurrentHashMap);
            objectReader2.mo30291k();
            return sentryTransaction;
        }
    }

    public SentryTransaction(SentryTracer sentryTracer) {
        super(sentryTracer.mo30127n());
        this.f35661z = new ArrayList();
        this.f35653A = "transaction";
        this.f35654B = new HashMap();
        Objects.m32754c(sentryTracer, "sentryTracer is required");
        this.f35659x = Double.valueOf(DateUtils2.m31820l(sentryTracer.mo30137x().mo31685j()));
        this.f35660y = Double.valueOf(DateUtils2.m31820l(sentryTracer.mo30137x().mo31831i(sentryTracer.mo30132s())));
        this.f35658w = sentryTracer.getName();
        for (Span2 span2 : sentryTracer.m30090L()) {
            if (Boolean.TRUE.equals(span2.m30244M())) {
                this.f35661z.add(new SentrySpan(span2));
            }
        }
        Contexts contextsM32670C = m32670C();
        contextsM32670C.putAll(sentryTracer.m30091M());
        SpanContext spanContextMo30130q = sentryTracer.mo30130q();
        contextsM32670C.m31992m(new SpanContext(spanContextMo30130q.m30266k(), spanContextMo30130q.m30263h(), spanContextMo30130q.m30259d(), spanContextMo30130q.m30257b(), spanContextMo30130q.m30256a(), spanContextMo30130q.m30262g(), spanContextMo30130q.m30264i(), spanContextMo30130q.m30258c()));
        for (Map.Entry<String, String> entry : spanContextMo30130q.m30265j().entrySet()) {
            m32697d0(entry.getKey(), entry.getValue());
        }
        Map<String, Object> mapM30092N = sentryTracer.m30092N();
        if (mapM30092N != null) {
            for (Map.Entry<String, Object> entry2 : mapM30092N.entrySet()) {
                m32690W(entry2.getKey(), entry2.getValue());
            }
        }
        this.f35656D = new TransactionInfo(sentryTracer.mo30136w().apiName());
        LocalMetricsAggregator localMetricsAggregatorM30093O = sentryTracer.m30093O();
        if (localMetricsAggregatorM30093O != null) {
            this.f35655C = localMetricsAggregatorM30093O.m31864a();
        } else {
            this.f35655C = null;
        }
    }

    /* JADX INFO: renamed from: n0 */
    private BigDecimal m32284n0(Double d10) {
        return BigDecimal.valueOf(d10.doubleValue()).setScale(6, RoundingMode.DOWN);
    }

    /* JADX INFO: renamed from: o0 */
    public Map<String, MeasurementValue> m32285o0() {
        return this.f35654B;
    }

    /* JADX INFO: renamed from: p0 */
    public TracesSamplingDecision m32286p0() {
        SpanContext spanContextM31984e = m32670C().m31984e();
        if (spanContextM31984e == null) {
            return null;
        }
        return spanContextM31984e.m30262g();
    }

    /* JADX INFO: renamed from: q0 */
    public List<SentrySpan> m32287q0() {
        return this.f35661z;
    }

    /* JADX INFO: renamed from: r0 */
    public boolean m32288r0() {
        return this.f35660y != null;
    }

    /* JADX INFO: renamed from: s0 */
    public boolean m32289s0() {
        TracesSamplingDecision tracesSamplingDecisionM32286p0 = m32286p0();
        if (tracesSamplingDecisionM32286p0 == null) {
            return false;
        }
        return tracesSamplingDecisionM32286p0.m30503d().booleanValue();
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35658w != null) {
            objectWriter2.mo30313n("transaction").mo30302c(this.f35658w);
        }
        objectWriter2.mo30313n("start_timestamp").mo30306g(iLogger, m32284n0(this.f35659x));
        if (this.f35660y != null) {
            objectWriter2.mo30313n("timestamp").mo30306g(iLogger, m32284n0(this.f35660y));
        }
        if (!this.f35661z.isEmpty()) {
            objectWriter2.mo30313n("spans").mo30306g(iLogger, this.f35661z);
        }
        objectWriter2.mo30313n("type").mo30302c("transaction");
        if (!this.f35654B.isEmpty()) {
            objectWriter2.mo30313n("measurements").mo30306g(iLogger, this.f35654B);
        }
        Map<String, List<MetricSummary>> map = this.f35655C;
        if (map != null && !map.isEmpty()) {
            objectWriter2.mo30313n("_metrics_summary").mo30306g(iLogger, this.f35655C);
        }
        objectWriter2.mo30313n("transaction_info").mo30306g(iLogger, this.f35656D);
        new SentryBaseEvent.b().m32701a(this, objectWriter2, iLogger);
        Map<String, Object> map2 = this.f35657E;
        if (map2 != null) {
            for (String str : map2.keySet()) {
                Object obj = this.f35657E.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    /* JADX INFO: renamed from: t0 */
    public void m32290t0(Map<String, Object> map) {
        this.f35657E = map;
    }

    public SentryTransaction(String str, Double d10, Double d11, List<SentrySpan> list, Map<String, MeasurementValue> map, Map<String, List<MetricSummary>> map2, TransactionInfo transactionInfo) {
        ArrayList arrayList = new ArrayList();
        this.f35661z = arrayList;
        this.f35653A = "transaction";
        HashMap map3 = new HashMap();
        this.f35654B = map3;
        this.f35658w = str;
        this.f35659x = d10;
        this.f35660y = d11;
        arrayList.addAll(list);
        map3.putAll(map);
        Iterator<SentrySpan> it = list.iterator();
        while (it.hasNext()) {
            this.f35654B.putAll(it.next().m32204c());
        }
        this.f35656D = transactionInfo;
        this.f35655C = map2;
    }
}
