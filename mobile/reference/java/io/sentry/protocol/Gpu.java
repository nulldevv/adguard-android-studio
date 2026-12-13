package io.sentry.protocol;

import ch.qos.logback.core.joran.action.Action;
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

/* JADX INFO: renamed from: io.sentry.protocol.g, reason: use source file name */
/* JADX INFO: compiled from: Gpu.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Gpu implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f35523e;

    /* JADX INFO: renamed from: i */
    public Integer f35524i;

    /* JADX INFO: renamed from: j */
    public String f35525j;

    /* JADX INFO: renamed from: k */
    public String f35526k;

    /* JADX INFO: renamed from: l */
    public Integer f35527l;

    /* JADX INFO: renamed from: m */
    public String f35528m;

    /* JADX INFO: renamed from: n */
    public Boolean f35529n;

    /* JADX INFO: renamed from: o */
    public String f35530o;

    /* JADX INFO: renamed from: p */
    public String f35531p;

    /* JADX INFO: renamed from: q */
    public Map<String, Object> f35532q;

    /* JADX INFO: renamed from: io.sentry.protocol.g$a */
    /* JADX INFO: compiled from: Gpu.java */
    public static final class a implements JsonDeserializer2<Gpu> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Gpu mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            Gpu gpu = new Gpu();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "npot_support":
                        gpu.f35531p = objectReader2.mo30282P();
                        break;
                    case "vendor_id":
                        gpu.f35525j = objectReader2.mo30282P();
                        break;
                    case "multi_threaded_rendering":
                        gpu.f35529n = objectReader2.mo30290h0();
                        break;
                    case "id":
                        gpu.f35524i = objectReader2.mo30298z();
                        break;
                    case "name":
                        gpu.f35523e = objectReader2.mo30282P();
                        break;
                    case "vendor_name":
                        gpu.f35526k = objectReader2.mo30282P();
                        break;
                    case "version":
                        gpu.f35530o = objectReader2.mo30282P();
                        break;
                    case "api_type":
                        gpu.f35528m = objectReader2.mo30282P();
                        break;
                    case "memory_size":
                        gpu.f35527l = objectReader2.mo30298z();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        break;
                }
            }
            gpu.m32088j(concurrentHashMap);
            objectReader2.mo30291k();
            return gpu;
        }
    }

    public Gpu() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Gpu.class != obj.getClass()) {
            return false;
        }
        Gpu gpu = (Gpu) obj;
        return Objects.m32752a(this.f35523e, gpu.f35523e) && Objects.m32752a(this.f35524i, gpu.f35524i) && Objects.m32752a(this.f35525j, gpu.f35525j) && Objects.m32752a(this.f35526k, gpu.f35526k) && Objects.m32752a(this.f35527l, gpu.f35527l) && Objects.m32752a(this.f35528m, gpu.f35528m) && Objects.m32752a(this.f35529n, gpu.f35529n) && Objects.m32752a(this.f35530o, gpu.f35530o) && Objects.m32752a(this.f35531p, gpu.f35531p);
    }

    public int hashCode() {
        return Objects.m32753b(this.f35523e, this.f35524i, this.f35525j, this.f35526k, this.f35527l, this.f35528m, this.f35529n, this.f35530o, this.f35531p);
    }

    /* JADX INFO: renamed from: j */
    public void m32088j(Map<String, Object> map) {
        this.f35532q = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35523e != null) {
            objectWriter2.mo30313n(Action.NAME_ATTRIBUTE).mo30302c(this.f35523e);
        }
        if (this.f35524i != null) {
            objectWriter2.mo30313n("id").mo30305f(this.f35524i);
        }
        if (this.f35525j != null) {
            objectWriter2.mo30313n("vendor_id").mo30302c(this.f35525j);
        }
        if (this.f35526k != null) {
            objectWriter2.mo30313n("vendor_name").mo30302c(this.f35526k);
        }
        if (this.f35527l != null) {
            objectWriter2.mo30313n("memory_size").mo30305f(this.f35527l);
        }
        if (this.f35528m != null) {
            objectWriter2.mo30313n("api_type").mo30302c(this.f35528m);
        }
        if (this.f35529n != null) {
            objectWriter2.mo30313n("multi_threaded_rendering").mo30308i(this.f35529n);
        }
        if (this.f35530o != null) {
            objectWriter2.mo30313n("version").mo30302c(this.f35530o);
        }
        if (this.f35531p != null) {
            objectWriter2.mo30313n("npot_support").mo30302c(this.f35531p);
        }
        Map<String, Object> map = this.f35532q;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35532q.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    public Gpu(Gpu gpu) {
        this.f35523e = gpu.f35523e;
        this.f35524i = gpu.f35524i;
        this.f35525j = gpu.f35525j;
        this.f35526k = gpu.f35526k;
        this.f35527l = gpu.f35527l;
        this.f35528m = gpu.f35528m;
        this.f35529n = gpu.f35529n;
        this.f35530o = gpu.f35530o;
        this.f35531p = gpu.f35531p;
        this.f35532q = CollectionUtils.m32706d(gpu.f35532q);
    }
}
