package io.sentry.cache;

import io.sentry.IOptionsObserver;
import io.sentry.JsonDeserializer2;
import io.sentry.SentryOptions;
import io.sentry.protocol.SdkVersion;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.cache.h, reason: use source file name */
/* JADX INFO: compiled from: PersistingOptionsObserver.java */
/* JADX INFO: loaded from: classes2.dex */
public final class PersistingOptionsObserver implements IOptionsObserver {

    /* JADX INFO: renamed from: a */
    public final SentryOptions f15337a;

    public PersistingOptionsObserver(SentryOptions sentryOptions) {
        this.f15337a = sentryOptions;
    }

    /* JADX INFO: renamed from: b */
    public static <T> T m17409b(SentryOptions sentryOptions, String str, Class<T> cls) {
        return (T) m17410j(sentryOptions, str, cls, null);
    }

    /* JADX INFO: renamed from: j */
    public static <T, R> T m17410j(SentryOptions sentryOptions, String str, Class<T> cls, JsonDeserializer2<R> jsonDeserializer2) {
        return (T) CacheUtils.m17392c(sentryOptions, ".options-cache", str, cls, jsonDeserializer2);
    }

    /* JADX INFO: renamed from: a */
    public final void m17411a(String str) {
        CacheUtils.m17390a(this.f15337a, ".options-cache", str);
    }

    @Override // io.sentry.IOptionsObserver
    /* JADX INFO: renamed from: c */
    public void mo16146c(Map<String, String> map) {
        m17412k(map, "tags.json");
    }

    @Override // io.sentry.IOptionsObserver
    /* JADX INFO: renamed from: d */
    public void mo16147d(String str) {
        if (str == null) {
            m17411a("environment.json");
        } else {
            m17412k(str, "environment.json");
        }
    }

    @Override // io.sentry.IOptionsObserver
    /* JADX INFO: renamed from: e */
    public void mo16148e(SdkVersion sdkVersion) {
        if (sdkVersion == null) {
            m17411a("sdk-version.json");
        } else {
            m17412k(sdkVersion, "sdk-version.json");
        }
    }

    @Override // io.sentry.IOptionsObserver
    /* JADX INFO: renamed from: f */
    public void mo16149f(String str) {
        if (str == null) {
            m17411a("dist.json");
        } else {
            m17412k(str, "dist.json");
        }
    }

    @Override // io.sentry.IOptionsObserver
    /* JADX INFO: renamed from: g */
    public void mo16150g(Double d9) {
        if (d9 == null) {
            m17411a("replay-error-sample-rate.json");
        } else {
            m17412k(d9.toString(), "replay-error-sample-rate.json");
        }
    }

    @Override // io.sentry.IOptionsObserver
    /* JADX INFO: renamed from: h */
    public void mo16151h(String str) {
        if (str == null) {
            m17411a("proguard-uuid.json");
        } else {
            m17412k(str, "proguard-uuid.json");
        }
    }

    @Override // io.sentry.IOptionsObserver
    /* JADX INFO: renamed from: i */
    public void mo16152i(String str) {
        if (str == null) {
            m17411a("release.json");
        } else {
            m17412k(str, "release.json");
        }
    }

    /* JADX INFO: renamed from: k */
    public final <T> void m17412k(T t9, String str) {
        CacheUtils.m17393d(this.f15337a, t9, ".options-cache", str);
    }
}
