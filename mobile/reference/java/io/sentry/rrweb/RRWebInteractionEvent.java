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
/* JADX INFO: loaded from: classes3.dex */
public final class RRWebInteractionEvent extends RRWebIncrementalSnapshotEvent implements JsonSerializable3 {

    /* JADX INFO: renamed from: k */
    public b f35712k;

    /* JADX INFO: renamed from: l */
    public int f35713l;

    /* JADX INFO: renamed from: m */
    public float f35714m;

    /* JADX INFO: renamed from: n */
    public float f35715n;

    /* JADX INFO: renamed from: o */
    public int f35716o;

    /* JADX INFO: renamed from: p */
    public int f35717p;

    /* JADX INFO: renamed from: q */
    public Map<String, Object> f35718q;

    /* JADX INFO: renamed from: r */
    public Map<String, Object> f35719r;

    /* JADX INFO: renamed from: io.sentry.rrweb.e$a */
    /* JADX INFO: compiled from: RRWebInteractionEvent.java */
    public static final class a implements JsonDeserializer2<RRWebInteractionEvent> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RRWebInteractionEvent mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            RRWebInteractionEvent rRWebInteractionEvent = new RRWebInteractionEvent();
            RRWebEvent.a aVar = new RRWebEvent.a();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                if (strMo30286a0.equals("data")) {
                    m32420c(rRWebInteractionEvent, objectReader2, iLogger);
                } else if (!aVar.m32397a(rRWebInteractionEvent, strMo30286a0, objectReader2, iLogger)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo30284T(iLogger, map, strMo30286a0);
                }
            }
            rRWebInteractionEvent.m32416t(map);
            objectReader2.mo30291k();
            return rRWebInteractionEvent;
        }

        /* JADX INFO: renamed from: c */
        public final void m32420c(RRWebInteractionEvent rRWebInteractionEvent, ObjectReader2 objectReader2, ILogger iLogger) {
            RRWebIncrementalSnapshotEvent.a aVar = new RRWebIncrementalSnapshotEvent.a();
            objectReader2.mo30292m();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "x":
                        rRWebInteractionEvent.f35714m = objectReader2.mo30280M();
                        break;
                    case "y":
                        rRWebInteractionEvent.f35715n = objectReader2.mo30280M();
                        break;
                    case "id":
                        rRWebInteractionEvent.f35713l = objectReader2.mo30288e0();
                        break;
                    case "type":
                        rRWebInteractionEvent.f35712k = (b) objectReader2.mo30294q0(iLogger, new b.a());
                        break;
                    case "pointerType":
                        rRWebInteractionEvent.f35716o = objectReader2.mo30288e0();
                        break;
                    case "pointerId":
                        rRWebInteractionEvent.f35717p = objectReader2.mo30288e0();
                        break;
                    default:
                        if (!aVar.m32402a(rRWebInteractionEvent, strMo30286a0, objectReader2, iLogger)) {
                            if (map == null) {
                                map = new HashMap();
                            }
                            objectReader2.mo30284T(iLogger, map, strMo30286a0);
                            break;
                        } else {
                            break;
                        }
                        break;
                }
            }
            rRWebInteractionEvent.m32412p(map);
            objectReader2.mo30291k();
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
            public b mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
                return b.values()[objectReader2.mo30288e0()];
            }
        }

        @Override // io.sentry.JsonSerializable3
        public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
            objectWriter2.mo30300a(ordinal());
        }
    }

    public RRWebInteractionEvent() {
        super(RRWebIncrementalSnapshotEvent.b.MouseInteraction);
        this.f35716o = 2;
    }

    /* JADX INFO: renamed from: o */
    private void m32411o(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        new RRWebIncrementalSnapshotEvent.c().m32404a(this, objectWriter2, iLogger);
        objectWriter2.mo30313n("type").mo30306g(iLogger, this.f35712k);
        objectWriter2.mo30313n("id").mo30300a(this.f35713l);
        objectWriter2.mo30313n("x").mo30301b(this.f35714m);
        objectWriter2.mo30313n("y").mo30301b(this.f35715n);
        objectWriter2.mo30313n("pointerType").mo30300a(this.f35716o);
        objectWriter2.mo30313n("pointerId").mo30300a(this.f35717p);
        Map<String, Object> map = this.f35719r;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35719r.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    /* JADX INFO: renamed from: p */
    public void m32412p(Map<String, Object> map) {
        this.f35719r = map;
    }

    /* JADX INFO: renamed from: q */
    public void m32413q(int i10) {
        this.f35713l = i10;
    }

    /* JADX INFO: renamed from: r */
    public void m32414r(b bVar) {
        this.f35712k = bVar;
    }

    /* JADX INFO: renamed from: s */
    public void m32415s(int i10) {
        this.f35717p = i10;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        new RRWebEvent.b().m32398a(this, objectWriter2, iLogger);
        objectWriter2.mo30313n("data");
        m32411o(objectWriter2, iLogger);
        Map<String, Object> map = this.f35718q;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35718q.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    /* JADX INFO: renamed from: t */
    public void m32416t(Map<String, Object> map) {
        this.f35718q = map;
    }

    /* JADX INFO: renamed from: u */
    public void m32417u(float f10) {
        this.f35714m = f10;
    }

    /* JADX INFO: renamed from: v */
    public void m32418v(float f10) {
        this.f35715n = f10;
    }
}
