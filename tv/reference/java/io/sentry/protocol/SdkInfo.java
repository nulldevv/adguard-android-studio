package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.protocol.o, reason: use source file name */
/* JADX INFO: compiled from: SdkInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SdkInfo implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f15728e;

    /* JADX INFO: renamed from: i */
    public Integer f15729i;

    /* JADX INFO: renamed from: j */
    public Integer f15730j;

    /* JADX INFO: renamed from: k */
    public Integer f15731k;

    /* JADX INFO: renamed from: l */
    public Map<String, Object> f15732l;

    /* JADX INFO: renamed from: io.sentry.protocol.o$a */
    /* JADX INFO: compiled from: SdkInfo.java */
    public static final class a implements JsonDeserializer2<SdkInfo> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SdkInfo mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            SdkInfo sdkInfo = new SdkInfo();
            objectReader2.mo16110l();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "sdk_name":
                        sdkInfo.f15728e = objectReader2.mo16100P();
                        break;
                    case "version_patchlevel":
                        sdkInfo.f15731k = objectReader2.mo16117y();
                        break;
                    case "version_major":
                        sdkInfo.f15729i = objectReader2.mo16117y();
                        break;
                    case "version_minor":
                        sdkInfo.f15730j = objectReader2.mo16117y();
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
            sdkInfo.m17976e(map);
            return sdkInfo;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m17976e(Map<String, Object> map) {
        this.f15732l = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15728e != null) {
            objectWriter2.mo16133n("sdk_name").mo16122c(this.f15728e);
        }
        if (this.f15729i != null) {
            objectWriter2.mo16133n("version_major").mo16125f(this.f15729i);
        }
        if (this.f15730j != null) {
            objectWriter2.mo16133n("version_minor").mo16125f(this.f15730j);
        }
        if (this.f15731k != null) {
            objectWriter2.mo16133n("version_patchlevel").mo16125f(this.f15731k);
        }
        Map<String, Object> map = this.f15732l;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo16133n(str).mo16126g(iLogger, this.f15732l.get(str));
            }
        }
        objectWriter2.mo16129j();
    }
}
