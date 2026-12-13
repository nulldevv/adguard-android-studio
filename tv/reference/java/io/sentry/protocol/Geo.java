package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.f, reason: use source file name */
/* JADX INFO: compiled from: Geo.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Geo implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f15667e;

    /* JADX INFO: renamed from: i */
    public String f15668i;

    /* JADX INFO: renamed from: j */
    public String f15669j;

    /* JADX INFO: renamed from: k */
    public Map<String, Object> f15670k;

    /* JADX INFO: renamed from: io.sentry.protocol.f$a */
    /* JADX INFO: compiled from: Geo.java */
    public static final class a implements JsonDeserializer2<Geo> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Geo mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            Geo geo = new Geo();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "region":
                        geo.f15669j = objectReader2.mo16100P();
                        break;
                    case "city":
                        geo.f15667e = objectReader2.mo16100P();
                        break;
                    case "country_code":
                        geo.f15668i = objectReader2.mo16100P();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        break;
                }
            }
            geo.m17897d(concurrentHashMap);
            objectReader2.mo16109j();
            return geo;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m17897d(Map<String, Object> map) {
        this.f15670k = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15667e != null) {
            objectWriter2.mo16133n("city").mo16122c(this.f15667e);
        }
        if (this.f15668i != null) {
            objectWriter2.mo16133n("country_code").mo16122c(this.f15668i);
        }
        if (this.f15669j != null) {
            objectWriter2.mo16133n("region").mo16122c(this.f15669j);
        }
        Map<String, Object> map = this.f15670k;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15670k.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }
}
