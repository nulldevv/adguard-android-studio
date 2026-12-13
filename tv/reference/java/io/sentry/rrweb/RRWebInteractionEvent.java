package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.rrweb.e, reason: use source file name */
/* JADX INFO: compiled from: RRWebInteractionEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public final class RRWebInteractionEvent extends RRWebIncrementalSnapshotEvent implements JsonSerializable3 {

    /* JADX INFO: renamed from: k */
    public b f15860k;

    /* JADX INFO: renamed from: l */
    public int f15861l;

    /* JADX INFO: renamed from: m */
    public float f15862m;

    /* JADX INFO: renamed from: n */
    public float f15863n;

    /* JADX INFO: renamed from: o */
    public int f15864o;

    /* JADX INFO: renamed from: p */
    public int f15865p;

    /* JADX INFO: renamed from: q */
    public Map<String, Object> f15866q;

    /* JADX INFO: renamed from: r */
    public Map<String, Object> f15867r;

    /* JADX INFO: renamed from: io.sentry.rrweb.e$a */
    /* JADX INFO: compiled from: RRWebInteractionEvent.java */
    public static final class a implements JsonDeserializer2<RRWebInteractionEvent> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RRWebInteractionEvent mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            RRWebInteractionEvent rRWebInteractionEvent = new RRWebInteractionEvent();
            RRWebEvent.a aVar = new RRWebEvent.a();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                if (strMo16104Z.equals("data")) {
                    m18240c(rRWebInteractionEvent, objectReader2, iLogger);
                } else if (!aVar.m18217a(rRWebInteractionEvent, strMo16104Z, objectReader2, iLogger)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo16102V(iLogger, map, strMo16104Z);
                }
            }
            rRWebInteractionEvent.m18236t(map);
            objectReader2.mo16109j();
            return rRWebInteractionEvent;
        }

        /* JADX INFO: renamed from: c */
        public final void m18240c(RRWebInteractionEvent rRWebInteractionEvent, ObjectReader2 objectReader2, ILogger iLogger) {
            RRWebIncrementalSnapshotEvent.a aVar = new RRWebIncrementalSnapshotEvent.a();
            objectReader2.mo16110l();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "x":
                        rRWebInteractionEvent.f15862m = objectReader2.mo16098M();
                        break;
                    case "y":
                        rRWebInteractionEvent.f15863n = objectReader2.mo16098M();
                        break;
                    case "id":
                        rRWebInteractionEvent.f15861l = objectReader2.mo16106e0();
                        break;
                    case "type":
                        rRWebInteractionEvent.f15860k = (b) objectReader2.mo16112p0(iLogger, new b.a());
                        break;
                    case "pointerType":
                        rRWebInteractionEvent.f15864o = objectReader2.mo16106e0();
                        break;
                    case "pointerId":
                        rRWebInteractionEvent.f15865p = objectReader2.mo16106e0();
                        break;
                    default:
                        if (!aVar.m18222a(rRWebInteractionEvent, strMo16104Z, objectReader2, iLogger)) {
                            if (map == null) {
                                map = new HashMap();
                            }
                            objectReader2.mo16102V(iLogger, map, strMo16104Z);
                            break;
                        } else {
                            break;
                        }
                        break;
                }
            }
            rRWebInteractionEvent.m18232p(map);
            objectReader2.mo16109j();
        }
    }

    /* JADX INFO: renamed from: io.sentry.rrweb.e$b */
    /* JADX INFO: compiled from: RRWebInteractionEvent.java */
    public enum b implements JsonSerializable3 {
        MouseUp,
        MouseDown,
        Click,
        ContextMenu,
        DblClick,
        Focus,
        Blur,
        TouchStart,
        TouchMove_Departed,
        TouchEnd,
        TouchCancel;

        /* JADX INFO: renamed from: io.sentry.rrweb.e$b$a */
        /* JADX INFO: compiled from: RRWebInteractionEvent.java */
        public static final class a implements JsonDeserializer2<b> {
            @Override // io.sentry.JsonDeserializer2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
                return b.values()[objectReader2.mo16106e0()];
            }
        }

        @Override // io.sentry.JsonSerializable3
        public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
            objectWriter2.mo16120a(ordinal());
        }
    }

    public RRWebInteractionEvent() {
        super(RRWebIncrementalSnapshotEvent.b.MouseInteraction);
        this.f15864o = 2;
    }

    /* JADX INFO: renamed from: o */
    private void m18231o(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        new RRWebIncrementalSnapshotEvent.c().m18224a(this, objectWriter2, iLogger);
        objectWriter2.mo16133n("type").mo16126g(iLogger, this.f15860k);
        objectWriter2.mo16133n("id").mo16120a(this.f15861l);
        objectWriter2.mo16133n("x").mo16121b(this.f15862m);
        objectWriter2.mo16133n("y").mo16121b(this.f15863n);
        objectWriter2.mo16133n("pointerType").mo16120a(this.f15864o);
        objectWriter2.mo16133n("pointerId").mo16120a(this.f15865p);
        Map<String, Object> map = this.f15867r;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15867r.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    /* JADX INFO: renamed from: p */
    public void m18232p(Map<String, Object> map) {
        this.f15867r = map;
    }

    /* JADX INFO: renamed from: q */
    public void m18233q(int i9) {
        this.f15861l = i9;
    }

    /* JADX INFO: renamed from: r */
    public void m18234r(b bVar) {
        this.f15860k = bVar;
    }

    /* JADX INFO: renamed from: s */
    public void m18235s(int i9) {
        this.f15865p = i9;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        new RRWebEvent.b().m18218a(this, objectWriter2, iLogger);
        objectWriter2.mo16133n("data");
        m18231o(objectWriter2, iLogger);
        Map<String, Object> map = this.f15866q;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15866q.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    /* JADX INFO: renamed from: t */
    public void m18236t(Map<String, Object> map) {
        this.f15866q = map;
    }

    /* JADX INFO: renamed from: u */
    public void m18237u(float f9) {
        this.f15862m = f9;
    }

    /* JADX INFO: renamed from: v */
    public void m18238v(float f9) {
        this.f15863n = f9;
    }
}
