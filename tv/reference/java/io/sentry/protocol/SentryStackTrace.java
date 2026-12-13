package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.util.CollectionUtils;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.w, reason: use source file name */
/* JADX INFO: compiled from: SentryStackTrace.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryStackTrace implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public List<SentryStackFrame> f15786e;

    /* JADX INFO: renamed from: i */
    public Map<String, String> f15787i;

    /* JADX INFO: renamed from: j */
    public Boolean f15788j;

    /* JADX INFO: renamed from: k */
    public Map<String, Object> f15789k;

    /* JADX INFO: renamed from: io.sentry.protocol.w$a */
    /* JADX INFO: compiled from: SentryStackTrace.java */
    public static final class a implements JsonDeserializer2<SentryStackTrace> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryStackTrace mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            SentryStackTrace sentryStackTrace = new SentryStackTrace();
            objectReader2.mo16110l();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "frames":
                        sentryStackTrace.f15786e = objectReader2.mo16095C0(iLogger, new SentryStackFrame.a());
                        break;
                    case "registers":
                        sentryStackTrace.f15787i = CollectionUtils.m18526d((Map) objectReader2.mo16115w0());
                        break;
                    case "snapshot":
                        sentryStackTrace.f15788j = objectReader2.mo16108i0();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        break;
                }
            }
            sentryStackTrace.m18067f(concurrentHashMap);
            objectReader2.mo16109j();
            return sentryStackTrace;
        }
    }

    public SentryStackTrace() {
    }

    /* JADX INFO: renamed from: d */
    public List<SentryStackFrame> m18065d() {
        return this.f15786e;
    }

    /* JADX INFO: renamed from: e */
    public void m18066e(Boolean bool) {
        this.f15788j = bool;
    }

    /* JADX INFO: renamed from: f */
    public void m18067f(Map<String, Object> map) {
        this.f15789k = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15786e != null) {
            objectWriter2.mo16133n("frames").mo16126g(iLogger, this.f15786e);
        }
        if (this.f15787i != null) {
            objectWriter2.mo16133n("registers").mo16126g(iLogger, this.f15787i);
        }
        if (this.f15788j != null) {
            objectWriter2.mo16133n("snapshot").mo16128i(this.f15788j);
        }
        Map<String, Object> map = this.f15789k;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15789k.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    public SentryStackTrace(List<SentryStackFrame> list) {
        this.f15786e = list;
    }
}
