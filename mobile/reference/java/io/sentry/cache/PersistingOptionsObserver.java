package io.sentry.cache;

import io.sentry.IOptionsObserver;
import io.sentry.JsonDeserializer2;
import io.sentry.SentryOptions;
import io.sentry.protocol.SdkVersion;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.cache.h, reason: use source file name */
/* JADX INFO: compiled from: PersistingOptionsObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public final class PersistingOptionsObserver implements IOptionsObserver {

    /* JADX INFO: renamed from: a */
    public final SentryOptions f35189a;

    public PersistingOptionsObserver(SentryOptions sentryOptions) {
        this.f35189a = sentryOptions;
    }

    /* JADX INFO: renamed from: b */
    public static <T> T m31589b(SentryOptions sentryOptions, String str, Class<T> cls) {
        return (T) m31590j(sentryOptions, str, cls, null);
    }

    /* JADX INFO: renamed from: j */
    public static <T, R> T m31590j(SentryOptions sentryOptions, String str, Class<T> cls, JsonDeserializer2<R> jsonDeserializer2) {
        return (T) CacheUtils.m31572c(sentryOptions, ".options-cache", str, cls, jsonDeserializer2);
    }

    /* JADX INFO: renamed from: a */
    public final void m31591a(String str) {
        CacheUtils.m31570a(this.f35189a, ".options-cache", str);
    }

    @Override // io.sentry.IOptionsObserver
    /* JADX INFO: renamed from: c */
    public void mo30326c(Map<String, String> map) {
        m31592k(map, "tags.json");
    }

    @Override // io.sentry.IOptionsObserver
    /* JADX INFO: renamed from: d */
    public void mo30327d(String str) {
        if (str == null) {
            m31591a("environment.json");
        } else {
            m31592k(str, "environment.json");
        }
    }

    @Override // io.sentry.IOptionsObserver
    /* JADX INFO: renamed from: e */
    public void mo30328e(SdkVersion sdkVersion) {
        if (sdkVersion == null) {
            m31591a("sdk-version.json");
        } else {
            m31592k(sdkVersion, "sdk-version.json");
        }
    }

    @Override // io.sentry.IOptionsObserver
    /* JADX INFO: renamed from: f */
    public void mo30329f(String str) {
        if (str == null) {
            m31591a("dist.json");
        } else {
            m31592k(str, "dist.json");
        }
    }

    @Override // io.sentry.IOptionsObserver
    /* JADX INFO: renamed from: g */
    public void mo30330g(Double d10) {
        if (d10 == null) {
            m31591a("replay-error-sample-rate.json");
        } else {
            m31592k(d10.toString(), "replay-error-sample-rate.json");
        }
    }

    @Override // io.sentry.IOptionsObserver
    /* JADX INFO: renamed from: h */
    public void mo30331h(String str) {
        if (str == null) {
            m31591a("proguard-uuid.json");
        } else {
            m31592k(str, "proguard-uuid.json");
        }
    }

    @Override // io.sentry.IOptionsObserver
    /* JADX INFO: renamed from: i */
    public void mo30332i(String str) {
        if (str == null) {
            m31591a("release.json");
        } else {
            m31592k(str, "release.json");
        }
    }

    /* JADX INFO: renamed from: k */
    public final <T> void m31592k(T t10, String str) {
        CacheUtils.m31573d(this.f35189a, t10, ".options-cache", str);
    }
}
