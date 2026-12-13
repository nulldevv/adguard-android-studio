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
/* JADX INFO: loaded from: classes3.dex */
public final class SentryRuntime implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f35602e;

    /* JADX INFO: renamed from: i */
    public String f35603i;

    /* JADX INFO: renamed from: j */
    public String f35604j;

    /* JADX INFO: renamed from: k */
    public Map<String, Object> f35605k;

    /* JADX INFO: renamed from: io.sentry.protocol.t$a */
    /* JADX INFO: compiled from: SentryRuntime.java */
    public static final class a implements JsonDeserializer2<SentryRuntime> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryRuntime mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            SentryRuntime sentryRuntime = new SentryRuntime();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "raw_description":
                        sentryRuntime.f35604j = objectReader2.mo30282P();
                        break;
                    case "name":
                        sentryRuntime.f35602e = objectReader2.mo30282P();
                        break;
                    case "version":
                        sentryRuntime.f35603i = objectReader2.mo30282P();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        break;
                }
            }
            sentryRuntime.m32199g(concurrentHashMap);
            objectReader2.mo30291k();
            return sentryRuntime;
        }
    }

    public SentryRuntime() {
    }

    /* JADX INFO: renamed from: d */
    public String m32196d() {
        return this.f35602e;
    }

    /* JADX INFO: renamed from: e */
    public String m32197e() {
        return this.f35603i;
    }

    /* JADX INFO: renamed from: f */
    public void m32198f(String str) {
        this.f35602e = str;
    }

    /* JADX INFO: renamed from: g */
    public void m32199g(Map<String, Object> map) {
        this.f35605k = map;
    }

    /* JADX INFO: renamed from: h */
    public void m32200h(String str) {
        this.f35603i = str;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35602e != null) {
            objectWriter2.mo30313n(Action.NAME_ATTRIBUTE).mo30302c(this.f35602e);
        }
        if (this.f35603i != null) {
            objectWriter2.mo30313n("version").mo30302c(this.f35603i);
        }
        if (this.f35604j != null) {
            objectWriter2.mo30313n("raw_description").mo30302c(this.f35604j);
        }
        Map<String, Object> map = this.f35605k;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35605k.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    public SentryRuntime(SentryRuntime sentryRuntime) {
        this.f35602e = sentryRuntime.f35602e;
        this.f35603i = sentryRuntime.f35603i;
        this.f35604j = sentryRuntime.f35604j;
        this.f35605k = CollectionUtils.m32706d(sentryRuntime.f35605k);
    }
}
