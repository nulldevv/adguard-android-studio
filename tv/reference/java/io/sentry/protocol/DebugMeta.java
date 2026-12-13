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
/* JADX INFO: loaded from: classes2.dex */
public final class DebugMeta implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public SdkInfo f15629e;

    /* JADX INFO: renamed from: i */
    public List<DebugImage> f15630i;

    /* JADX INFO: renamed from: j */
    public Map<String, Object> f15631j;

    /* JADX INFO: renamed from: io.sentry.protocol.d$a */
    /* JADX INFO: compiled from: DebugMeta.java */
    public static final class a implements JsonDeserializer2<DebugMeta> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DebugMeta mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            DebugMeta debugMeta = new DebugMeta();
            objectReader2.mo16110l();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                if (strMo16104Z.equals("images")) {
                    debugMeta.f15630i = objectReader2.mo16095C0(iLogger, new DebugImage.C6118a());
                } else if (strMo16104Z.equals("sdk_info")) {
                    debugMeta.f15629e = (SdkInfo) objectReader2.mo16112p0(iLogger, new SdkInfo.a());
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo16102V(iLogger, map, strMo16104Z);
                }
            }
            objectReader2.mo16109j();
            debugMeta.m17819e(map);
            return debugMeta;
        }
    }

    /* JADX INFO: renamed from: c */
    public List<DebugImage> m17817c() {
        return this.f15630i;
    }

    /* JADX INFO: renamed from: d */
    public void m17818d(List<DebugImage> list) {
        this.f15630i = list != null ? new ArrayList(list) : null;
    }

    /* JADX INFO: renamed from: e */
    public void m17819e(Map<String, Object> map) {
        this.f15631j = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15629e != null) {
            objectWriter2.mo16133n("sdk_info").mo16126g(iLogger, this.f15629e);
        }
        if (this.f15630i != null) {
            objectWriter2.mo16133n("images").mo16126g(iLogger, this.f15630i);
        }
        Map<String, Object> map = this.f15631j;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo16133n(str).mo16126g(iLogger, this.f15631j.get(str));
            }
        }
        objectWriter2.mo16129j();
    }
}
