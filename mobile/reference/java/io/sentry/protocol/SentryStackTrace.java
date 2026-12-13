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
/* JADX INFO: loaded from: classes3.dex */
public final class SentryStackTrace implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public List<SentryStackFrame> f35638e;

    /* JADX INFO: renamed from: i */
    public Map<String, String> f35639i;

    /* JADX INFO: renamed from: j */
    public Boolean f35640j;

    /* JADX INFO: renamed from: k */
    public Map<String, Object> f35641k;

    /* JADX INFO: renamed from: io.sentry.protocol.w$a */
    /* JADX INFO: compiled from: SentryStackTrace.java */
    public static final class a implements JsonDeserializer2<SentryStackTrace> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryStackTrace mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            SentryStackTrace sentryStackTrace = new SentryStackTrace();
            objectReader2.mo30292m();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "frames":
                        sentryStackTrace.f35638e = objectReader2.mo30278H0(iLogger, new SentryStackFrame.a());
                        break;
                    case "registers":
                        sentryStackTrace.f35639i = CollectionUtils.m32706d((Map) objectReader2.mo30297y0());
                        break;
                    case "snapshot":
                        sentryStackTrace.f35640j = objectReader2.mo30290h0();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        break;
                }
            }
            sentryStackTrace.m32247f(concurrentHashMap);
            objectReader2.mo30291k();
            return sentryStackTrace;
        }
    }

    public SentryStackTrace() {
    }

    /* JADX INFO: renamed from: d */
    public List<SentryStackFrame> m32245d() {
        return this.f35638e;
    }

    /* JADX INFO: renamed from: e */
    public void m32246e(Boolean bool) {
        this.f35640j = bool;
    }

    /* JADX INFO: renamed from: f */
    public void m32247f(Map<String, Object> map) {
        this.f35641k = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35638e != null) {
            objectWriter2.mo30313n("frames").mo30306g(iLogger, this.f35638e);
        }
        if (this.f35639i != null) {
            objectWriter2.mo30313n("registers").mo30306g(iLogger, this.f35639i);
        }
        if (this.f35640j != null) {
            objectWriter2.mo30313n("snapshot").mo30308i(this.f35640j);
        }
        Map<String, Object> map = this.f35641k;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35641k.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    public SentryStackTrace(List<SentryStackFrame> list) {
        this.f35638e = list;
    }
}
