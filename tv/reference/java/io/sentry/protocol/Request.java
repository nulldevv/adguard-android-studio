package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.util.CollectionUtils;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.m, reason: use source file name */
/* JADX INFO: compiled from: Request.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Request implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f15710e;

    /* JADX INFO: renamed from: i */
    public String f15711i;

    /* JADX INFO: renamed from: j */
    public String f15712j;

    /* JADX INFO: renamed from: k */
    public Object f15713k;

    /* JADX INFO: renamed from: l */
    public String f15714l;

    /* JADX INFO: renamed from: m */
    public Map<String, String> f15715m;

    /* JADX INFO: renamed from: n */
    public Map<String, String> f15716n;

    /* JADX INFO: renamed from: o */
    public Long f15717o;

    /* JADX INFO: renamed from: p */
    public Map<String, String> f15718p;

    /* JADX INFO: renamed from: q */
    public String f15719q;

    /* JADX INFO: renamed from: r */
    public String f15720r;

    /* JADX INFO: renamed from: s */
    public Map<String, Object> f15721s;

    /* JADX INFO: renamed from: io.sentry.protocol.m$a */
    /* JADX INFO: compiled from: Request.java */
    public static final class a implements JsonDeserializer2<Request> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Request mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            Request request = new Request();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "fragment":
                        request.f15719q = objectReader2.mo16100P();
                        break;
                    case "method":
                        request.f15711i = objectReader2.mo16100P();
                        break;
                    case "env":
                        Map map = (Map) objectReader2.mo16115w0();
                        if (map == null) {
                            break;
                        } else {
                            request.f15716n = CollectionUtils.m18526d(map);
                            break;
                        }
                        break;
                    case "url":
                        request.f15710e = objectReader2.mo16100P();
                        break;
                    case "data":
                        request.f15713k = objectReader2.mo16115w0();
                        break;
                    case "other":
                        Map map2 = (Map) objectReader2.mo16115w0();
                        if (map2 == null) {
                            break;
                        } else {
                            request.f15718p = CollectionUtils.m18526d(map2);
                            break;
                        }
                        break;
                    case "headers":
                        Map map3 = (Map) objectReader2.mo16115w0();
                        if (map3 == null) {
                            break;
                        } else {
                            request.f15715m = CollectionUtils.m18526d(map3);
                            break;
                        }
                        break;
                    case "cookies":
                        request.f15714l = objectReader2.mo16100P();
                        break;
                    case "body_size":
                        request.f15717o = objectReader2.mo16096D();
                        break;
                    case "query_string":
                        request.f15712j = objectReader2.mo16100P();
                        break;
                    case "api_target":
                        request.f15720r = objectReader2.mo16100P();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        break;
                }
            }
            request.m17963m(concurrentHashMap);
            objectReader2.mo16109j();
            return request;
        }
    }

    public Request() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Request.class != obj.getClass()) {
            return false;
        }
        Request request = (Request) obj;
        return Objects.m18572a(this.f15710e, request.f15710e) && Objects.m18572a(this.f15711i, request.f15711i) && Objects.m18572a(this.f15712j, request.f15712j) && Objects.m18572a(this.f15714l, request.f15714l) && Objects.m18572a(this.f15715m, request.f15715m) && Objects.m18572a(this.f15716n, request.f15716n) && Objects.m18572a(this.f15717o, request.f15717o) && Objects.m18572a(this.f15719q, request.f15719q) && Objects.m18572a(this.f15720r, request.f15720r);
    }

    public int hashCode() {
        return Objects.m18573b(this.f15710e, this.f15711i, this.f15712j, this.f15714l, this.f15715m, this.f15716n, this.f15717o, this.f15719q, this.f15720r);
    }

    /* JADX INFO: renamed from: l */
    public Map<String, String> m17962l() {
        return this.f15715m;
    }

    /* JADX INFO: renamed from: m */
    public void m17963m(Map<String, Object> map) {
        this.f15721s = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15710e != null) {
            objectWriter2.mo16133n("url").mo16122c(this.f15710e);
        }
        if (this.f15711i != null) {
            objectWriter2.mo16133n("method").mo16122c(this.f15711i);
        }
        if (this.f15712j != null) {
            objectWriter2.mo16133n("query_string").mo16122c(this.f15712j);
        }
        if (this.f15713k != null) {
            objectWriter2.mo16133n("data").mo16126g(iLogger, this.f15713k);
        }
        if (this.f15714l != null) {
            objectWriter2.mo16133n("cookies").mo16122c(this.f15714l);
        }
        if (this.f15715m != null) {
            objectWriter2.mo16133n("headers").mo16126g(iLogger, this.f15715m);
        }
        if (this.f15716n != null) {
            objectWriter2.mo16133n("env").mo16126g(iLogger, this.f15716n);
        }
        if (this.f15718p != null) {
            objectWriter2.mo16133n("other").mo16126g(iLogger, this.f15718p);
        }
        if (this.f15719q != null) {
            objectWriter2.mo16133n("fragment").mo16126g(iLogger, this.f15719q);
        }
        if (this.f15717o != null) {
            objectWriter2.mo16133n("body_size").mo16126g(iLogger, this.f15717o);
        }
        if (this.f15720r != null) {
            objectWriter2.mo16133n("api_target").mo16126g(iLogger, this.f15720r);
        }
        Map<String, Object> map = this.f15721s;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15721s.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    public Request(Request request) {
        this.f15710e = request.f15710e;
        this.f15714l = request.f15714l;
        this.f15711i = request.f15711i;
        this.f15712j = request.f15712j;
        this.f15715m = CollectionUtils.m18526d(request.f15715m);
        this.f15716n = CollectionUtils.m18526d(request.f15716n);
        this.f15718p = CollectionUtils.m18526d(request.f15718p);
        this.f15721s = CollectionUtils.m18526d(request.f15721s);
        this.f15713k = request.f15713k;
        this.f15719q = request.f15719q;
        this.f15717o = request.f15717o;
        this.f15720r = request.f15720r;
    }
}
