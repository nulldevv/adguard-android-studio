package io.sentry.protocol;

import ch.qos.logback.core.joran.action.Action;
import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.SentryIntegrationPackageStorage;
import io.sentry.SentryLevel;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: io.sentry.protocol.p, reason: use source file name */
/* JADX INFO: compiled from: SdkVersion.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SdkVersion implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f15733e;

    /* JADX INFO: renamed from: i */
    public String f15734i;

    /* JADX INFO: renamed from: j */
    public Set<SentryPackage> f15735j;

    /* JADX INFO: renamed from: k */
    public Set<String> f15736k;

    /* JADX INFO: renamed from: l */
    public Map<String, Object> f15737l;

    /* JADX INFO: renamed from: io.sentry.protocol.p$a */
    /* JADX INFO: compiled from: SdkVersion.java */
    public static final class a implements JsonDeserializer2<SdkVersion> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SdkVersion mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            objectReader2.mo16110l();
            String strMo16113q = null;
            String strMo16113q2 = null;
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "name":
                        strMo16113q = objectReader2.mo16113q();
                        break;
                    case "version":
                        strMo16113q2 = objectReader2.mo16113q();
                        break;
                    case "packages":
                        List listMo16095C0 = objectReader2.mo16095C0(iLogger, new SentryPackage.a());
                        if (listMo16095C0 == null) {
                            break;
                        } else {
                            arrayList.addAll(listMo16095C0);
                            break;
                        }
                        break;
                    case "integrations":
                        List list = (List) objectReader2.mo16115w0();
                        if (list == null) {
                            break;
                        } else {
                            arrayList2.addAll(list);
                            break;
                        }
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        objectReader2.mo16102V(iLogger, map, strMo16104Z);
                        break;
                }
            }
            objectReader2.mo16109j();
            if (strMo16113q == null) {
                IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"name\"");
                iLogger.mo15856b(SentryLevel.ERROR, "Missing required field \"name\"", illegalStateException);
                throw illegalStateException;
            }
            if (strMo16113q2 == null) {
                IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"version\"");
                iLogger.mo15856b(SentryLevel.ERROR, "Missing required field \"version\"", illegalStateException2);
                throw illegalStateException2;
            }
            SdkVersion sdkVersion = new SdkVersion(strMo16113q, strMo16113q2);
            sdkVersion.f15735j = new CopyOnWriteArraySet(arrayList);
            sdkVersion.f15736k = new CopyOnWriteArraySet(arrayList2);
            sdkVersion.m17987i(map);
            return sdkVersion;
        }
    }

    public SdkVersion(String str, String str2) {
        this.f15733e = (String) Objects.m18574c(str, "name is required.");
        this.f15734i = (String) Objects.m18574c(str2, "version is required.");
    }

    /* JADX INFO: renamed from: k */
    public static SdkVersion m17980k(SdkVersion sdkVersion, String str, String str2) {
        Objects.m18574c(str, "name is required.");
        Objects.m18574c(str2, "version is required.");
        if (sdkVersion == null) {
            return new SdkVersion(str, str2);
        }
        sdkVersion.m17986h(str);
        sdkVersion.m17988j(str2);
        return sdkVersion;
    }

    /* JADX INFO: renamed from: c */
    public void m17981c(String str, String str2) {
        SentryIntegrationPackageStorage.m17551c().m17553b(str, str2);
    }

    /* JADX INFO: renamed from: d */
    public Set<String> m17982d() {
        Set<String> set = this.f15736k;
        return set != null ? set : SentryIntegrationPackageStorage.m17551c().m17554d();
    }

    /* JADX INFO: renamed from: e */
    public String m17983e() {
        return this.f15733e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SdkVersion.class != obj.getClass()) {
            return false;
        }
        SdkVersion sdkVersion = (SdkVersion) obj;
        return this.f15733e.equals(sdkVersion.f15733e) && this.f15734i.equals(sdkVersion.f15734i);
    }

    /* JADX INFO: renamed from: f */
    public Set<SentryPackage> m17984f() {
        Set<SentryPackage> set = this.f15735j;
        return set != null ? set : SentryIntegrationPackageStorage.m17551c().m17555e();
    }

    /* JADX INFO: renamed from: g */
    public String m17985g() {
        return this.f15734i;
    }

    /* JADX INFO: renamed from: h */
    public void m17986h(String str) {
        this.f15733e = (String) Objects.m18574c(str, "name is required.");
    }

    public int hashCode() {
        return Objects.m18573b(this.f15733e, this.f15734i);
    }

    /* JADX INFO: renamed from: i */
    public void m17987i(Map<String, Object> map) {
        this.f15737l = map;
    }

    /* JADX INFO: renamed from: j */
    public void m17988j(String str) {
        this.f15734i = (String) Objects.m18574c(str, "version is required.");
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n(Action.NAME_ATTRIBUTE).mo16122c(this.f15733e);
        objectWriter2.mo16133n("version").mo16122c(this.f15734i);
        Set<SentryPackage> setM17984f = m17984f();
        Set<String> setM17982d = m17982d();
        if (!setM17984f.isEmpty()) {
            objectWriter2.mo16133n("packages").mo16126g(iLogger, setM17984f);
        }
        if (!setM17982d.isEmpty()) {
            objectWriter2.mo16133n("integrations").mo16126g(iLogger, setM17982d);
        }
        Map<String, Object> map = this.f15737l;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo16133n(str).mo16126g(iLogger, this.f15737l.get(str));
            }
        }
        objectWriter2.mo16129j();
    }
}
