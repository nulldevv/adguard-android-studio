package io.sentry.protocol;

import ch.qos.logback.core.joran.action.Action;
import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.util.CollectionUtils;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.t, reason: use source file name */
/* JADX INFO: compiled from: SentryRuntime.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryRuntime implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f15750e;

    /* JADX INFO: renamed from: i */
    public String f15751i;

    /* JADX INFO: renamed from: j */
    public String f15752j;

    /* JADX INFO: renamed from: k */
    public Map<String, Object> f15753k;

    /* JADX INFO: renamed from: io.sentry.protocol.t$a */
    /* JADX INFO: compiled from: SentryRuntime.java */
    public static final class a implements JsonDeserializer2<SentryRuntime> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryRuntime mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            SentryRuntime sentryRuntime = new SentryRuntime();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "raw_description":
                        sentryRuntime.f15752j = objectReader2.mo16100P();
                        break;
                    case "name":
                        sentryRuntime.f15750e = objectReader2.mo16100P();
                        break;
                    case "version":
                        sentryRuntime.f15751i = objectReader2.mo16100P();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        break;
                }
            }
            sentryRuntime.m18019g(concurrentHashMap);
            objectReader2.mo16109j();
            return sentryRuntime;
        }
    }

    public SentryRuntime() {
    }

    /* JADX INFO: renamed from: d */
    public String m18016d() {
        return this.f15750e;
    }

    /* JADX INFO: renamed from: e */
    public String m18017e() {
        return this.f15751i;
    }

    /* JADX INFO: renamed from: f */
    public void m18018f(String str) {
        this.f15750e = str;
    }

    /* JADX INFO: renamed from: g */
    public void m18019g(Map<String, Object> map) {
        this.f15753k = map;
    }

    /* JADX INFO: renamed from: h */
    public void m18020h(String str) {
        this.f15751i = str;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15750e != null) {
            objectWriter2.mo16133n(Action.NAME_ATTRIBUTE).mo16122c(this.f15750e);
        }
        if (this.f15751i != null) {
            objectWriter2.mo16133n("version").mo16122c(this.f15751i);
        }
        if (this.f15752j != null) {
            objectWriter2.mo16133n("raw_description").mo16122c(this.f15752j);
        }
        Map<String, Object> map = this.f15753k;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15753k.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    public SentryRuntime(SentryRuntime sentryRuntime) {
        this.f15750e = sentryRuntime.f15750e;
        this.f15751i = sentryRuntime.f15751i;
        this.f15752j = sentryRuntime.f15752j;
        this.f15753k = CollectionUtils.m18526d(sentryRuntime.f15753k);
    }
}
