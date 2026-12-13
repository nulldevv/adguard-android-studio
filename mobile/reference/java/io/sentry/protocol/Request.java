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
/* JADX INFO: loaded from: classes3.dex */
public final class Request implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f35562e;

    /* JADX INFO: renamed from: i */
    public String f35563i;

    /* JADX INFO: renamed from: j */
    public String f35564j;

    /* JADX INFO: renamed from: k */
    public Object f35565k;

    /* JADX INFO: renamed from: l */
    public String f35566l;

    /* JADX INFO: renamed from: m */
    public Map<String, String> f35567m;

    /* JADX INFO: renamed from: n */
    public Map<String, String> f35568n;

    /* JADX INFO: renamed from: o */
    public Long f35569o;

    /* JADX INFO: renamed from: p */
    public Map<String, String> f35570p;

    /* JADX INFO: renamed from: q */
    public String f35571q;

    /* JADX INFO: renamed from: r */
    public String f35572r;

    /* JADX INFO: renamed from: s */
    public Map<String, Object> f35573s;

    /* JADX INFO: renamed from: io.sentry.protocol.m$a */
    /* JADX INFO: compiled from: Request.java */
    public static final class a implements JsonDeserializer2<Request> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Request mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            Request request = new Request();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "fragment":
                        request.f35571q = objectReader2.mo30282P();
                        break;
                    case "method":
                        request.f35563i = objectReader2.mo30282P();
                        break;
                    case "env":
                        Map map = (Map) objectReader2.mo30297y0();
                        if (map == null) {
                            break;
                        } else {
                            request.f35568n = CollectionUtils.m32706d(map);
                            break;
                        }
                        break;
                    case "url":
                        request.f35562e = objectReader2.mo30282P();
                        break;
                    case "data":
                        request.f35565k = objectReader2.mo30297y0();
                        break;
                    case "other":
                        Map map2 = (Map) objectReader2.mo30297y0();
                        if (map2 == null) {
                            break;
                        } else {
                            request.f35570p = CollectionUtils.m32706d(map2);
                            break;
                        }
                        break;
                    case "headers":
                        Map map3 = (Map) objectReader2.mo30297y0();
                        if (map3 == null) {
                            break;
                        } else {
                            request.f35567m = CollectionUtils.m32706d(map3);
                            break;
                        }
                        break;
                    case "cookies":
                        request.f35566l = objectReader2.mo30282P();
                        break;
                    case "body_size":
                        request.f35569o = objectReader2.mo30277F();
                        break;
                    case "query_string":
                        request.f35564j = objectReader2.mo30282P();
                        break;
                    case "api_target":
                        request.f35572r = objectReader2.mo30282P();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        break;
                }
            }
            request.m32143m(concurrentHashMap);
            objectReader2.mo30291k();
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
        return Objects.m32752a(this.f35562e, request.f35562e) && Objects.m32752a(this.f35563i, request.f35563i) && Objects.m32752a(this.f35564j, request.f35564j) && Objects.m32752a(this.f35566l, request.f35566l) && Objects.m32752a(this.f35567m, request.f35567m) && Objects.m32752a(this.f35568n, request.f35568n) && Objects.m32752a(this.f35569o, request.f35569o) && Objects.m32752a(this.f35571q, request.f35571q) && Objects.m32752a(this.f35572r, request.f35572r);
    }

    public int hashCode() {
        return Objects.m32753b(this.f35562e, this.f35563i, this.f35564j, this.f35566l, this.f35567m, this.f35568n, this.f35569o, this.f35571q, this.f35572r);
    }

    /* JADX INFO: renamed from: l */
    public Map<String, String> m32142l() {
        return this.f35567m;
    }

    /* JADX INFO: renamed from: m */
    public void m32143m(Map<String, Object> map) {
        this.f35573s = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35562e != null) {
            objectWriter2.mo30313n("url").mo30302c(this.f35562e);
        }
        if (this.f35563i != null) {
            objectWriter2.mo30313n("method").mo30302c(this.f35563i);
        }
        if (this.f35564j != null) {
            objectWriter2.mo30313n("query_string").mo30302c(this.f35564j);
        }
        if (this.f35565k != null) {
            objectWriter2.mo30313n("data").mo30306g(iLogger, this.f35565k);
        }
        if (this.f35566l != null) {
            objectWriter2.mo30313n("cookies").mo30302c(this.f35566l);
        }
        if (this.f35567m != null) {
            objectWriter2.mo30313n("headers").mo30306g(iLogger, this.f35567m);
        }
        if (this.f35568n != null) {
            objectWriter2.mo30313n("env").mo30306g(iLogger, this.f35568n);
        }
        if (this.f35570p != null) {
            objectWriter2.mo30313n("other").mo30306g(iLogger, this.f35570p);
        }
        if (this.f35571q != null) {
            objectWriter2.mo30313n("fragment").mo30306g(iLogger, this.f35571q);
        }
        if (this.f35569o != null) {
            objectWriter2.mo30313n("body_size").mo30306g(iLogger, this.f35569o);
        }
        if (this.f35572r != null) {
            objectWriter2.mo30313n("api_target").mo30306g(iLogger, this.f35572r);
        }
        Map<String, Object> map = this.f35573s;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35573s.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    public Request(Request request) {
        this.f35562e = request.f35562e;
        this.f35566l = request.f35566l;
        this.f35563i = request.f35563i;
        this.f35564j = request.f35564j;
        this.f35567m = CollectionUtils.m32706d(request.f35567m);
        this.f35568n = CollectionUtils.m32706d(request.f35568n);
        this.f35570p = CollectionUtils.m32706d(request.f35570p);
        this.f35573s = CollectionUtils.m32706d(request.f35573s);
        this.f35565k = request.f35565k;
        this.f35571q = request.f35571q;
        this.f35569o = request.f35569o;
        this.f35572r = request.f35572r;
    }
}
