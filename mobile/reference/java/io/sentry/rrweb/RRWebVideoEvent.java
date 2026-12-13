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
/* JADX INFO: loaded from: classes3.dex */
public final class RRWebVideoEvent extends RRWebEvent implements JsonSerializable3 {

    /* JADX INFO: renamed from: j */
    public String f35743j;

    /* JADX INFO: renamed from: k */
    public int f35744k;

    /* JADX INFO: renamed from: l */
    public long f35745l;

    /* JADX INFO: renamed from: m */
    public long f35746m;

    /* JADX INFO: renamed from: n */
    public String f35747n;

    /* JADX INFO: renamed from: o */
    public String f35748o;

    /* JADX INFO: renamed from: p */
    public int f35749p;

    /* JADX INFO: renamed from: q */
    public int f35750q;

    /* JADX INFO: renamed from: r */
    public int f35751r;

    /* JADX INFO: renamed from: s */
    public String f35752s;

    /* JADX INFO: renamed from: t */
    public int f35753t;

    /* JADX INFO: renamed from: u */
    public int f35754u;

    /* JADX INFO: renamed from: v */
    public int f35755v;

    /* JADX INFO: renamed from: w */
    public Map<String, Object> f35756w;

    /* JADX INFO: renamed from: x */
    public Map<String, Object> f35757x;

    /* JADX INFO: renamed from: y */
    public Map<String, Object> f35758y;

