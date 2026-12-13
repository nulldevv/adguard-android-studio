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
/* JADX INFO: loaded from: classes3.dex */
public final class RRWebMetaEvent extends RRWebEvent implements JsonSerializable3 {

    /* JADX INFO: renamed from: j */
    public String f35729j;

    /* JADX INFO: renamed from: k */
    public int f35730k;

    /* JADX INFO: renamed from: l */
    public int f35731l;

    /* JADX INFO: renamed from: m */
    public Map<String, Object> f35732m;

    /* JADX INFO: renamed from: n */
    public Map<String, Object> f35733n;

    /* JADX INFO: renamed from: io.sentry.rrweb.g$a */
    /* JADX INFO: compiled from: RRWebMetaEvent.java */
    public static final class a implements JsonDeserializer2<RRWebMetaEvent> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RRWebMetaEvent mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            RRWebMetaEvent rRWebMetaEvent = new RRWebMetaEvent();
            RRWebEvent.a aVar = new RRWebEvent.a();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                if (strMo30286a0.equals("data")) {
                    m32451c(rRWebMetaEvent, objectReader2, iLogger);
                } else if (!aVar.m32397a(rRWebMetaEvent, strMo30286a0, objectReader2, iLogger)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo30284T(iLogger, map, strMo30286a0);
                }
            }
            rRWebMetaEvent.m32448m(map);
            objectReader2.mo30291k();
            return rRWebMetaEvent;
        }

        /* JADX INFO: renamed from: c */
        public final void m32451c(RRWebMetaEvent rRWebMetaEvent, ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "height":
                        Integer numMo30298z = objectReader2.mo30298z();
                        rRWebMetaEvent.f35730k = numMo30298z != null ? numMo30298z.intValue() : 0;
                        break;
                    case "href":
                        String strMo30282P = objectReader2.mo30282P();
                        if (strMo30282P == null) {
                            strMo30282P = "";
                        }
                        rRWebMetaEvent.f35729j = strMo30282P;
                        break;
                    case "width":
                        Integer numMo30298z2 = objectReader2.mo30298z();
                        rRWebMetaEvent.f35731l = numMo30298z2 != null ? numMo30298z2.intValue() : 0;
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        break;
                }
            }
            rRWebMetaEvent.m32446k(concurrentHashMap);
            objectReader2.mo30291k();
        }
    }

    public RRWebMetaEvent() {
        super(RRWebEventType.Meta);
        this.f35729j = "";
    }

    /* JADX INFO: renamed from: j */
    private void m32445j(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n("href").mo30302c(this.f35729j);
        objectWriter2.mo30313n("height").mo30300a(this.f35730k);
        objectWriter2.mo30313n("width").mo30300a(this.f35731l);
        Map<String, Object> map = this.f35732m;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35732m.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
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
        return this.f35730k == rRWebMetaEvent.f35730k && this.f35731l == rRWebMetaEvent.f35731l && Objects.m32752a(this.f35729j, rRWebMetaEvent.f35729j);
    }

    @Override // io.sentry.rrweb.RRWebEvent
    public int hashCode() {
        return Objects.m32753b(Integer.valueOf(super.hashCode()), this.f35729j, Integer.valueOf(this.f35730k), Integer.valueOf(this.f35731l));
    }

    /* JADX INFO: renamed from: k */
    public void m32446k(Map<String, Object> map) {
        this.f35733n = map;
    }

    /* JADX INFO: renamed from: l */
    public void m32447l(int i10) {
        this.f35730k = i10;
    }

    /* JADX INFO: renamed from: m */
    public void m32448m(Map<String, Object> map) {
        this.f35732m = map;
    }

    /* JADX INFO: renamed from: n */
    public void m32449n(int i10) {
        this.f35731l = i10;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        new RRWebEvent.b().m32398a(this, objectWriter2, iLogger);
        objectWriter2.mo30313n("data");
        m32445j(objectWriter2, iLogger);
        objectWriter2.mo30310k();
    }
}
