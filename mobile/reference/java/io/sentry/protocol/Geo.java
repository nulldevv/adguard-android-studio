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
/* JADX INFO: loaded from: classes3.dex */
public final class Geo implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f35519e;

    /* JADX INFO: renamed from: i */
    public String f35520i;

    /* JADX INFO: renamed from: j */
    public String f35521j;

    /* JADX INFO: renamed from: k */
    public Map<String, Object> f35522k;

    /* JADX INFO: renamed from: io.sentry.protocol.f$a */
    /* JADX INFO: compiled from: Geo.java */
    public static final class a implements JsonDeserializer2<Geo> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Geo mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            Geo geo = new Geo();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "region":
                        geo.f35521j = objectReader2.mo30282P();
                        break;
                    case "city":
                        geo.f35519e = objectReader2.mo30282P();
                        break;
                    case "country_code":
                        geo.f35520i = objectReader2.mo30282P();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        break;
                }
            }
            geo.m32077d(concurrentHashMap);
            objectReader2.mo30291k();
            return geo;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m32077d(Map<String, Object> map) {
        this.f35522k = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35519e != null) {
            objectWriter2.mo30313n("city").mo30302c(this.f35519e);
        }
        if (this.f35520i != null) {
            objectWriter2.mo30313n("country_code").mo30302c(this.f35520i);
        }
        if (this.f35521j != null) {
            objectWriter2.mo30313n("region").mo30302c(this.f35521j);
        }
        Map<String, Object> map = this.f35522k;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35522k.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }
}
