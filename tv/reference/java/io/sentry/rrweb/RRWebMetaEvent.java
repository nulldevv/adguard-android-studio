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

/* JADX INFO: renamed from: io.sentry.rrweb.g, reason: use source file name */
/* JADX INFO: compiled from: RRWebMetaEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public final class RRWebMetaEvent extends RRWebEvent implements JsonSerializable3 {

    /* JADX INFO: renamed from: j */
    public String f15877j;

    /* JADX INFO: renamed from: k */
    public int f15878k;

    /* JADX INFO: renamed from: l */
    public int f15879l;

    /* JADX INFO: renamed from: m */
    public Map<String, Object> f15880m;

    /* JADX INFO: renamed from: n */
    public Map<String, Object> f15881n;

    /* JADX INFO: renamed from: io.sentry.rrweb.g$a */
    /* JADX INFO: compiled from: RRWebMetaEvent.java */
    public static final class a implements JsonDeserializer2<RRWebMetaEvent> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RRWebMetaEvent mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            RRWebMetaEvent rRWebMetaEvent = new RRWebMetaEvent();
            RRWebEvent.a aVar = new RRWebEvent.a();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                if (strMo16104Z.equals("data")) {
                    m18271c(rRWebMetaEvent, objectReader2, iLogger);
                } else if (!aVar.m18217a(rRWebMetaEvent, strMo16104Z, objectReader2, iLogger)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo16102V(iLogger, map, strMo16104Z);
                }
            }
            rRWebMetaEvent.m18268m(map);
            objectReader2.mo16109j();
            return rRWebMetaEvent;
        }

        /* JADX INFO: renamed from: c */
        public final void m18271c(RRWebMetaEvent rRWebMetaEvent, ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "height":
                        Integer numMo16117y = objectReader2.mo16117y();
                        rRWebMetaEvent.f15878k = numMo16117y != null ? numMo16117y.intValue() : 0;
                        break;
                    case "href":
                        String strMo16100P = objectReader2.mo16100P();
                        if (strMo16100P == null) {
                            strMo16100P = "";
                        }
                        rRWebMetaEvent.f15877j = strMo16100P;
                        break;
                    case "width":
                        Integer numMo16117y2 = objectReader2.mo16117y();
                        rRWebMetaEvent.f15879l = numMo16117y2 != null ? numMo16117y2.intValue() : 0;
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        break;
                }
            }
            rRWebMetaEvent.m18266k(concurrentHashMap);
            objectReader2.mo16109j();
        }
    }

    public RRWebMetaEvent() {
        super(RRWebEventType.Meta);
        this.f15877j = "";
    }

    /* JADX INFO: renamed from: j */
    private void m18265j(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n("href").mo16122c(this.f15877j);
        objectWriter2.mo16133n("height").mo16120a(this.f15878k);
        objectWriter2.mo16133n("width").mo16120a(this.f15879l);
        Map<String, Object> map = this.f15880m;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15880m.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    @Override // io.sentry.rrweb.RRWebEvent
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RRWebMetaEvent.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        RRWebMetaEvent rRWebMetaEvent = (RRWebMetaEvent) obj;
        return this.f15878k == rRWebMetaEvent.f15878k && this.f15879l == rRWebMetaEvent.f15879l && Objects.m18572a(this.f15877j, rRWebMetaEvent.f15877j);
    }

    @Override // io.sentry.rrweb.RRWebEvent
    public int hashCode() {
        return Objects.m18573b(Integer.valueOf(super.hashCode()), this.f15877j, Integer.valueOf(this.f15878k), Integer.valueOf(this.f15879l));
    }

    /* JADX INFO: renamed from: k */
    public void m18266k(Map<String, Object> map) {
        this.f15881n = map;
    }

    /* JADX INFO: renamed from: l */
    public void m18267l(int i9) {
        this.f15878k = i9;
    }

    /* JADX INFO: renamed from: m */
    public void m18268m(Map<String, Object> map) {
        this.f15880m = map;
    }

    /* JADX INFO: renamed from: n */
    public void m18269n(int i9) {
        this.f15879l = i9;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        new RRWebEvent.b().m18218a(this, objectWriter2, iLogger);
        objectWriter2.mo16133n("data");
        m18265j(objectWriter2, iLogger);
        objectWriter2.mo16129j();
    }
}
