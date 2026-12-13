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
/* JADX INFO: loaded from: classes3.dex */
public final class SdkInfo implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f35580e;

    /* JADX INFO: renamed from: i */
    public Integer f35581i;

    /* JADX INFO: renamed from: j */
    public Integer f35582j;

    /* JADX INFO: renamed from: k */
    public Integer f35583k;

    /* JADX INFO: renamed from: l */
    public Map<String, Object> f35584l;

    /* JADX INFO: renamed from: io.sentry.protocol.o$a */
    /* JADX INFO: compiled from: SdkInfo.java */
    public static final class a implements JsonDeserializer2<SdkInfo> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SdkInfo mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            SdkInfo sdkInfo = new SdkInfo();
            objectReader2.mo30292m();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "sdk_name":
                        sdkInfo.f35580e = objectReader2.mo30282P();
                        break;
                    case "version_patchlevel":
                        sdkInfo.f35583k = objectReader2.mo30298z();
                        break;
                    case "version_major":
                        sdkInfo.f35581i = objectReader2.mo30298z();
                        break;
                    case "version_minor":
                        sdkInfo.f35582j = objectReader2.mo30298z();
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
            sdkInfo.m32156e(map);
            return sdkInfo;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m32156e(Map<String, Object> map) {
        this.f35584l = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35580e != null) {
            objectWriter2.mo30313n("sdk_name").mo30302c(this.f35580e);
        }
        if (this.f35581i != null) {
            objectWriter2.mo30313n("version_major").mo30305f(this.f35581i);
        }
        if (this.f35582j != null) {
            objectWriter2.mo30313n("version_minor").mo30305f(this.f35582j);
        }
        if (this.f35583k != null) {
            objectWriter2.mo30313n("version_patchlevel").mo30305f(this.f35583k);
        }
        Map<String, Object> map = this.f35584l;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo30313n(str).mo30306g(iLogger, this.f35584l.get(str));
            }
        }
        objectWriter2.mo30310k();
    }
}