    /* JADX INFO: renamed from: io.sentry.rrweb.i$a */
    /* JADX INFO: compiled from: RRWebVideoEvent.java */
    public static final class a implements JsonDeserializer2<RRWebVideoEvent> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RRWebVideoEvent mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            RRWebVideoEvent rRWebVideoEvent = new RRWebVideoEvent();
            RRWebEvent.a aVar = new RRWebEvent.a();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                if (strMo30286a0.equals("data")) {
                    m32499c(rRWebVideoEvent, objectReader2, iLogger);
                } else if (!aVar.m32397a(rRWebVideoEvent, strMo30286a0, objectReader2, iLogger)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo30284T(iLogger, map, strMo30286a0);
                }
            }
            rRWebVideoEvent.m32491F(map);
            objectReader2.mo30291k();
            return rRWebVideoEvent;
        }

        /* JADX INFO: renamed from: c */
        public final void m32499c(RRWebVideoEvent rRWebVideoEvent, ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                if (strMo30286a0.equals("payload")) {
                    m32500d(rRWebVideoEvent, objectReader2, iLogger);
                } else if (strMo30286a0.equals("tag")) {
                    String strMo30282P = objectReader2.mo30282P();
                    if (strMo30282P == null) {
                        strMo30282P = "";
                    }
                    rRWebVideoEvent.f35743j = strMo30282P;
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                }
            }
            rRWebVideoEvent.m32493v(concurrentHashMap);
            objectReader2.mo30291k();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: d */
        public final void m32500d(RRWebVideoEvent rRWebVideoEvent, ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                byte b10 = -1;
                switch (strMo30286a0.hashCode()) {
                    case -1992012396:
                        if (strMo30286a0.equals("duration")) {
                            b10 = 0;
                        }
                        break;
                    case -1627805778:
                        if (strMo30286a0.equals("segmentId")) {
                            b10 = 1;
                        }
                        break;
                    case -1221029593:
                        if (strMo30286a0.equals("height")) {
                            b10 = 2;
                        }
                        break;
                    case -410956671:
                        if (strMo30286a0.equals("container")) {
                            b10 = 3;
                        }
                        break;
                    case -296512606:
                        if (strMo30286a0.equals("frameCount")) {
                            b10 = 4;
                        }
                        break;
                    case 115029:
                        if (strMo30286a0.equals("top")) {
                            b10 = 5;
                        }
                        break;
                    case 3317767:
                        if (strMo30286a0.equals("left")) {
                            b10 = 6;
                        }
                        break;
                    case 3530753:
                        if (strMo30286a0.equals("size")) {
                            b10 = 7;
                        }
                        break;
                    case 113126854:
                        if (strMo30286a0.equals("width")) {
                            b10 = 8;
                        }
                        break;
                    case 545057773:
                        if (strMo30286a0.equals("frameRate")) {
                            b10 = 9;
                        }
                        break;
                    case 1711222099:
                        if (strMo30286a0.equals("encoding")) {
                            b10 = 10;
                        }
                        break;
                    case 2135109831:
                        if (strMo30286a0.equals("frameRateType")) {
                            b10 = 11;
                        }
                        break;
                }
                switch (b10) {
                    case 0:
                        rRWebVideoEvent.f35746m = objectReader2.mo30276B0();
                        break;
                    case 1:
                        rRWebVideoEvent.f35744k = objectReader2.mo30288e0();
                        break;
                    case 2:
                        Integer numMo30298z = objectReader2.mo30298z();
                        rRWebVideoEvent.f35749p = numMo30298z != null ? numMo30298z.intValue() : 0;
                        break;
                    case 3:
                        String strMo30282P = objectReader2.mo30282P();
                        rRWebVideoEvent.f35748o = strMo30282P != null ? strMo30282P : "";
                        break;
                    case 4:
                        Integer numMo30298z2 = objectReader2.mo30298z();
                        rRWebVideoEvent.f35751r = numMo30298z2 != null ? numMo30298z2.intValue() : 0;
                        break;
                    case 5:
                        Integer numMo30298z3 = objectReader2.mo30298z();
                        rRWebVideoEvent.f35755v = numMo30298z3 != null ? numMo30298z3.intValue() : 0;
                        break;
                    case 6:
                        Integer numMo30298z4 = objectReader2.mo30298z();
                        rRWebVideoEvent.f35754u = numMo30298z4 != null ? numMo30298z4.intValue() : 0;
                        break;
                    case 7:
                        Long lMo30277F = objectReader2.mo30277F();
                        rRWebVideoEvent.f35745l = lMo30277F == null ? 0L : lMo30277F.longValue();
                        break;
                    case 8:
                        Integer numMo30298z5 = objectReader2.mo30298z();
                        rRWebVideoEvent.f35750q = numMo30298z5 != null ? numMo30298z5.intValue() : 0;
                        break;
                    case 9:
                        Integer numMo30298z6 = objectReader2.mo30298z();
                        rRWebVideoEvent.f35753t = numMo30298z6 != null ? numMo30298z6.intValue() : 0;
                        break;
                    case 10:
                        String strMo30282P2 = objectReader2.mo30282P();
                        rRWebVideoEvent.f35747n = strMo30282P2 != null ? strMo30282P2 : "";
                        break;
                    case 11:
                        String strMo30282P3 = objectReader2.mo30282P();
                        rRWebVideoEvent.f35752s = strMo30282P3 != null ? strMo30282P3 : "";
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        break;
                }
            }
            rRWebVideoEvent.m32487B(concurrentHashMap);
            objectReader2.mo30291k();
        }
    }

    public RRWebVideoEvent() {
        super(RRWebEventType.Custom);
        this.f35747n = "h264";
        this.f35748o = "mp4";
        this.f35752s = "constant";
        this.f35743j = "video";
    }

    /* JADX INFO: renamed from: t */
    private void m32484t(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n("tag").mo30302c(this.f35743j);
        objectWriter2.mo30313n("payload");
        m32485u(objectWriter2, iLogger);
        Map<String, Object> map = this.f35758y;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35758y.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    /* JADX INFO: renamed from: u */
    private void m32485u(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n("segmentId").mo30300a(this.f35744k);
        objectWriter2.mo30313n("size").mo30300a(this.f35745l);
        objectWriter2.mo30313n("duration").mo30300a(this.f35746m);
        objectWriter2.mo30313n("encoding").mo30302c(this.f35747n);
        objectWriter2.mo30313n("container").mo30302c(this.f35748o);
        objectWriter2.mo30313n("height").mo30300a(this.f35749p);
        objectWriter2.mo30313n("width").mo30300a(this.f35750q);
        objectWriter2.mo30313n("frameCount").mo30300a(this.f35751r);
        objectWriter2.mo30313n("frameRate").mo30300a(this.f35753t);
        objectWriter2.mo30313n("frameRateType").mo30302c(this.f35752s);
        objectWriter2.mo30313n("left").mo30300a(this.f35754u);
        objectWriter2.mo30313n("top").mo30300a(this.f35755v);
        Map<String, Object> map = this.f35757x;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35757x.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    /* JADX INFO: renamed from: A */
    public void m32486A(int i10) {
        this.f35754u = i10;
    }

    /* JADX INFO: renamed from: B */
    public void m32487B(Map<String, Object> map) {
        this.f35757x = map;
    }

    /* JADX INFO: renamed from: C */
    public void m32488C(int i10) {
        this.f35744k = i10;
    }

    /* JADX INFO: renamed from: D */
    public void m32489D(long j10) {
        this.f35745l = j10;
    }

    /* JADX INFO: renamed from: E */
    public void m32490E(int i10) {
        this.f35755v = i10;
    }

    /* JADX INFO: renamed from: F */
    public void m32491F(Map<String, Object> map) {
        this.f35756w = map;
    }

    /* JADX INFO: renamed from: G */
    public void m32492G(int i10) {
        this.f35750q = i10;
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
        return this.f35744k == rRWebVideoEvent.f35744k && this.f35745l == rRWebVideoEvent.f35745l && this.f35746m == rRWebVideoEvent.f35746m && this.f35749p == rRWebVideoEvent.f35749p && this.f35750q == rRWebVideoEvent.f35750q && this.f35751r == rRWebVideoEvent.f35751r && this.f35753t == rRWebVideoEvent.f35753t && this.f35754u == rRWebVideoEvent.f35754u && this.f35755v == rRWebVideoEvent.f35755v && Objects.m32752a(this.f35743j, rRWebVideoEvent.f35743j) && Objects.m32752a(this.f35747n, rRWebVideoEvent.f35747n) && Objects.m32752a(this.f35748o, rRWebVideoEvent.f35748o) && Objects.m32752a(this.f35752s, rRWebVideoEvent.f35752s);
    }

    @Override // io.sentry.rrweb.RRWebEvent
    public int hashCode() {
        return Objects.m32753b(Integer.valueOf(super.hashCode()), this.f35743j, Integer.valueOf(this.f35744k), Long.valueOf(this.f35745l), Long.valueOf(this.f35746m), this.f35747n, this.f35748o, Integer.valueOf(this.f35749p), Integer.valueOf(this.f35750q), Integer.valueOf(this.f35751r), this.f35752s, Integer.valueOf(this.f35753t), Integer.valueOf(this.f35754u), Integer.valueOf(this.f35755v));
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        new RRWebEvent.b().m32398a(this, objectWriter2, iLogger);
        objectWriter2.mo30313n("data");
        m32484t(objectWriter2, iLogger);
        Map<String, Object> map = this.f35756w;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35756w.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    /* JADX INFO: renamed from: v */
    public void m32493v(Map<String, Object> map) {
        this.f35758y = map;
    }

    /* JADX INFO: renamed from: w */
    public void m32494w(long j10) {
        this.f35746m = j10;
    }

    /* JADX INFO: renamed from: x */
    public void m32495x(int i10) {
        this.f35751r = i10;
    }

    /* JADX INFO: renamed from: y */
    public void m32496y(int i10) {
        this.f35753t = i10;
    }

    /* JADX INFO: renamed from: z */
    public void m32497z(int i10) {
        this.f35749p = i10;
    }
}
