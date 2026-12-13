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
/* JADX INFO: loaded from: classes2.dex */
public final class RRWebBreadcrumbEvent extends RRWebEvent implements JsonSerializable3 {

    /* JADX INFO: renamed from: j */
    public String f15847j;

    /* JADX INFO: renamed from: k */
    public double f15848k;

    /* JADX INFO: renamed from: l */
    public String f15849l;

    /* JADX INFO: renamed from: m */
    public String f15850m;

    /* JADX INFO: renamed from: n */
    public String f15851n;

    /* JADX INFO: renamed from: o */
    public SentryLevel f15852o;

    /* JADX INFO: renamed from: p */
    public Map<String, Object> f15853p;

    /* JADX INFO: renamed from: q */
    public Map<String, Object> f15854q;

    /* JADX INFO: renamed from: r */
    public Map<String, Object> f15855r;

    /* JADX INFO: renamed from: s */
    public Map<String, Object> f15856s;

    /* JADX INFO: renamed from: io.sentry.rrweb.a$a */
    /* JADX INFO: compiled from: RRWebBreadcrumbEvent.java */
    public static final class a implements JsonDeserializer2<RRWebBreadcrumbEvent> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RRWebBreadcrumbEvent mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            RRWebBreadcrumbEvent rRWebBreadcrumbEvent = new RRWebBreadcrumbEvent();
            RRWebEvent.a aVar = new RRWebEvent.a();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                if (strMo16104Z.equals("data")) {
                    m18209c(rRWebBreadcrumbEvent, objectReader2, iLogger);
                } else if (!aVar.m18217a(rRWebBreadcrumbEvent, strMo16104Z, objectReader2, iLogger)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo16102V(iLogger, map, strMo16104Z);
                }
            }
            rRWebBreadcrumbEvent.m18207z(map);
            objectReader2.mo16109j();
            return rRWebBreadcrumbEvent;
        }

        /* JADX INFO: renamed from: c */
        public final void m18209c(RRWebBreadcrumbEvent rRWebBreadcrumbEvent, ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                if (strMo16104Z.equals("payload")) {
                    m18210d(rRWebBreadcrumbEvent, objectReader2, iLogger);
                } else if (strMo16104Z.equals("tag")) {
                    String strMo16100P = objectReader2.mo16100P();
                    if (strMo16100P == null) {
                        strMo16100P = "";
                    }
                    rRWebBreadcrumbEvent.f15847j = strMo16100P;
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                }
            }
            rRWebBreadcrumbEvent.m18203v(concurrentHashMap);
            objectReader2.mo16109j();
        }

        /* JADX INFO: renamed from: d */
        public final void m18210d(RRWebBreadcrumbEvent rRWebBreadcrumbEvent, ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "data":
                        Map mapM18526d = CollectionUtils.m18526d((Map) objectReader2.mo16115w0());
                        if (mapM18526d == null) {
                            break;
                        } else {
                            rRWebBreadcrumbEvent.f15853p = mapM18526d;
                            break;
                        }
                        break;
                    case "type":
                        rRWebBreadcrumbEvent.f15849l = objectReader2.mo16100P();
                        break;
                    case "category":
                        rRWebBreadcrumbEvent.f15850m = objectReader2.mo16100P();
                        break;
                    case "timestamp":
                        rRWebBreadcrumbEvent.f15848k = objectReader2.mo16099O();
                        break;
                    case "level":
                        try {
                            rRWebBreadcrumbEvent.f15852o = new SentryLevel.a().mo15893a(objectReader2, iLogger);
                            break;
                        } catch (Exception e9) {
                            iLogger.mo15855a(SentryLevel.DEBUG, e9, "Error when deserializing SentryLevel", new Object[0]);
                            break;
                        }
                        break;
                    case "message":
                        rRWebBreadcrumbEvent.f15851n = objectReader2.mo16100P();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        break;
                }
            }
            rRWebBreadcrumbEvent.m18206y(concurrentHashMap);
            objectReader2.mo16109j();
        }
    }

    public RRWebBreadcrumbEvent() {
        super(RRWebEventType.Custom);
        this.f15847j = "breadcrumb";
    }

    /* JADX INFO: renamed from: n */
    public String m18195n() {
        return this.f15850m;
    }

    /* JADX INFO: renamed from: o */
    public Map<String, Object> m18196o() {
        return this.f15853p;
    }

    /* JADX INFO: renamed from: p */
    public final void m18197p(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n("tag").mo16122c(this.f15847j);
        objectWriter2.mo16133n("payload");
        m18198q(objectWriter2, iLogger);
        Map<String, Object> map = this.f15856s;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15856s.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    /* JADX INFO: renamed from: q */
    public final void m18198q(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15849l != null) {
            objectWriter2.mo16133n("type").mo16122c(this.f15849l);
        }
        objectWriter2.mo16133n("timestamp").mo16126g(iLogger, BigDecimal.valueOf(this.f15848k));
        if (this.f15850m != null) {
            objectWriter2.mo16133n("category").mo16122c(this.f15850m);
        }
        if (this.f15851n != null) {
            objectWriter2.mo16133n("message").mo16122c(this.f15851n);
        }
        if (this.f15852o != null) {
            objectWriter2.mo16133n("level").mo16126g(iLogger, this.f15852o);
        }
        if (this.f15853p != null) {
            objectWriter2.mo16133n("data").mo16126g(iLogger, this.f15853p);
        }
        Map<String, Object> map = this.f15855r;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15855r.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    /* JADX INFO: renamed from: r */
    public void m18199r(double d9) {
        this.f15848k = d9;
    }

    /* JADX INFO: renamed from: s */
    public void m18200s(String str) {
        this.f15849l = str;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        new RRWebEvent.b().m18218a(this, objectWriter2, iLogger);
        objectWriter2.mo16133n("data");
        m18197p(objectWriter2, iLogger);
        Map<String, Object> map = this.f15854q;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15854q.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    /* JADX INFO: renamed from: t */
    public void m18201t(String str) {
        this.f15850m = str;
    }

    /* JADX INFO: renamed from: u */
    public void m18202u(Map<String, Object> map) {
        this.f15853p = map == null ? null : new ConcurrentHashMap(map);
    }

    /* JADX INFO: renamed from: v */
    public void m18203v(Map<String, Object> map) {
        this.f15856s = map;
    }

    /* JADX INFO: renamed from: w */
    public void m18204w(SentryLevel sentryLevel) {
        this.f15852o = sentryLevel;
    }

    /* JADX INFO: renamed from: x */
    public void m18205x(String str) {
        this.f15851n = str;
    }

    /* JADX INFO: renamed from: y */
    public void m18206y(Map<String, Object> map) {
        this.f15855r = map;
    }

    /* JADX INFO: renamed from: z */
    public void m18207z(Map<String, Object> map) {
        this.f15854q = map;
    }
}
