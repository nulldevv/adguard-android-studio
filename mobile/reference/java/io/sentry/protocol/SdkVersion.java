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
/* JADX INFO: loaded from: classes3.dex */
public final class SdkVersion implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f35585e;

    /* JADX INFO: renamed from: i */
    public String f35586i;

    /* JADX INFO: renamed from: j */
    public Set<SentryPackage> f35587j;

    /* JADX INFO: renamed from: k */
    public Set<String> f35588k;

    /* JADX INFO: renamed from: l */
    public Map<String, Object> f35589l;

    /* JADX INFO: renamed from: io.sentry.protocol.p$a */
    /* JADX INFO: compiled from: SdkVersion.java */
    public static final class a implements JsonDeserializer2<SdkVersion> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SdkVersion mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            objectReader2.mo30292m();
            String strMo30295s = null;
            String strMo30295s2 = null;
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "name":
                        strMo30295s = objectReader2.mo30295s();
                        break;
                    case "version":
                        strMo30295s2 = objectReader2.mo30295s();
                        break;
                    case "packages":
                        List listMo30278H0 = objectReader2.mo30278H0(iLogger, new SentryPackage.a());
                        if (listMo30278H0 == null) {
                            break;
                        } else {
                            arrayList.addAll(listMo30278H0);
                            break;
                        }
                        break;
                    case "integrations":
                        List list = (List) objectReader2.mo30297y0();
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
                        objectReader2.mo30284T(iLogger, map, strMo30286a0);
                        break;
                }
            }
            objectReader2.mo30291k();
            if (strMo30295s == null) {
                IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"name\"");
                iLogger.mo30036b(SentryLevel.ERROR, "Missing required field \"name\"", illegalStateException);
                throw illegalStateException;
            }
            if (strMo30295s2 == null) {
                IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"version\"");
                iLogger.mo30036b(SentryLevel.ERROR, "Missing required field \"version\"", illegalStateException2);
                throw illegalStateException2;
            }
            SdkVersion sdkVersion = new SdkVersion(strMo30295s, strMo30295s2);
            sdkVersion.f35587j = new CopyOnWriteArraySet(arrayList);
            sdkVersion.f35588k = new CopyOnWriteArraySet(arrayList2);
            sdkVersion.m32167i(map);
            return sdkVersion;
        }
    }

    public SdkVersion(String str, String str2) {
        this.f35585e = (String) Objects.m32754c(str, "name is required.");
        this.f35586i = (String) Objects.m32754c(str2, "version is required.");
    }

    /* JADX INFO: renamed from: k */
    public static SdkVersion m32160k(SdkVersion sdkVersion, String str, String str2) {
        Objects.m32754c(str, "name is required.");
        Objects.m32754c(str2, "version is required.");
        if (sdkVersion == null) {
            return new SdkVersion(str, str2);
        }
        sdkVersion.m32166h(str);
        sdkVersion.m32168j(str2);
        return sdkVersion;
    }

    /* JADX INFO: renamed from: c */
    public void m32161c(String str, String str2) {
        SentryIntegrationPackageStorage.m31731c().m31733b(str, str2);
    }

    /* JADX INFO: renamed from: d */
    public Set<String> m32162d() {
        Set<String> set = this.f35588k;
        return set != null ? set : SentryIntegrationPackageStorage.m31731c().m31734d();
    }

    /* JADX INFO: renamed from: e */
    public String m32163e() {
        return this.f35585e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SdkVersion.class != obj.getClass()) {
            return false;
        }
        SdkVersion sdkVersion = (SdkVersion) obj;
        return this.f35585e.equals(sdkVersion.f35585e) && this.f35586i.equals(sdkVersion.f35586i);
    }

    /* JADX INFO: renamed from: f */
    public Set<SentryPackage> m32164f() {
        Set<SentryPackage> set = this.f35587j;
        return set != null ? set : SentryIntegrationPackageStorage.m31731c().m31735e();
    }

    /* JADX INFO: renamed from: g */
    public String m32165g() {
        return this.f35586i;
    }

    /* JADX INFO: renamed from: h */
    public void m32166h(String str) {
        this.f35585e = (String) Objects.m32754c(str, "name is required.");
    }

    public int hashCode() {
        return Objects.m32753b(this.f35585e, this.f35586i);
    }

    /* JADX INFO: renamed from: i */
    public void m32167i(Map<String, Object> map) {
        this.f35589l = map;
    }

    /* JADX INFO: renamed from: j */
    public void m32168j(String str) {
        this.f35586i = (String) Objects.m32754c(str, "version is required.");
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n(Action.NAME_ATTRIBUTE).mo30302c(this.f35585e);
        objectWriter2.mo30313n("version").mo30302c(this.f35586i);
        Set<SentryPackage> setM32164f = m32164f();
        Set<String> setM32162d = m32162d();
        if (!setM32164f.isEmpty()) {
            objectWriter2.mo30313n("packages").mo30306g(iLogger, setM32164f);
        }
        if (!setM32162d.isEmpty()) {
            objectWriter2.mo30313n("integrations").mo30306g(iLogger, setM32162d);
        }
        Map<String, Object> map = this.f35589l;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo30313n(str).mo30306g(iLogger, this.f35589l.get(str));
            }
        }
        objectWriter2.mo30310k();
    }
}
