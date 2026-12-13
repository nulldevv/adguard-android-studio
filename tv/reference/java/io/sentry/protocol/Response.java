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
/* JADX INFO: loaded from: classes2.dex */
public final class Response implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f15722e;

    /* JADX INFO: renamed from: i */
    public Map<String, String> f15723i;

    /* JADX INFO: renamed from: j */
    public Integer f15724j;

    /* JADX INFO: renamed from: k */
    public Long f15725k;

    /* JADX INFO: renamed from: l */
    public Object f15726l;

    /* JADX INFO: renamed from: m */
    public Map<String, Object> f15727m;

    /* JADX INFO: renamed from: io.sentry.protocol.n$a */
    /* JADX INFO: compiled from: Response.java */
    public static final class a implements JsonDeserializer2<Response> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Response mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            Response response = new Response();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "status_code":
                        response.f15724j = objectReader2.mo16117y();
                        break;
                    case "data":
                        response.f15726l = objectReader2.mo16115w0();
                        break;
                    case "headers":
                        Map map = (Map) objectReader2.mo16115w0();
                        if (map == null) {
                            break;
                        } else {
                            response.f15723i = CollectionUtils.m18526d(map);
                            break;
                        }
                        break;
                    case "cookies":
                        response.f15722e = objectReader2.mo16100P();
                        break;
                    case "body_size":
                        response.f15725k = objectReader2.mo16096D();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        break;
                }
            }
            response.m17970f(concurrentHashMap);
            objectReader2.mo16109j();
            return response;
        }
    }

    public Response() {
    }

    /* JADX INFO: renamed from: f */
    public void m17970f(Map<String, Object> map) {
        this.f15727m = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15722e != null) {
            objectWriter2.mo16133n("cookies").mo16122c(this.f15722e);
        }
        if (this.f15723i != null) {
            objectWriter2.mo16133n("headers").mo16126g(iLogger, this.f15723i);
        }
        if (this.f15724j != null) {
            objectWriter2.mo16133n("status_code").mo16126g(iLogger, this.f15724j);
        }
        if (this.f15725k != null) {
            objectWriter2.mo16133n("body_size").mo16126g(iLogger, this.f15725k);
        }
        if (this.f15726l != null) {
            objectWriter2.mo16133n("data").mo16126g(iLogger, this.f15726l);
        }
        Map<String, Object> map = this.f15727m;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15727m.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    public Response(Response response) {
        this.f15722e = response.f15722e;
        this.f15723i = CollectionUtils.m18526d(response.f15723i);
        this.f15727m = CollectionUtils.m18526d(response.f15727m);
        this.f15724j = response.f15724j;
        this.f15725k = response.f15725k;
        this.f15726l = response.f15726l;
    }
}
