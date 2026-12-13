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
/* JADX INFO: loaded from: classes2.dex */
public final class Gpu implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f15671e;

    /* JADX INFO: renamed from: i */
    public Integer f15672i;

    /* JADX INFO: renamed from: j */
    public String f15673j;

    /* JADX INFO: renamed from: k */
    public String f15674k;

    /* JADX INFO: renamed from: l */
    public Integer f15675l;

    /* JADX INFO: renamed from: m */
    public String f15676m;

    /* JADX INFO: renamed from: n */
    public Boolean f15677n;

    /* JADX INFO: renamed from: o */
    public String f15678o;

    /* JADX INFO: renamed from: p */
    public String f15679p;

    /* JADX INFO: renamed from: q */
    public Map<String, Object> f15680q;

    /* JADX INFO: renamed from: io.sentry.protocol.g$a */
    /* JADX INFO: compiled from: Gpu.java */
    public static final class a implements JsonDeserializer2<Gpu> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Gpu mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            Gpu gpu = new Gpu();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "npot_support":
                        gpu.f15679p = objectReader2.mo16100P();
                        break;
                    case "vendor_id":
                        gpu.f15673j = objectReader2.mo16100P();
                        break;
                    case "multi_threaded_rendering":
                        gpu.f15677n = objectReader2.mo16108i0();
                        break;
                    case "id":
                        gpu.f15672i = objectReader2.mo16117y();
                        break;
                    case "name":
                        gpu.f15671e = objectReader2.mo16100P();
                        break;
                    case "vendor_name":
                        gpu.f15674k = objectReader2.mo16100P();
                        break;
                    case "version":
                        gpu.f15678o = objectReader2.mo16100P();
                        break;
                    case "api_type":
                        gpu.f15676m = objectReader2.mo16100P();
                        break;
                    case "memory_size":
                        gpu.f15675l = objectReader2.mo16117y();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        break;
                }
            }
            gpu.m17908j(concurrentHashMap);
            objectReader2.mo16109j();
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
        return Objects.m18572a(this.f15671e, gpu.f15671e) && Objects.m18572a(this.f15672i, gpu.f15672i) && Objects.m18572a(this.f15673j, gpu.f15673j) && Objects.m18572a(this.f15674k, gpu.f15674k) && Objects.m18572a(this.f15675l, gpu.f15675l) && Objects.m18572a(this.f15676m, gpu.f15676m) && Objects.m18572a(this.f15677n, gpu.f15677n) && Objects.m18572a(this.f15678o, gpu.f15678o) && Objects.m18572a(this.f15679p, gpu.f15679p);
    }

    public int hashCode() {
        return Objects.m18573b(this.f15671e, this.f15672i, this.f15673j, this.f15674k, this.f15675l, this.f15676m, this.f15677n, this.f15678o, this.f15679p);
    }

    /* JADX INFO: renamed from: j */
    public void m17908j(Map<String, Object> map) {
        this.f15680q = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15671e != null) {
            objectWriter2.mo16133n(Action.NAME_ATTRIBUTE).mo16122c(this.f15671e);
        }
        if (this.f15672i != null) {
            objectWriter2.mo16133n("id").mo16125f(this.f15672i);
        }
        if (this.f15673j != null) {
            objectWriter2.mo16133n("vendor_id").mo16122c(this.f15673j);
        }
        if (this.f15674k != null) {
            objectWriter2.mo16133n("vendor_name").mo16122c(this.f15674k);
        }
        if (this.f15675l != null) {
            objectWriter2.mo16133n("memory_size").mo16125f(this.f15675l);
        }
        if (this.f15676m != null) {
            objectWriter2.mo16133n("api_type").mo16122c(this.f15676m);
        }
        if (this.f15677n != null) {
            objectWriter2.mo16133n("multi_threaded_rendering").mo16128i(this.f15677n);
        }
        if (this.f15678o != null) {
            objectWriter2.mo16133n("version").mo16122c(this.f15678o);
        }
        if (this.f15679p != null) {
            objectWriter2.mo16133n("npot_support").mo16122c(this.f15679p);
        }
        Map<String, Object> map = this.f15680q;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15680q.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    public Gpu(Gpu gpu) {
        this.f15671e = gpu.f15671e;
        this.f15672i = gpu.f15672i;
        this.f15673j = gpu.f15673j;
        this.f15674k = gpu.f15674k;
        this.f15675l = gpu.f15675l;
        this.f15676m = gpu.f15676m;
        this.f15677n = gpu.f15677n;
        this.f15678o = gpu.f15678o;
        this.f15679p = gpu.f15679p;
        this.f15680q = CollectionUtils.m18526d(gpu.f15680q);
    }
}
