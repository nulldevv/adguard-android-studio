package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.protocol.d, reason: use source file name */
/* JADX INFO: compiled from: DebugMeta.java */
/* JADX INFO: loaded from: classes3.dex */
public final class DebugMeta implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public SdkInfo f35481e;

    /* JADX INFO: renamed from: i */
    public List<DebugImage> f35482i;

    /* JADX INFO: renamed from: j */
    public Map<String, Object> f35483j;

    /* JADX INFO: renamed from: io.sentry.protocol.d$a */
    /* JADX INFO: compiled from: DebugMeta.java */
    public static final class a implements JsonDeserializer2<DebugMeta> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DebugMeta mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            DebugMeta debugMeta = new DebugMeta();
            objectReader2.mo30292m();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                if (strMo30286a0.equals("images")) {
                    debugMeta.f35482i = objectReader2.mo30278H0(iLogger, new DebugImage.C9032a());
                } else if (strMo30286a0.equals("sdk_info")) {
                    debugMeta.f35481e = (SdkInfo) objectReader2.mo30294q0(iLogger, new SdkInfo.a());
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo30284T(iLogger, map, strMo30286a0);
                }
            }
            objectReader2.mo30291k();
            debugMeta.m31999e(map);
            return debugMeta;
        }
    }

    /* JADX INFO: renamed from: c */
    public List<DebugImage> m31997c() {
        return this.f35482i;
    }

    /* JADX INFO: renamed from: d */
    public void m31998d(List<DebugImage> list) {
        this.f35482i = list != null ? new ArrayList(list) : null;
    }

    /* JADX INFO: renamed from: e */
    public void m31999e(Map<String, Object> map) {
        this.f35483j = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35481e != null) {
            objectWriter2.mo30313n("sdk_info").mo30306g(iLogger, this.f35481e);
        }
        if (this.f35482i != null) {
            objectWriter2.mo30313n("images").mo30306g(iLogger, this.f35482i);
        }
        Map<String, Object> map = this.f35483j;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo30313n(str).mo30306g(iLogger, this.f35483j.get(str));
            }
        }
        objectWriter2.mo30310k();
    }
}
