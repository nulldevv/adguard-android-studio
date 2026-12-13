package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.util.CollectionUtils;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.rrweb.h, reason: use source file name */
/* JADX INFO: compiled from: RRWebSpanEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public final class RRWebSpanEvent extends RRWebEvent implements JsonSerializable3 {

    /* JADX INFO: renamed from: j */
    public String f15882j;

    /* JADX INFO: renamed from: k */
    public String f15883k;

    /* JADX INFO: renamed from: l */
    public String f15884l;

    /* JADX INFO: renamed from: m */
    public double f15885m;

    /* JADX INFO: renamed from: n */
    public double f15886n;

    /* JADX INFO: renamed from: o */
    public Map<String, Object> f15887o;

    /* JADX INFO: renamed from: p */
    public Map<String, Object> f15888p;

    /* JADX INFO: renamed from: q */
    public Map<String, Object> f15889q;

    /* JADX INFO: renamed from: r */
    public Map<String, Object> f15890r;

    /* JADX INFO: renamed from: io.sentry.rrweb.h$a */
    /* JADX INFO: compiled from: RRWebSpanEvent.java */
    public static final class a implements JsonDeserializer2<RRWebSpanEvent> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RRWebSpanEvent mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            RRWebSpanEvent rRWebSpanEvent = new RRWebSpanEvent();
            RRWebEvent.a aVar = new RRWebEvent.a();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                if (strMo16104Z.equals("data")) {
                    m18289c(rRWebSpanEvent, objectReader2, iLogger);
                } else if (!aVar.m18217a(rRWebSpanEvent, strMo16104Z, objectReader2, iLogger)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo16102V(iLogger, map, strMo16104Z);
                }
            }
            rRWebSpanEvent.m18287v(map);
            objectReader2.mo16109j();
            return rRWebSpanEvent;
        }

        /* JADX INFO: renamed from: c */
        public final void m18289c(RRWebSpanEvent rRWebSpanEvent, ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                if (strMo16104Z.equals("payload")) {
                    m18290d(rRWebSpanEvent, objectReader2, iLogger);
                } else if (strMo16104Z.equals("tag")) {
                    String strMo16100P = objectReader2.mo16100P();
                    if (strMo16100P == null) {
                        strMo16100P = "";
                    }
                    rRWebSpanEvent.f15882j = strMo16100P;
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                }
            }
            rRWebSpanEvent.m18281p(concurrentHashMap);
            objectReader2.mo16109j();
        }

        /* JADX INFO: renamed from: d */
        public final void m18290d(RRWebSpanEvent rRWebSpanEvent, ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "description":
                        rRWebSpanEvent.f15884l = objectReader2.mo16100P();
                        break;
                    case "endTimestamp":
                        rRWebSpanEvent.f15886n = objectReader2.mo16099O();
                        break;
                    case "startTimestamp":
                        rRWebSpanEvent.f15885m = objectReader2.mo16099O();
                        break;
                    case "op":
                        rRWebSpanEvent.f15883k = objectReader2.mo16100P();
                        break;
                    case "data":
                        Map mapM18526d = CollectionUtils.m18526d((Map) objectReader2.mo16115w0());
                        if (mapM18526d == null) {
                            break;
                        } else {
                            rRWebSpanEvent.f15887o = mapM18526d;
                            break;
                        }
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        break;
                }
            }
            rRWebSpanEvent.m18285t(concurrentHashMap);
            objectReader2.mo16109j();
        }
    }

    public RRWebSpanEvent() {
        super(RRWebEventType.Custom);
        this.f15882j = "performanceSpan";
    }

    /* JADX INFO: renamed from: m */
    private void m18278m(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n("tag").mo16122c(this.f15882j);
        objectWriter2.mo16133n("payload");
        m18279n(objectWriter2, iLogger);
        Map<String, Object> map = this.f15890r;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15890r.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    /* JADX INFO: renamed from: n */
    private void m18279n(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15883k != null) {
            objectWriter2.mo16133n("op").mo16122c(this.f15883k);
        }
        if (this.f15884l != null) {
            objectWriter2.mo16133n("description").mo16122c(this.f15884l);
        }
        objectWriter2.mo16133n("startTimestamp").mo16126g(iLogger, BigDecimal.valueOf(this.f15885m));
        objectWriter2.mo16133n("endTimestamp").mo16126g(iLogger, BigDecimal.valueOf(this.f15886n));
        if (this.f15887o != null) {
            objectWriter2.mo16133n("data").mo16126g(iLogger, this.f15887o);
        }
        Map<String, Object> map = this.f15889q;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15889q.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    /* JADX INFO: renamed from: o */
    public void m18280o(Map<String, Object> map) {
        this.f15887o = map == null ? null : new ConcurrentHashMap(map);
    }

    /* JADX INFO: renamed from: p */
    public void m18281p(Map<String, Object> map) {
        this.f15890r = map;
    }

    /* JADX INFO: renamed from: q */
    public void m18282q(String str) {
        this.f15884l = str;
    }

    /* JADX INFO: renamed from: r */
    public void m18283r(double d9) {
        this.f15886n = d9;
    }

    /* JADX INFO: renamed from: s */
    public void m18284s(String str) {
        this.f15883k = str;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        new RRWebEvent.b().m18218a(this, objectWriter2, iLogger);
        objectWriter2.mo16133n("data");
        m18278m(objectWriter2, iLogger);
        Map<String, Object> map = this.f15888p;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15888p.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    /* JADX INFO: renamed from: t */
    public void m18285t(Map<String, Object> map) {
        this.f15889q = map;
    }

    /* JADX INFO: renamed from: u */
    public void m18286u(double d9) {
        this.f15885m = d9;
    }

    /* JADX INFO: renamed from: v */
    public void m18287v(Map<String, Object> map) {
        this.f15888p = map;
    }
}
