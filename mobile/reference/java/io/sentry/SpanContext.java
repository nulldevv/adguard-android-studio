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
/* JADX INFO: loaded from: classes3.dex */
public class SpanContext implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final SentryId f34047e;

    /* JADX INFO: renamed from: i */
    public final SpanId f34048i;

    /* JADX INFO: renamed from: j */
    public final SpanId f34049j;

    /* JADX INFO: renamed from: k */
    public transient TracesSamplingDecision f34050k;

    /* JADX INFO: renamed from: l */
    public String f34051l;

    /* JADX INFO: renamed from: m */
    public String f34052m;

    /* JADX INFO: renamed from: n */
    public SpanStatus f34053n;

    /* JADX INFO: renamed from: o */
    public Map<String, String> f34054o;

    /* JADX INFO: renamed from: p */
    public String f34055p;

    /* JADX INFO: renamed from: q */
    public Map<String, Object> f34056q;

    /* JADX INFO: renamed from: io.sentry.L2$a */
    /* JADX INFO: compiled from: SpanContext.java */
    public static final class a implements JsonDeserializer2<SpanContext> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpanContext mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            String strMo30295s = null;
            SentryId sentryIdMo30073a = null;
            SpanId spanIdM30315b = null;
            SpanId spanId = null;
            ConcurrentHashMap concurrentHashMap = null;
            String strMo30295s2 = null;
            SpanStatus spanStatus = null;
            String strMo30295s3 = null;
            Map<String, String> mapM32706d = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "span_id":
                        spanIdM30315b = new SpanId.a().mo30073a(objectReader2, iLogger);
                        break;
                    case "parent_span_id":
                        spanId = (SpanId) objectReader2.mo30294q0(iLogger, new SpanId.a());
                        break;
                    case "description":
                        strMo30295s2 = objectReader2.mo30295s();
                        break;
                    case "origin":
                        strMo30295s3 = objectReader2.mo30295s();
                        break;
                    case "status":
                        spanStatus = (SpanStatus) objectReader2.mo30294q0(iLogger, new SpanStatus.a());
                        break;
                    case "op":
                        strMo30295s = objectReader2.mo30295s();
                        break;
                    case "tags":
                        mapM32706d = CollectionUtils.m32706d((Map) objectReader2.mo30297y0());
                        break;
                    case "trace_id":
                        sentryIdMo30073a = new SentryId.a().mo30073a(objectReader2, iLogger);
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        break;
                }
            }
            if (sentryIdMo30073a == null) {
                IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"trace_id\"");
                iLogger.mo30036b(SentryLevel.ERROR, "Missing required field \"trace_id\"", illegalStateException);
                throw illegalStateException;
            }
            if (spanIdM30315b == null) {
                IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"span_id\"");
                iLogger.mo30036b(SentryLevel.ERROR, "Missing required field \"span_id\"", illegalStateException2);
                throw illegalStateException2;
            }
            SpanContext spanContext = new SpanContext(sentryIdMo30073a, spanIdM30315b, strMo30295s == null ? "" : strMo30295s, spanId, null);
            spanContext.m30267l(strMo30295s2);
            spanContext.m30270o(spanStatus);
            spanContext.m30268m(strMo30295s3);
            if (mapM32706d != null) {
                spanContext.f34054o = mapM32706d;
            }
            spanContext.m30271p(concurrentHashMap);
            objectReader2.mo30291k();
            return spanContext;
        }
    }

    public SpanContext(String str) {
        this(new SentryId(), new SpanId(), str, null, null);
    }

    /* JADX INFO: renamed from: a */
    public String m30256a() {
        return this.f34052m;
    }

    /* JADX INFO: renamed from: b */
    public String m30257b() {
        return this.f34051l;
    }

    /* JADX INFO: renamed from: c */
    public String m30258c() {
        return this.f34055p;
    }

    /* JADX INFO: renamed from: d */
    public SpanId m30259d() {
        return this.f34049j;
    }

    /* JADX INFO: renamed from: e */
    public Boolean m30260e() {
        TracesSamplingDecision tracesSamplingDecision = this.f34050k;
        if (tracesSamplingDecision == null) {
            return null;
        }
        return tracesSamplingDecision.m30501b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpanContext)) {
            return false;
        }
        SpanContext spanContext = (SpanContext) obj;
        return this.f34047e.equals(spanContext.f34047e) && this.f34048i.equals(spanContext.f34048i) && Objects.m32752a(this.f34049j, spanContext.f34049j) && this.f34051l.equals(spanContext.f34051l) && Objects.m32752a(this.f34052m, spanContext.f34052m) && this.f34053n == spanContext.f34053n;
    }

    /* JADX INFO: renamed from: f */
    public Boolean m30261f() {
        TracesSamplingDecision tracesSamplingDecision = this.f34050k;
        if (tracesSamplingDecision == null) {
            return null;
        }
        return tracesSamplingDecision.m30503d();
    }

    /* JADX INFO: renamed from: g */
    public TracesSamplingDecision m30262g() {
        return this.f34050k;
    }

    /* JADX INFO: renamed from: h */
    public SpanId m30263h() {
        return this.f34048i;
    }

    public int hashCode() {
        return Objects.m32753b(this.f34047e, this.f34048i, this.f34049j, this.f34051l, this.f34052m, this.f34053n);
    }

    /* JADX INFO: renamed from: i */
    public SpanStatus m30264i() {
        return this.f34053n;
    }

    /* JADX INFO: renamed from: j */
    public Map<String, String> m30265j() {
        return this.f34054o;
    }

    /* JADX INFO: renamed from: k */
    public SentryId m30266k() {
        return this.f34047e;
    }

    /* JADX INFO: renamed from: l */
    public void m30267l(String str) {
        this.f34052m = str;
    }

    /* JADX INFO: renamed from: m */
    public void m30268m(String str) {
        this.f34055p = str;
    }

    /* JADX INFO: renamed from: n */
    public void m30269n(TracesSamplingDecision tracesSamplingDecision) {
        this.f34050k = tracesSamplingDecision;
    }

    /* JADX INFO: renamed from: o */
    public void m30270o(SpanStatus spanStatus) {
        this.f34053n = spanStatus;
    }

    /* JADX INFO: renamed from: p */
    public void m30271p(Map<String, Object> map) {
        this.f34056q = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n("trace_id");
        this.f34047e.serialize(objectWriter2, iLogger);
        objectWriter2.mo30313n("span_id");
        this.f34048i.serialize(objectWriter2, iLogger);
        if (this.f34049j != null) {
            objectWriter2.mo30313n("parent_span_id");
            this.f34049j.serialize(objectWriter2, iLogger);
        }
        objectWriter2.mo30313n("op").mo30302c(this.f34051l);
        if (this.f34052m != null) {
            objectWriter2.mo30313n("description").mo30302c(this.f34052m);
        }
        if (this.f34053n != null) {
            objectWriter2.mo30313n(NotificationCompat.CATEGORY_STATUS).mo30306g(iLogger, this.f34053n);
        }
        if (this.f34055p != null) {
            objectWriter2.mo30313n("origin").mo30306g(iLogger, this.f34055p);
        }
        if (!this.f34054o.isEmpty()) {
            objectWriter2.mo30313n("tags").mo30306g(iLogger, this.f34054o);
        }
        Map<String, Object> map = this.f34056q;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo30313n(str).mo30306g(iLogger, this.f34056q.get(str));
            }
        }
        objectWriter2.mo30310k();
    }

    public SpanContext(SentryId sentryId, SpanId spanId, String str, SpanId spanId2, TracesSamplingDecision tracesSamplingDecision) {
        this(sentryId, spanId, spanId2, str, null, tracesSamplingDecision, null, "manual");
    }

    public SpanContext(SentryId sentryId, SpanId spanId, SpanId spanId2, String str, String str2, TracesSamplingDecision tracesSamplingDecision, SpanStatus spanStatus, String str3) {
        this.f34054o = new ConcurrentHashMap();
        this.f34055p = "manual";
        this.f34047e = (SentryId) Objects.m32754c(sentryId, "traceId is required");
        this.f34048i = (SpanId) Objects.m32754c(spanId, "spanId is required");
        this.f34051l = (String) Objects.m32754c(str, "operation is required");
        this.f34049j = spanId2;
        this.f34050k = tracesSamplingDecision;
        this.f34052m = str2;
        this.f34053n = spanStatus;
        this.f34055p = str3;
    }

    public SpanContext(SpanContext spanContext) {
        this.f34054o = new ConcurrentHashMap();
        this.f34055p = "manual";
        this.f34047e = spanContext.f34047e;
        this.f34048i = spanContext.f34048i;
        this.f34049j = spanContext.f34049j;
        this.f34050k = spanContext.f34050k;
        this.f34051l = spanContext.f34051l;
        this.f34052m = spanContext.f34052m;
        this.f34053n = spanContext.f34053n;
        Map<String, String> mapM32706d = CollectionUtils.m32706d(spanContext.f34054o);
        if (mapM32706d != null) {
            this.f34054o = mapM32706d;
        }
    }
}
