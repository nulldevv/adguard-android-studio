package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.SentryLevel;
import io.sentry.util.CollectionUtils;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.rrweb.a, reason: use source file name */
/* JADX INFO: compiled from: RRWebBreadcrumbEvent.java */
/* JADX INFO: loaded from: classes3.dex */
public final class RRWebBreadcrumbEvent extends RRWebEvent implements JsonSerializable3 {

    /* JADX INFO: renamed from: j */
    public String f35699j;

    /* JADX INFO: renamed from: k */
    public double f35700k;

    /* JADX INFO: renamed from: l */
    public String f35701l;

    /* JADX INFO: renamed from: m */
    public String f35702m;

    /* JADX INFO: renamed from: n */
    public String f35703n;

    /* JADX INFO: renamed from: o */
    public SentryLevel f35704o;

    /* JADX INFO: renamed from: p */
    public Map<String, Object> f35705p;

    /* JADX INFO: renamed from: q */
    public Map<String, Object> f35706q;

    /* JADX INFO: renamed from: r */
    public Map<String, Object> f35707r;

    /* JADX INFO: renamed from: s */
    public Map<String, Object> f35708s;

    /* JADX INFO: renamed from: io.sentry.rrweb.a$a */
    /* JADX INFO: compiled from: RRWebBreadcrumbEvent.java */
    public static final class a implements JsonDeserializer2<RRWebBreadcrumbEvent> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RRWebBreadcrumbEvent mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            RRWebBreadcrumbEvent rRWebBreadcrumbEvent = new RRWebBreadcrumbEvent();
            RRWebEvent.a aVar = new RRWebEvent.a();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                if (strMo30286a0.equals("data")) {
                    m32389c(rRWebBreadcrumbEvent, objectReader2, iLogger);
                } else if (!aVar.m32397a(rRWebBreadcrumbEvent, strMo30286a0, objectReader2, iLogger)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo30284T(iLogger, map, strMo30286a0);
                }
            }
            rRWebBreadcrumbEvent.m32387z(map);
            objectReader2.mo30291k();
            return rRWebBreadcrumbEvent;
        }

        /* JADX INFO: renamed from: c */
        public final void m32389c(RRWebBreadcrumbEvent rRWebBreadcrumbEvent, ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                if (strMo30286a0.equals("payload")) {
                    m32390d(rRWebBreadcrumbEvent, objectReader2, iLogger);
                } else if (strMo30286a0.equals("tag")) {
                    String strMo30282P = objectReader2.mo30282P();
                    if (strMo30282P == null) {
                        strMo30282P = "";
                    }
                    rRWebBreadcrumbEvent.f35699j = strMo30282P;
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                }
            }
            rRWebBreadcrumbEvent.m32383v(concurrentHashMap);
            objectReader2.mo30291k();
        }

        /* JADX INFO: renamed from: d */
        public final void m32390d(RRWebBreadcrumbEvent rRWebBreadcrumbEvent, ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "data":
                        Map mapM32706d = CollectionUtils.m32706d((Map) objectReader2.mo30297y0());
                        if (mapM32706d == null) {
                            break;
                        } else {
                            rRWebBreadcrumbEvent.f35705p = mapM32706d;
                            break;
                        }
                        break;
                    case "type":
                        rRWebBreadcrumbEvent.f35701l = objectReader2.mo30282P();
                        break;
                    case "category":
                        rRWebBreadcrumbEvent.f35702m = objectReader2.mo30282P();
                        break;
                    case "timestamp":
                        rRWebBreadcrumbEvent.f35700k = objectReader2.mo30281O();
                        break;
                    case "level":
                        try {
                            rRWebBreadcrumbEvent.f35704o = new SentryLevel.a().mo30073a(objectReader2, iLogger);
                            break;
                        } catch (Exception e10) {
                            iLogger.mo30035a(SentryLevel.DEBUG, e10, "Error when deserializing SentryLevel", new Object[0]);
                            break;
                        }
                        break;
                    case "message":
                        rRWebBreadcrumbEvent.f35703n = objectReader2.mo30282P();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        break;
                }
            }
            rRWebBreadcrumbEvent.m32386y(concurrentHashMap);
            objectReader2.mo30291k();
        }
    }

    public RRWebBreadcrumbEvent() {
        super(RRWebEventType.Custom);
        this.f35699j = "breadcrumb";
    }

    /* JADX INFO: renamed from: n */
    public String m32375n() {
        return this.f35702m;
    }

    /* JADX INFO: renamed from: o */
    public Map<String, Object> m32376o() {
        return this.f35705p;
    }

    /* JADX INFO: renamed from: p */
    public final void m32377p(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n("tag").mo30302c(this.f35699j);
        objectWriter2.mo30313n("payload");
        m32378q(objectWriter2, iLogger);
        Map<String, Object> map = this.f35708s;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35708s.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    /* JADX INFO: renamed from: q */
    public final void m32378q(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35701l != null) {
            objectWriter2.mo30313n("type").mo30302c(this.f35701l);
        }
        objectWriter2.mo30313n("timestamp").mo30306g(iLogger, BigDecimal.valueOf(this.f35700k));
        if (this.f35702m != null) {
            objectWriter2.mo30313n("category").mo30302c(this.f35702m);
        }
        if (this.f35703n != null) {
            objectWriter2.mo30313n("message").mo30302c(this.f35703n);
        }
        if (this.f35704o != null) {
            objectWriter2.mo30313n("level").mo30306g(iLogger, this.f35704o);
        }
        if (this.f35705p != null) {
            objectWriter2.mo30313n("data").mo30306g(iLogger, this.f35705p);
        }
        Map<String, Object> map = this.f35707r;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35707r.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    /* JADX INFO: renamed from: r */
    public void m32379r(double d10) {
        this.f35700k = d10;
    }

    /* JADX INFO: renamed from: s */
    public void m32380s(String str) {
        this.f35701l = str;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        new RRWebEvent.b().m32398a(this, objectWriter2, iLogger);
        objectWriter2.mo30313n("data");
        m32377p(objectWriter2, iLogger);
        Map<String, Object> map = this.f35706q;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35706q.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    /* JADX INFO: renamed from: t */
    public void m32381t(String str) {
        this.f35702m = str;
    }

    /* JADX INFO: renamed from: u */
    public void m32382u(Map<String, Object> map) {
        this.f35705p = map == null ? null : new ConcurrentHashMap(map);
    }

    /* JADX INFO: renamed from: v */
    public void m32383v(Map<String, Object> map) {
        this.f35708s = map;
    }

    /* JADX INFO: renamed from: w */
    public void m32384w(SentryLevel sentryLevel) {
        this.f35704o = sentryLevel;
    }

    /* JADX INFO: renamed from: x */
    public void m32385x(String str) {
        this.f35703n = str;
    }

    /* JADX INFO: renamed from: y */
    public void m32386y(Map<String, Object> map) {
        this.f35707r = map;
    }

    /* JADX INFO: renamed from: z */
    public void m32387z(Map<String, Object> map) {
        this.f35706q = map;
    }
}
