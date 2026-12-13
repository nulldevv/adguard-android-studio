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
/* JADX INFO: loaded from: classes3.dex */
public final class RRWebSpanEvent extends RRWebEvent implements JsonSerializable3 {

    /* JADX INFO: renamed from: j */
    public String f35734j;

    /* JADX INFO: renamed from: k */
    public String f35735k;

    /* JADX INFO: renamed from: l */
    public String f35736l;

    /* JADX INFO: renamed from: m */
    public double f35737m;

    /* JADX INFO: renamed from: n */
    public double f35738n;

    /* JADX INFO: renamed from: o */
    public Map<String, Object> f35739o;

    /* JADX INFO: renamed from: p */
    public Map<String, Object> f35740p;

    /* JADX INFO: renamed from: q */
    public Map<String, Object> f35741q;

    /* JADX INFO: renamed from: r */
    public Map<String, Object> f35742r;

    /* JADX INFO: renamed from: io.sentry.rrweb.h$a */
    /* JADX INFO: compiled from: RRWebSpanEvent.java */
    public static final class a implements JsonDeserializer2<RRWebSpanEvent> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RRWebSpanEvent mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            RRWebSpanEvent rRWebSpanEvent = new RRWebSpanEvent();
            RRWebEvent.a aVar = new RRWebEvent.a();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                if (strMo30286a0.equals("data")) {
                    m32469c(rRWebSpanEvent, objectReader2, iLogger);
                } else if (!aVar.m32397a(rRWebSpanEvent, strMo30286a0, objectReader2, iLogger)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo30284T(iLogger, map, strMo30286a0);
                }
            }
            rRWebSpanEvent.m32467v(map);
            objectReader2.mo30291k();
            return rRWebSpanEvent;
        }

        /* JADX INFO: renamed from: c */
        public final void m32469c(RRWebSpanEvent rRWebSpanEvent, ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                if (strMo30286a0.equals("payload")) {
                    m32470d(rRWebSpanEvent, objectReader2, iLogger);
                } else if (strMo30286a0.equals("tag")) {
                    String strMo30282P = objectReader2.mo30282P();
                    if (strMo30282P == null) {
                        strMo30282P = "";
                    }
                    rRWebSpanEvent.f35734j = strMo30282P;
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                }
            }
            rRWebSpanEvent.m32461p(concurrentHashMap);
            objectReader2.mo30291k();
        }

        /* JADX INFO: renamed from: d */
        public final void m32470d(RRWebSpanEvent rRWebSpanEvent, ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "description":
                        rRWebSpanEvent.f35736l = objectReader2.mo30282P();
                        break;
                    case "endTimestamp":
                        rRWebSpanEvent.f35738n = objectReader2.mo30281O();
                        break;
                    case "startTimestamp":
                        rRWebSpanEvent.f35737m = objectReader2.mo30281O();
                        break;
                    case "op":
                        rRWebSpanEvent.f35735k = objectReader2.mo30282P();
                        break;
                    case "data":
                        Map mapM32706d = CollectionUtils.m32706d((Map) objectReader2.mo30297y0());
                        if (mapM32706d == null) {
                            break;
                        } else {
                            rRWebSpanEvent.f35739o = mapM32706d;
                            break;
                        }
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        break;
                }
            }
            rRWebSpanEvent.m32465t(concurrentHashMap);
            objectReader2.mo30291k();
        }
    }

    public RRWebSpanEvent() {
        super(RRWebEventType.Custom);
        this.f35734j = "performanceSpan";
    }

    /* JADX INFO: renamed from: m */
    private void m32458m(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n("tag").mo30302c(this.f35734j);
        objectWriter2.mo30313n("payload");
        m32459n(objectWriter2, iLogger);
        Map<String, Object> map = this.f35742r;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35742r.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    /* JADX INFO: renamed from: n */
    private void m32459n(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35735k != null) {
            objectWriter2.mo30313n("op").mo30302c(this.f35735k);
        }
        if (this.f35736l != null) {
            objectWriter2.mo30313n("description").mo30302c(this.f35736l);
        }
        objectWriter2.mo30313n("startTimestamp").mo30306g(iLogger, BigDecimal.valueOf(this.f35737m));
        objectWriter2.mo30313n("endTimestamp").mo30306g(iLogger, BigDecimal.valueOf(this.f35738n));
        if (this.f35739o != null) {
            objectWriter2.mo30313n("data").mo30306g(iLogger, this.f35739o);
        }
        Map<String, Object> map = this.f35741q;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35741q.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    /* JADX INFO: renamed from: o */
    public void m32460o(Map<String, Object> map) {
        this.f35739o = map == null ? null : new ConcurrentHashMap(map);
    }

    /* JADX INFO: renamed from: p */
    public void m32461p(Map<String, Object> map) {
        this.f35742r = map;
    }

    /* JADX INFO: renamed from: q */
    public void m32462q(String str) {
        this.f35736l = str;
    }

    /* JADX INFO: renamed from: r */
    public void m32463r(double d10) {
        this.f35738n = d10;
    }

    /* JADX INFO: renamed from: s */
    public void m32464s(String str) {
        this.f35735k = str;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        new RRWebEvent.b().m32398a(this, objectWriter2, iLogger);
        objectWriter2.mo30313n("data");
        m32458m(objectWriter2, iLogger);
        Map<String, Object> map = this.f35740p;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35740p.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    /* JADX INFO: renamed from: t */
    public void m32465t(Map<String, Object> map) {
        this.f35741q = map;
    }

    /* JADX INFO: renamed from: u */
    public void m32466u(double d10) {
        this.f35737m = d10;
    }

    /* JADX INFO: renamed from: v */
    public void m32467v(Map<String, Object> map) {
        this.f35740p = map;
    }
}
