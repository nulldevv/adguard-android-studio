package io.sentry.protocol;

import ch.qos.logback.core.joran.action.Action;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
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

/* JADX INFO: renamed from: io.sentry.protocol.l, reason: use source file name */
/* JADX INFO: compiled from: OperatingSystem.java */
/* JADX INFO: loaded from: classes2.dex */
public final class OperatingSystem implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f15703e;

    /* JADX INFO: renamed from: i */
    public String f15704i;

    /* JADX INFO: renamed from: j */
    public String f15705j;

    /* JADX INFO: renamed from: k */
    public String f15706k;

    /* JADX INFO: renamed from: l */
    public String f15707l;

    /* JADX INFO: renamed from: m */
    public Boolean f15708m;

    /* JADX INFO: renamed from: n */
    public Map<String, Object> f15709n;

    /* JADX INFO: renamed from: io.sentry.protocol.l$a */
    /* JADX INFO: compiled from: OperatingSystem.java */
    public static final class a implements JsonDeserializer2<OperatingSystem> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public OperatingSystem mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            OperatingSystem operatingSystem = new OperatingSystem();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "rooted":
                        operatingSystem.f15708m = objectReader2.mo16108i0();
                        break;
                    case "raw_description":
                        operatingSystem.f15705j = objectReader2.mo16100P();
                        break;
                    case "name":
                        operatingSystem.f15703e = objectReader2.mo16100P();
                        break;
                    case "build":
                        operatingSystem.f15706k = objectReader2.mo16100P();
                        break;
                    case "version":
                        operatingSystem.f15704i = objectReader2.mo16100P();
                        break;
                    case "kernel_version":
                        operatingSystem.f15707l = objectReader2.mo16100P();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        break;
                }
            }
            operatingSystem.m17948l(concurrentHashMap);
            objectReader2.mo16109j();
            return operatingSystem;
        }
    }

    public OperatingSystem() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || OperatingSystem.class != obj.getClass()) {
            return false;
        }
        OperatingSystem operatingSystem = (OperatingSystem) obj;
        return Objects.m18572a(this.f15703e, operatingSystem.f15703e) && Objects.m18572a(this.f15704i, operatingSystem.f15704i) && Objects.m18572a(this.f15705j, operatingSystem.f15705j) && Objects.m18572a(this.f15706k, operatingSystem.f15706k) && Objects.m18572a(this.f15707l, operatingSystem.f15707l) && Objects.m18572a(this.f15708m, operatingSystem.f15708m);
    }

    /* JADX INFO: renamed from: g */
    public String m17943g() {
        return this.f15703e;
    }

    /* JADX INFO: renamed from: h */
    public void m17944h(String str) {
        this.f15706k = str;
    }

    public int hashCode() {
        return Objects.m18573b(this.f15703e, this.f15704i, this.f15705j, this.f15706k, this.f15707l, this.f15708m);
    }

    /* JADX INFO: renamed from: i */
    public void m17945i(String str) {
        this.f15707l = str;
    }

    /* JADX INFO: renamed from: j */
    public void m17946j(String str) {
        this.f15703e = str;
    }

    /* JADX INFO: renamed from: k */
    public void m17947k(Boolean bool) {
        this.f15708m = bool;
    }

    /* JADX INFO: renamed from: l */
    public void m17948l(Map<String, Object> map) {
        this.f15709n = map;
    }

    /* JADX INFO: renamed from: m */
    public void m17949m(String str) {
        this.f15704i = str;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15703e != null) {
            objectWriter2.mo16133n(Action.NAME_ATTRIBUTE).mo16122c(this.f15703e);
        }
        if (this.f15704i != null) {
            objectWriter2.mo16133n("version").mo16122c(this.f15704i);
        }
        if (this.f15705j != null) {
            objectWriter2.mo16133n("raw_description").mo16122c(this.f15705j);
        }
        if (this.f15706k != null) {
            objectWriter2.mo16133n(JsonPOJOBuilder.DEFAULT_BUILD_METHOD).mo16122c(this.f15706k);
        }
        if (this.f15707l != null) {
            objectWriter2.mo16133n("kernel_version").mo16122c(this.f15707l);
        }
        if (this.f15708m != null) {
            objectWriter2.mo16133n("rooted").mo16128i(this.f15708m);
        }
        Map<String, Object> map = this.f15709n;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15709n.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    public OperatingSystem(OperatingSystem operatingSystem) {
        this.f15703e = operatingSystem.f15703e;
        this.f15704i = operatingSystem.f15704i;
        this.f15705j = operatingSystem.f15705j;
        this.f15706k = operatingSystem.f15706k;
        this.f15707l = operatingSystem.f15707l;
        this.f15708m = operatingSystem.f15708m;
        this.f15709n = CollectionUtils.m18526d(operatingSystem.f15709n);
    }
}
