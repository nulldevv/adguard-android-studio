package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.rrweb.i, reason: use source file name */
/* JADX INFO: compiled from: RRWebVideoEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public final class RRWebVideoEvent extends RRWebEvent implements JsonSerializable3 {

    /* JADX INFO: renamed from: j */
    public String f15891j;

    /* JADX INFO: renamed from: k */
    public int f15892k;

    /* JADX INFO: renamed from: l */
    public long f15893l;

    /* JADX INFO: renamed from: m */
    public long f15894m;

    /* JADX INFO: renamed from: n */
    public String f15895n;

    /* JADX INFO: renamed from: o */
    public String f15896o;

    /* JADX INFO: renamed from: p */
    public int f15897p;

    /* JADX INFO: renamed from: q */
    public int f15898q;

    /* JADX INFO: renamed from: r */
    public int f15899r;

    /* JADX INFO: renamed from: s */
    public String f15900s;

    /* JADX INFO: renamed from: t */
    public int f15901t;

    /* JADX INFO: renamed from: u */
    public int f15902u;

    /* JADX INFO: renamed from: v */
    public int f15903v;

    /* JADX INFO: renamed from: w */
    public Map<String, Object> f15904w;

    /* JADX INFO: renamed from: x */
    public Map<String, Object> f15905x;

    /* JADX INFO: renamed from: y */
    public Map<String, Object> f15906y;

    /* JADX INFO: renamed from: io.sentry.rrweb.i$a */
    /* JADX INFO: compiled from: RRWebVideoEvent.java */
    public static final class a implements JsonDeserializer2<RRWebVideoEvent> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RRWebVideoEvent mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            RRWebVideoEvent rRWebVideoEvent = new RRWebVideoEvent();
            RRWebEvent.a aVar = new RRWebEvent.a();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                if (strMo16104Z.equals("data")) {
                    m18319c(rRWebVideoEvent, objectReader2, iLogger);
                } else if (!aVar.m18217a(rRWebVideoEvent, strMo16104Z, objectReader2, iLogger)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo16102V(iLogger, map, strMo16104Z);
                }
            }
            rRWebVideoEvent.m18311F(map);
            objectReader2.mo16109j();
            return rRWebVideoEvent;
        }

        /* JADX INFO: renamed from: c */
        public final void m18319c(RRWebVideoEvent rRWebVideoEvent, ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                if (strMo16104Z.equals("payload")) {
                    m18320d(rRWebVideoEvent, objectReader2, iLogger);
                } else if (strMo16104Z.equals("tag")) {
                    String strMo16100P = objectReader2.mo16100P();
                    if (strMo16100P == null) {
                        strMo16100P = "";
                    }
                    rRWebVideoEvent.f15891j = strMo16100P;
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                }
            }
            rRWebVideoEvent.m18313v(concurrentHashMap);
            objectReader2.mo16109j();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: d */
        public final void m18320d(RRWebVideoEvent rRWebVideoEvent, ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                byte b9 = -1;
                switch (strMo16104Z.hashCode()) {
                    case -1992012396:
                        if (strMo16104Z.equals("duration")) {
                            b9 = 0;
                        }
                        break;
                    case -1627805778:
                        if (strMo16104Z.equals("segmentId")) {
                            b9 = 1;
                        }
                        break;
                    case -1221029593:
                        if (strMo16104Z.equals("height")) {
                            b9 = 2;
                        }
                        break;
                    case -410956671:
                        if (strMo16104Z.equals("container")) {
                            b9 = 3;
                        }
                        break;
                    case -296512606:
                        if (strMo16104Z.equals("frameCount")) {
                            b9 = 4;
                        }
                        break;
                    case 115029:
                        if (strMo16104Z.equals("top")) {
                            b9 = 5;
                        }
                        break;
                    case 3317767:
                        if (strMo16104Z.equals("left")) {
                            b9 = 6;
                        }
                        break;
                    case 3530753:
                        if (strMo16104Z.equals("size")) {
                            b9 = 7;
                        }
                        break;
                    case 113126854:
                        if (strMo16104Z.equals("width")) {
                            b9 = 8;
                        }
                        break;
                    case 545057773:
                        if (strMo16104Z.equals("frameRate")) {
                            b9 = 9;
                        }
                        break;
                    case 1711222099:
                        if (strMo16104Z.equals("encoding")) {
                            b9 = 10;
                        }
                        break;
                    case 2135109831:
                        if (strMo16104Z.equals("frameRateType")) {
                            b9 = 11;
                        }
                        break;
                }
                switch (b9) {
                    case 0:
                        rRWebVideoEvent.f15894m = objectReader2.mo16116x0();
                        break;
                    case 1:
                        rRWebVideoEvent.f15892k = objectReader2.mo16106e0();
                        break;
                    case 2:
                        Integer numMo16117y = objectReader2.mo16117y();
                        rRWebVideoEvent.f15897p = numMo16117y != null ? numMo16117y.intValue() : 0;
                        break;
                    case 3:
                        String strMo16100P = objectReader2.mo16100P();
                        rRWebVideoEvent.f15896o = strMo16100P != null ? strMo16100P : "";
                        break;
                    case 4:
                        Integer numMo16117y2 = objectReader2.mo16117y();
                        rRWebVideoEvent.f15899r = numMo16117y2 != null ? numMo16117y2.intValue() : 0;
                        break;
                    case 5:
                        Integer numMo16117y3 = objectReader2.mo16117y();
                        rRWebVideoEvent.f15903v = numMo16117y3 != null ? numMo16117y3.intValue() : 0;
                        break;
                    case 6:
                        Integer numMo16117y4 = objectReader2.mo16117y();
                        rRWebVideoEvent.f15902u = numMo16117y4 != null ? numMo16117y4.intValue() : 0;
                        break;
                    case 7:
                        Long lMo16096D = objectReader2.mo16096D();
                        rRWebVideoEvent.f15893l = lMo16096D == null ? 0L : lMo16096D.longValue();
                        break;
                    case 8:
                        Integer numMo16117y5 = objectReader2.mo16117y();
                        rRWebVideoEvent.f15898q = numMo16117y5 != null ? numMo16117y5.intValue() : 0;
                        break;
                    case 9:
                        Integer numMo16117y6 = objectReader2.mo16117y();
                        rRWebVideoEvent.f15901t = numMo16117y6 != null ? numMo16117y6.intValue() : 0;
                        break;
                    case 10:
                        String strMo16100P2 = objectReader2.mo16100P();
                        rRWebVideoEvent.f15895n = strMo16100P2 != null ? strMo16100P2 : "";
                        break;
                    case 11:
                        String strMo16100P3 = objectReader2.mo16100P();
                        rRWebVideoEvent.f15900s = strMo16100P3 != null ? strMo16100P3 : "";
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        break;
                }
            }
            rRWebVideoEvent.m18307B(concurrentHashMap);
            objectReader2.mo16109j();
        }
    }

    public RRWebVideoEvent() {
        super(RRWebEventType.Custom);
        this.f15895n = "h264";
        this.f15896o = "mp4";
        this.f15900s = "constant";
        this.f15891j = "video";
    }

    /* JADX INFO: renamed from: t */
    private void m18304t(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n("tag").mo16122c(this.f15891j);
        objectWriter2.mo16133n("payload");
        m18305u(objectWriter2, iLogger);
        Map<String, Object> map = this.f15906y;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15906y.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    /* JADX INFO: renamed from: u */
    private void m18305u(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n("segmentId").mo16120a(this.f15892k);
        objectWriter2.mo16133n("size").mo16120a(this.f15893l);
        objectWriter2.mo16133n("duration").mo16120a(this.f15894m);
        objectWriter2.mo16133n("encoding").mo16122c(this.f15895n);
        objectWriter2.mo16133n("container").mo16122c(this.f15896o);
        objectWriter2.mo16133n("height").mo16120a(this.f15897p);
        objectWriter2.mo16133n("width").mo16120a(this.f15898q);
        objectWriter2.mo16133n("frameCount").mo16120a(this.f15899r);
        objectWriter2.mo16133n("frameRate").mo16120a(this.f15901t);
        objectWriter2.mo16133n("frameRateType").mo16122c(this.f15900s);
        objectWriter2.mo16133n("left").mo16120a(this.f15902u);
        objectWriter2.mo16133n("top").mo16120a(this.f15903v);
        Map<String, Object> map = this.f15905x;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15905x.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    /* JADX INFO: renamed from: A */
    public void m18306A(int i9) {
        this.f15902u = i9;
    }

    /* JADX INFO: renamed from: B */
    public void m18307B(Map<String, Object> map) {
        this.f15905x = map;
    }

    /* JADX INFO: renamed from: C */
    public void m18308C(int i9) {
        this.f15892k = i9;
    }

    /* JADX INFO: renamed from: D */
    public void m18309D(long j9) {
        this.f15893l = j9;
    }

    /* JADX INFO: renamed from: E */
    public void m18310E(int i9) {
        this.f15903v = i9;
    }

    /* JADX INFO: renamed from: F */
    public void m18311F(Map<String, Object> map) {
        this.f15904w = map;
    }

    /* JADX INFO: renamed from: G */
    public void m18312G(int i9) {
        this.f15898q = i9;
    }

    @Override // io.sentry.rrweb.RRWebEvent
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RRWebVideoEvent.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        RRWebVideoEvent rRWebVideoEvent = (RRWebVideoEvent) obj;
        return this.f15892k == rRWebVideoEvent.f15892k && this.f15893l == rRWebVideoEvent.f15893l && this.f15894m == rRWebVideoEvent.f15894m && this.f15897p == rRWebVideoEvent.f15897p && this.f15898q == rRWebVideoEvent.f15898q && this.f15899r == rRWebVideoEvent.f15899r && this.f15901t == rRWebVideoEvent.f15901t && this.f15902u == rRWebVideoEvent.f15902u && this.f15903v == rRWebVideoEvent.f15903v && Objects.m18572a(this.f15891j, rRWebVideoEvent.f15891j) && Objects.m18572a(this.f15895n, rRWebVideoEvent.f15895n) && Objects.m18572a(this.f15896o, rRWebVideoEvent.f15896o) && Objects.m18572a(this.f15900s, rRWebVideoEvent.f15900s);
    }

    @Override // io.sentry.rrweb.RRWebEvent
    public int hashCode() {
        return Objects.m18573b(Integer.valueOf(super.hashCode()), this.f15891j, Integer.valueOf(this.f15892k), Long.valueOf(this.f15893l), Long.valueOf(this.f15894m), this.f15895n, this.f15896o, Integer.valueOf(this.f15897p), Integer.valueOf(this.f15898q), Integer.valueOf(this.f15899r), this.f15900s, Integer.valueOf(this.f15901t), Integer.valueOf(this.f15902u), Integer.valueOf(this.f15903v));
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        new RRWebEvent.b().m18218a(this, objectWriter2, iLogger);
        objectWriter2.mo16133n("data");
        m18304t(objectWriter2, iLogger);
        Map<String, Object> map = this.f15904w;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15904w.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    /* JADX INFO: renamed from: v */
    public void m18313v(Map<String, Object> map) {
        this.f15906y = map;
    }

    /* JADX INFO: renamed from: w */
    public void m18314w(long j9) {
        this.f15894m = j9;
    }

    /* JADX INFO: renamed from: x */
    public void m18315x(int i9) {
        this.f15899r = i9;
    }

    /* JADX INFO: renamed from: y */
    public void m18316y(int i9) {
        this.f15901t = i9;
    }

    /* JADX INFO: renamed from: z */
    public void m18317z(int i9) {
        this.f15897p = i9;
    }
}
