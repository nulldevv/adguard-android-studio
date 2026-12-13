package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.rrweb.f, reason: use source file name */
/* JADX INFO: compiled from: RRWebInteractionMoveEvent.java */
/* JADX INFO: loaded from: classes3.dex */
public final class RRWebInteractionMoveEvent extends RRWebIncrementalSnapshotEvent implements JsonSerializable3 {

    /* JADX INFO: renamed from: k */
    public int f35720k;

    /* JADX INFO: renamed from: l */
    public List<b> f35721l;

    /* JADX INFO: renamed from: m */
    public Map<String, Object> f35722m;

    /* JADX INFO: renamed from: n */
    public Map<String, Object> f35723n;

    /* JADX INFO: renamed from: io.sentry.rrweb.f$a */
    /* JADX INFO: compiled from: RRWebInteractionMoveEvent.java */
    public static final class a implements JsonDeserializer2<RRWebInteractionMoveEvent> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RRWebInteractionMoveEvent mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            RRWebInteractionMoveEvent rRWebInteractionMoveEvent = new RRWebInteractionMoveEvent();
            RRWebEvent.a aVar = new RRWebEvent.a();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                if (strMo30286a0.equals("data")) {
                    m32430c(rRWebInteractionMoveEvent, objectReader2, iLogger);
                } else if (!aVar.m32397a(rRWebInteractionMoveEvent, strMo30286a0, objectReader2, iLogger)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo30284T(iLogger, map, strMo30286a0);
                }
            }
            rRWebInteractionMoveEvent.m32428o(map);
            objectReader2.mo30291k();
            return rRWebInteractionMoveEvent;
        }

        /* JADX INFO: renamed from: c */
        public final void m32430c(RRWebInteractionMoveEvent rRWebInteractionMoveEvent, ObjectReader2 objectReader2, ILogger iLogger) {
            RRWebIncrementalSnapshotEvent.a aVar = new RRWebIncrementalSnapshotEvent.a();
            objectReader2.mo30292m();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                if (strMo30286a0.equals("pointerId")) {
                    rRWebInteractionMoveEvent.f35720k = objectReader2.mo30288e0();
                } else if (strMo30286a0.equals("positions")) {
                    rRWebInteractionMoveEvent.f35721l = objectReader2.mo30278H0(iLogger, new b.a());
                } else if (!aVar.m32402a(rRWebInteractionMoveEvent, strMo30286a0, objectReader2, iLogger)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo30284T(iLogger, map, strMo30286a0);
                }
            }
            rRWebInteractionMoveEvent.m32425l(map);
            objectReader2.mo30291k();
        }
    }

    /* JADX INFO: renamed from: io.sentry.rrweb.f$b */
    /* JADX INFO: compiled from: RRWebInteractionMoveEvent.java */
    public static final class b implements JsonSerializable3 {

        /* JADX INFO: renamed from: e */
        public int f35724e;

        /* JADX INFO: renamed from: i */
        public float f35725i;

        /* JADX INFO: renamed from: j */
        public float f35726j;

        /* JADX INFO: renamed from: k */
        public long f35727k;

        /* JADX INFO: renamed from: l */
        public Map<String, Object> f35728l;

        /* JADX INFO: renamed from: io.sentry.rrweb.f$b$a */
        /* JADX INFO: compiled from: RRWebInteractionMoveEvent.java */
        public static final class a implements JsonDeserializer2<b> {
            @Override // io.sentry.JsonDeserializer2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
                objectReader2.mo30292m();
                b bVar = new b();
                HashMap map = null;
                while (objectReader2.peek() == JsonToken2.NAME) {
                    String strMo30286a0 = objectReader2.mo30286a0();
                    strMo30286a0.hashCode();
                    switch (strMo30286a0) {
                        case "x":
                            bVar.f35725i = objectReader2.mo30280M();
                            break;
                        case "y":
                            bVar.f35726j = objectReader2.mo30280M();
                            break;
                        case "id":
                            bVar.f35724e = objectReader2.mo30288e0();
                            break;
                        case "timeOffset":
                            bVar.f35727k = objectReader2.mo30276B0();
                            break;
                        default:
                            if (map == null) {
                                map = new HashMap();
                            }
                            objectReader2.mo30284T(iLogger, map, strMo30286a0);
                            break;
                    }
                }
                bVar.m32438h(map);
                objectReader2.mo30291k();
                return bVar;
            }
        }

        /* JADX INFO: renamed from: e */
        public long m32435e() {
            return this.f35727k;
        }

        /* JADX INFO: renamed from: f */
        public void m32436f(int i10) {
            this.f35724e = i10;
        }

        /* JADX INFO: renamed from: g */
        public void m32437g(long j10) {
            this.f35727k = j10;
        }

        /* JADX INFO: renamed from: h */
        public void m32438h(Map<String, Object> map) {
            this.f35728l = map;
        }

        /* JADX INFO: renamed from: i */
        public void m32439i(float f10) {
            this.f35725i = f10;
        }

        /* JADX INFO: renamed from: j */
        public void m32440j(float f10) {
            this.f35726j = f10;
        }

        @Override // io.sentry.JsonSerializable3
        public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
            objectWriter2.mo30312m();
            objectWriter2.mo30313n("id").mo30300a(this.f35724e);
            objectWriter2.mo30313n("x").mo30301b(this.f35725i);
            objectWriter2.mo30313n("y").mo30301b(this.f35726j);
            objectWriter2.mo30313n("timeOffset").mo30300a(this.f35727k);
            Map<String, Object> map = this.f35728l;
            if (map != null) {
                for (String str : map.keySet()) {
                    Object obj = this.f35728l.get(str);
                    objectWriter2.mo30313n(str);
                    objectWriter2.mo30306g(iLogger, obj);
                }
            }
            objectWriter2.mo30310k();
        }
    }

    public RRWebInteractionMoveEvent() {
        super(RRWebIncrementalSnapshotEvent.b.TouchMove);
    }

    /* JADX INFO: renamed from: k */
    private void m32424k(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        new RRWebIncrementalSnapshotEvent.c().m32404a(this, objectWriter2, iLogger);
        List<b> list = this.f35721l;
        if (list != null && !list.isEmpty()) {
            objectWriter2.mo30313n("positions").mo30306g(iLogger, this.f35721l);
        }
        objectWriter2.mo30313n("pointerId").mo30300a(this.f35720k);
        Map<String, Object> map = this.f35723n;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35723n.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    /* JADX INFO: renamed from: l */
    public void m32425l(Map<String, Object> map) {
        this.f35723n = map;
    }

    /* JADX INFO: renamed from: m */
    public void m32426m(int i10) {
        this.f35720k = i10;
    }

    /* JADX INFO: renamed from: n */
    public void m32427n(List<b> list) {
        this.f35721l = list;
    }

    /* JADX INFO: renamed from: o */
    public void m32428o(Map<String, Object> map) {
        this.f35722m = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        new RRWebEvent.b().m32398a(this, objectWriter2, iLogger);
        objectWriter2.mo30313n("data");
        m32424k(objectWriter2, iLogger);
        Map<String, Object> map = this.f35722m;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35722m.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }
}
