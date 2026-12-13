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
/* JADX INFO: loaded from: classes2.dex */
public final class RRWebInteractionMoveEvent extends RRWebIncrementalSnapshotEvent implements JsonSerializable3 {

    /* JADX INFO: renamed from: k */
    public int f15868k;

    /* JADX INFO: renamed from: l */
    public List<b> f15869l;

    /* JADX INFO: renamed from: m */
    public Map<String, Object> f15870m;

    /* JADX INFO: renamed from: n */
    public Map<String, Object> f15871n;

    /* JADX INFO: renamed from: io.sentry.rrweb.f$a */
    /* JADX INFO: compiled from: RRWebInteractionMoveEvent.java */
    public static final class a implements JsonDeserializer2<RRWebInteractionMoveEvent> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RRWebInteractionMoveEvent mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            RRWebInteractionMoveEvent rRWebInteractionMoveEvent = new RRWebInteractionMoveEvent();
            RRWebEvent.a aVar = new RRWebEvent.a();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                if (strMo16104Z.equals("data")) {
                    m18250c(rRWebInteractionMoveEvent, objectReader2, iLogger);
                } else if (!aVar.m18217a(rRWebInteractionMoveEvent, strMo16104Z, objectReader2, iLogger)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo16102V(iLogger, map, strMo16104Z);
                }
            }
            rRWebInteractionMoveEvent.m18248o(map);
            objectReader2.mo16109j();
            return rRWebInteractionMoveEvent;
        }

        /* JADX INFO: renamed from: c */
        public final void m18250c(RRWebInteractionMoveEvent rRWebInteractionMoveEvent, ObjectReader2 objectReader2, ILogger iLogger) {
            RRWebIncrementalSnapshotEvent.a aVar = new RRWebIncrementalSnapshotEvent.a();
            objectReader2.mo16110l();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                if (strMo16104Z.equals("pointerId")) {
                    rRWebInteractionMoveEvent.f15868k = objectReader2.mo16106e0();
                } else if (strMo16104Z.equals("positions")) {
                    rRWebInteractionMoveEvent.f15869l = objectReader2.mo16095C0(iLogger, new b.a());
                } else if (!aVar.m18222a(rRWebInteractionMoveEvent, strMo16104Z, objectReader2, iLogger)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo16102V(iLogger, map, strMo16104Z);
                }
            }
            rRWebInteractionMoveEvent.m18245l(map);
            objectReader2.mo16109j();
        }
    }

    /* JADX INFO: renamed from: io.sentry.rrweb.f$b */
    /* JADX INFO: compiled from: RRWebInteractionMoveEvent.java */
    public static final class b implements JsonSerializable3 {

        /* JADX INFO: renamed from: e */
        public int f15872e;

        /* JADX INFO: renamed from: i */
        public float f15873i;

        /* JADX INFO: renamed from: j */
        public float f15874j;

        /* JADX INFO: renamed from: k */
        public long f15875k;

        /* JADX INFO: renamed from: l */
        public Map<String, Object> f15876l;

        /* JADX INFO: renamed from: io.sentry.rrweb.f$b$a */
        /* JADX INFO: compiled from: RRWebInteractionMoveEvent.java */
        public static final class a implements JsonDeserializer2<b> {
            @Override // io.sentry.JsonDeserializer2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
                objectReader2.mo16110l();
                b bVar = new b();
                HashMap map = null;
                while (objectReader2.peek() == JsonToken2.NAME) {
                    String strMo16104Z = objectReader2.mo16104Z();
                    strMo16104Z.hashCode();
                    switch (strMo16104Z) {
                        case "x":
                            bVar.f15873i = objectReader2.mo16098M();
                            break;
                        case "y":
                            bVar.f15874j = objectReader2.mo16098M();
                            break;
                        case "id":
                            bVar.f15872e = objectReader2.mo16106e0();
                            break;
                        case "timeOffset":
                            bVar.f15875k = objectReader2.mo16116x0();
                            break;
                        default:
                            if (map == null) {
                                map = new HashMap();
                            }
                            objectReader2.mo16102V(iLogger, map, strMo16104Z);
                            break;
                    }
                }
                bVar.m18258h(map);
                objectReader2.mo16109j();
                return bVar;
            }
        }

        /* JADX INFO: renamed from: e */
        public long m18255e() {
            return this.f15875k;
        }

        /* JADX INFO: renamed from: f */
        public void m18256f(int i9) {
            this.f15872e = i9;
        }

        /* JADX INFO: renamed from: g */
        public void m18257g(long j9) {
            this.f15875k = j9;
        }

        /* JADX INFO: renamed from: h */
        public void m18258h(Map<String, Object> map) {
            this.f15876l = map;
        }

        /* JADX INFO: renamed from: i */
        public void m18259i(float f9) {
            this.f15873i = f9;
        }

        /* JADX INFO: renamed from: j */
        public void m18260j(float f9) {
            this.f15874j = f9;
        }

        @Override // io.sentry.JsonSerializable3
        public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
            objectWriter2.mo16131l();
            objectWriter2.mo16133n("id").mo16120a(this.f15872e);
            objectWriter2.mo16133n("x").mo16121b(this.f15873i);
            objectWriter2.mo16133n("y").mo16121b(this.f15874j);
            objectWriter2.mo16133n("timeOffset").mo16120a(this.f15875k);
            Map<String, Object> map = this.f15876l;
            if (map != null) {
                for (String str : map.keySet()) {
                    Object obj = this.f15876l.get(str);
                    objectWriter2.mo16133n(str);
                    objectWriter2.mo16126g(iLogger, obj);
                }
            }
            objectWriter2.mo16129j();
        }
    }

    public RRWebInteractionMoveEvent() {
        super(RRWebIncrementalSnapshotEvent.b.TouchMove);
    }

    /* JADX INFO: renamed from: k */
    private void m18244k(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        new RRWebIncrementalSnapshotEvent.c().m18224a(this, objectWriter2, iLogger);
        List<b> list = this.f15869l;
        if (list != null && !list.isEmpty()) {
            objectWriter2.mo16133n("positions").mo16126g(iLogger, this.f15869l);
        }
        objectWriter2.mo16133n("pointerId").mo16120a(this.f15868k);
        Map<String, Object> map = this.f15871n;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15871n.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    /* JADX INFO: renamed from: l */
    public void m18245l(Map<String, Object> map) {
        this.f15871n = map;
    }

    /* JADX INFO: renamed from: m */
    public void m18246m(int i9) {
        this.f15868k = i9;
    }

    /* JADX INFO: renamed from: n */
    public void m18247n(List<b> list) {
        this.f15869l = list;
    }

    /* JADX INFO: renamed from: o */
    public void m18248o(Map<String, Object> map) {
        this.f15870m = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        new RRWebEvent.b().m18218a(this, objectWriter2, iLogger);
        objectWriter2.mo16133n("data");
        m18244k(objectWriter2, iLogger);
        Map<String, Object> map = this.f15870m;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15870m.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }
}
