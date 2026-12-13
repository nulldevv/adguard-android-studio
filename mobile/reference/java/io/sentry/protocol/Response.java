package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.util.CollectionUtils;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.n, reason: use source file name */
/* JADX INFO: compiled from: Response.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Response implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f35574e;

    /* JADX INFO: renamed from: i */
    public Map<String, String> f35575i;

    /* JADX INFO: renamed from: j */
    public Integer f35576j;

    /* JADX INFO: renamed from: k */
    public Long f35577k;

    /* JADX INFO: renamed from: l */
    public Object f35578l;

    /* JADX INFO: renamed from: m */
    public Map<String, Object> f35579m;

    /* JADX INFO: renamed from: io.sentry.protocol.n$a */
    /* JADX INFO: compiled from: Response.java */
    public static final class a implements JsonDeserializer2<Response> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Response mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            Response response = new Response();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "status_code":
                        response.f35576j = objectReader2.mo30298z();
                        break;
                    case "data":
                        response.f35578l = objectReader2.mo30297y0();
                        break;
                    case "headers":
                        Map map = (Map) objectReader2.mo30297y0();
                        if (map == null) {
                            break;
                        } else {
                            response.f35575i = CollectionUtils.m32706d(map);
                            break;
                        }
                        break;
                    case "cookies":
                        response.f35574e = objectReader2.mo30282P();
                        break;
                    case "body_size":
                        response.f35577k = objectReader2.mo30277F();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        break;
                }
            }
            response.m32150f(concurrentHashMap);
            objectReader2.mo30291k();
            return response;
        }
    }

    public Response() {
    }

    /* JADX INFO: renamed from: f */
    public void m32150f(Map<String, Object> map) {
        this.f35579m = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35574e != null) {
            objectWriter2.mo30313n("cookies").mo30302c(this.f35574e);
        }
        if (this.f35575i != null) {
            objectWriter2.mo30313n("headers").mo30306g(iLogger, this.f35575i);
        }
        if (this.f35576j != null) {
            objectWriter2.mo30313n("status_code").mo30306g(iLogger, this.f35576j);
        }
        if (this.f35577k != null) {
            objectWriter2.mo30313n("body_size").mo30306g(iLogger, this.f35577k);
        }
        if (this.f35578l != null) {
            objectWriter2.mo30313n("data").mo30306g(iLogger, this.f35578l);
        }
        Map<String, Object> map = this.f35579m;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35579m.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    public Response(Response response) {
        this.f35574e = response.f35574e;
        this.f35575i = CollectionUtils.m32706d(response.f35575i);
        this.f35579m = CollectionUtils.m32706d(response.f35579m);
        this.f35576j = response.f35576j;
        this.f35577k = response.f35577k;
        this.f35578l = response.f35578l;
    }
}
