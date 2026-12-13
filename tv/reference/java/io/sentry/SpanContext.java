package io.sentry;

import androidx.core.app.NotificationCompat;
import io.sentry.protocol.SentryId;
import io.sentry.util.CollectionUtils;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.L2, reason: use source file name */
/* JADX INFO: compiled from: SpanContext.java */
/* JADX INFO: loaded from: classes2.dex */
public class SpanContext implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final SentryId f14195e;

    /* JADX INFO: renamed from: i */
    public final SpanId f14196i;

    /* JADX INFO: renamed from: j */
    public final SpanId f14197j;

    /* JADX INFO: renamed from: k */
    public transient TracesSamplingDecision f14198k;

    /* JADX INFO: renamed from: l */
    public String f14199l;

    /* JADX INFO: renamed from: m */
    public String f14200m;

    /* JADX INFO: renamed from: n */
    public SpanStatus f14201n;

    /* JADX INFO: renamed from: o */
    public Map<String, String> f14202o;

    /* JADX INFO: renamed from: p */
    public String f14203p;

    /* JADX INFO: renamed from: q */
    public Map<String, Object> f14204q;

    /* JADX INFO: renamed from: io.sentry.L2$a */
    /* JADX INFO: compiled from: SpanContext.java */
    public static final class a implements JsonDeserializer2<SpanContext> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpanContext mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            String strMo16113q = null;
            SentryId sentryIdMo15893a = null;
            SpanId spanIdM16135b = null;
            SpanId spanId = null;
            ConcurrentHashMap concurrentHashMap = null;
            String strMo16113q2 = null;
            SpanStatus spanStatus = null;
            String strMo16113q3 = null;
            Map<String, String> mapM18526d = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "span_id":
                        spanIdM16135b = new SpanId.a().mo15893a(objectReader2, iLogger);
                        break;
                    case "parent_span_id":
                        spanId = (SpanId) objectReader2.mo16112p0(iLogger, new SpanId.a());
                        break;
                    case "description":
                        strMo16113q2 = objectReader2.mo16113q();
                        break;
                    case "origin":
                        strMo16113q3 = objectReader2.mo16113q();
                        break;
                    case "status":
                        spanStatus = (SpanStatus) objectReader2.mo16112p0(iLogger, new SpanStatus.a());
                        break;
                    case "op":
                        strMo16113q = objectReader2.mo16113q();
                        break;
                    case "tags":
                        mapM18526d = CollectionUtils.m18526d((Map) objectReader2.mo16115w0());
                        break;
                    case "trace_id":
                        sentryIdMo15893a = new SentryId.a().mo15893a(objectReader2, iLogger);
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        break;
                }
            }
            if (sentryIdMo15893a == null) {
                IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"trace_id\"");
                iLogger.mo15856b(SentryLevel.ERROR, "Missing required field \"trace_id\"", illegalStateException);
                throw illegalStateException;
            }
            if (spanIdM16135b == null) {
                IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"span_id\"");
                iLogger.mo15856b(SentryLevel.ERROR, "Missing required field \"span_id\"", illegalStateException2);
                throw illegalStateException2;
            }
            SpanContext spanContext = new SpanContext(sentryIdMo15893a, spanIdM16135b, strMo16113q == null ? "" : strMo16113q, spanId, null);
            spanContext.m16087l(strMo16113q2);
            spanContext.m16090o(spanStatus);
            spanContext.m16088m(strMo16113q3);
            if (mapM18526d != null) {
                spanContext.f14202o = mapM18526d;
            }
            spanContext.m16091p(concurrentHashMap);
            objectReader2.mo16109j();
            return spanContext;
        }
    }

    public SpanContext(String str) {
        this(new SentryId(), new SpanId(), str, null, null);
    }

    /* JADX INFO: renamed from: a */
    public String m16076a() {
        return this.f14200m;
    }

    /* JADX INFO: renamed from: b */
    public String m16077b() {
        return this.f14199l;
    }

    /* JADX INFO: renamed from: c */
    public String m16078c() {
        return this.f14203p;
    }

    /* JADX INFO: renamed from: d */
    public SpanId m16079d() {
        return this.f14197j;
    }

    /* JADX INFO: renamed from: e */
    public Boolean m16080e() {
        TracesSamplingDecision tracesSamplingDecision = this.f14198k;
        if (tracesSamplingDecision == null) {
            return null;
        }
        return tracesSamplingDecision.m16321b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpanContext)) {
            return false;
        }
        SpanContext spanContext = (SpanContext) obj;
        return this.f14195e.equals(spanContext.f14195e) && this.f14196i.equals(spanContext.f14196i) && Objects.m18572a(this.f14197j, spanContext.f14197j) && this.f14199l.equals(spanContext.f14199l) && Objects.m18572a(this.f14200m, spanContext.f14200m) && this.f14201n == spanContext.f14201n;
    }

    /* JADX INFO: renamed from: f */
    public Boolean m16081f() {
        TracesSamplingDecision tracesSamplingDecision = this.f14198k;
        if (tracesSamplingDecision == null) {
            return null;
        }
        return tracesSamplingDecision.m16323d();
    }

    /* JADX INFO: renamed from: g */
    public TracesSamplingDecision m16082g() {
        return this.f14198k;
    }

    /* JADX INFO: renamed from: h */
    public SpanId m16083h() {
        return this.f14196i;
    }

    public int hashCode() {
        return Objects.m18573b(this.f14195e, this.f14196i, this.f14197j, this.f14199l, this.f14200m, this.f14201n);
    }

    /* JADX INFO: renamed from: i */
    public SpanStatus m16084i() {
        return this.f14201n;
    }

    /* JADX INFO: renamed from: j */
    public Map<String, String> m16085j() {
        return this.f14202o;
    }

    /* JADX INFO: renamed from: k */
    public SentryId m16086k() {
        return this.f14195e;
    }

    /* JADX INFO: renamed from: l */
    public void m16087l(String str) {
        this.f14200m = str;
    }

    /* JADX INFO: renamed from: m */
    public void m16088m(String str) {
        this.f14203p = str;
    }

    /* JADX INFO: renamed from: n */
    public void m16089n(TracesSamplingDecision tracesSamplingDecision) {
        this.f14198k = tracesSamplingDecision;
    }

    /* JADX INFO: renamed from: o */
    public void m16090o(SpanStatus spanStatus) {
        this.f14201n = spanStatus;
    }

    /* JADX INFO: renamed from: p */
    public void m16091p(Map<String, Object> map) {
        this.f14204q = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n("trace_id");
        this.f14195e.serialize(objectWriter2, iLogger);
        objectWriter2.mo16133n("span_id");
        this.f14196i.serialize(objectWriter2, iLogger);
        if (this.f14197j != null) {
            objectWriter2.mo16133n("parent_span_id");
            this.f14197j.serialize(objectWriter2, iLogger);
        }
        objectWriter2.mo16133n("op").mo16122c(this.f14199l);
        if (this.f14200m != null) {
            objectWriter2.mo16133n("description").mo16122c(this.f14200m);
        }
        if (this.f14201n != null) {
            objectWriter2.mo16133n(NotificationCompat.CATEGORY_STATUS).mo16126g(iLogger, this.f14201n);
        }
        if (this.f14203p != null) {
            objectWriter2.mo16133n("origin").mo16126g(iLogger, this.f14203p);
        }
        if (!this.f14202o.isEmpty()) {
            objectWriter2.mo16133n("tags").mo16126g(iLogger, this.f14202o);
        }
        Map<String, Object> map = this.f14204q;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo16133n(str).mo16126g(iLogger, this.f14204q.get(str));
            }
        }
        objectWriter2.mo16129j();
    }

    public SpanContext(SentryId sentryId, SpanId spanId, String str, SpanId spanId2, TracesSamplingDecision tracesSamplingDecision) {
        this(sentryId, spanId, spanId2, str, null, tracesSamplingDecision, null, "manual");
    }

    public SpanContext(SentryId sentryId, SpanId spanId, SpanId spanId2, String str, String str2, TracesSamplingDecision tracesSamplingDecision, SpanStatus spanStatus, String str3) {
        this.f14202o = new ConcurrentHashMap();
        this.f14203p = "manual";
        this.f14195e = (SentryId) Objects.m18574c(sentryId, "traceId is required");
        this.f14196i = (SpanId) Objects.m18574c(spanId, "spanId is required");
        this.f14199l = (String) Objects.m18574c(str, "operation is required");
        this.f14197j = spanId2;
        this.f14198k = tracesSamplingDecision;
        this.f14200m = str2;
        this.f14201n = spanStatus;
        this.f14203p = str3;
    }

    public SpanContext(SpanContext spanContext) {
        this.f14202o = new ConcurrentHashMap();
        this.f14203p = "manual";
        this.f14195e = spanContext.f14195e;
        this.f14196i = spanContext.f14196i;
        this.f14197j = spanContext.f14197j;
        this.f14198k = spanContext.f14198k;
        this.f14199l = spanContext.f14199l;
        this.f14200m = spanContext.f14200m;
        this.f14201n = spanContext.f14201n;
        Map<String, String> mapM18526d = CollectionUtils.m18526d(spanContext.f14202o);
        if (mapM18526d != null) {
            this.f14202o = mapM18526d;
        }
    }
}
