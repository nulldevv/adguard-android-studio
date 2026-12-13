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
/* JADX INFO: loaded from: classes3.dex */
public final class OperatingSystem implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f35555e;

    /* JADX INFO: renamed from: i */
    public String f35556i;

    /* JADX INFO: renamed from: j */
    public String f35557j;

    /* JADX INFO: renamed from: k */
    public String f35558k;

    /* JADX INFO: renamed from: l */
    public String f35559l;

    /* JADX INFO: renamed from: m */
    public Boolean f35560m;

    /* JADX INFO: renamed from: n */
    public Map<String, Object> f35561n;

    /* JADX INFO: renamed from: io.sentry.protocol.l$a */
    /* JADX INFO: compiled from: OperatingSystem.java */
    public static final class a implements JsonDeserializer2<OperatingSystem> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public OperatingSystem mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            OperatingSystem operatingSystem = new OperatingSystem();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "rooted":
                        operatingSystem.f35560m = objectReader2.mo30290h0();
                        break;
                    case "raw_description":
                        operatingSystem.f35557j = objectReader2.mo30282P();
                        break;
                    case "name":
                        operatingSystem.f35555e = objectReader2.mo30282P();
                        break;
                    case "build":
                        operatingSystem.f35558k = objectReader2.mo30282P();
                        break;
                    case "version":
                        operatingSystem.f35556i = objectReader2.mo30282P();
                        break;
                    case "kernel_version":
                        operatingSystem.f35559l = objectReader2.mo30282P();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        break;
                }
            }
            operatingSystem.m32128l(concurrentHashMap);
            objectReader2.mo30291k();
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
        return Objects.m32752a(this.f35555e, operatingSystem.f35555e) && Objects.m32752a(this.f35556i, operatingSystem.f35556i) && Objects.m32752a(this.f35557j, operatingSystem.f35557j) && Objects.m32752a(this.f35558k, operatingSystem.f35558k) && Objects.m32752a(this.f35559l, operatingSystem.f35559l) && Objects.m32752a(this.f35560m, operatingSystem.f35560m);
    }

    /* JADX INFO: renamed from: g */
    public String m32123g() {
        return this.f35555e;
    }

    /* JADX INFO: renamed from: h */
    public void m32124h(String str) {
        this.f35558k = str;
    }

    public int hashCode() {
        return Objects.m32753b(this.f35555e, this.f35556i, this.f35557j, this.f35558k, this.f35559l, this.f35560m);
    }

    /* JADX INFO: renamed from: i */
    public void m32125i(String str) {
        this.f35559l = str;
    }

    /* JADX INFO: renamed from: j */
    public void m32126j(String str) {
        this.f35555e = str;
    }

    /* JADX INFO: renamed from: k */
    public void m32127k(Boolean bool) {
        this.f35560m = bool;
    }

    /* JADX INFO: renamed from: l */
    public void m32128l(Map<String, Object> map) {
        this.f35561n = map;
    }

    /* JADX INFO: renamed from: m */
    public void m32129m(String str) {
        this.f35556i = str;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35555e != null) {
            objectWriter2.mo30313n(Action.NAME_ATTRIBUTE).mo30302c(this.f35555e);
        }
        if (this.f35556i != null) {
            objectWriter2.mo30313n("version").mo30302c(this.f35556i);
        }
        if (this.f35557j != null) {
            objectWriter2.mo30313n("raw_description").mo30302c(this.f35557j);
        }
        if (this.f35558k != null) {
            objectWriter2.mo30313n(JsonPOJOBuilder.DEFAULT_BUILD_METHOD).mo30302c(this.f35558k);
        }
        if (this.f35559l != null) {
            objectWriter2.mo30313n("kernel_version").mo30302c(this.f35559l);
        }
        if (this.f35560m != null) {
            objectWriter2.mo30313n("rooted").mo30308i(this.f35560m);
        }
        Map<String, Object> map = this.f35561n;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35561n.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    public OperatingSystem(OperatingSystem operatingSystem) {
        this.f35555e = operatingSystem.f35555e;
        this.f35556i = operatingSystem.f35556i;
        this.f35557j = operatingSystem.f35557j;
        this.f35558k = operatingSystem.f35558k;
        this.f35559l = operatingSystem.f35559l;
        this.f35560m = operatingSystem.f35560m;
        this.f35561n = CollectionUtils.m32706d(operatingSystem.f35561n);
    }
}
