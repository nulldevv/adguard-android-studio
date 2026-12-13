package io.sentry;

import io.sentry.util.Objects;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.b1, reason: use source file name */
/* JADX INFO: compiled from: RequestDetails.java */
/* JADX INFO: loaded from: classes2.dex */
public final class RequestDetails {

    /* JADX INFO: renamed from: a */
    public final URL f15317a;

    /* JADX INFO: renamed from: b */
    public final Map<String, String> f15318b;

    public RequestDetails(String str, Map<String, String> map) {
        Objects.m18574c(str, "url is required");
        Objects.m18574c(map, "headers is required");
        try {
            this.f15317a = URI.create(str).toURL();
            this.f15318b = map;
        } catch (MalformedURLException e9) {
            throw new IllegalArgumentException("Failed to compose the Sentry's server URL.", e9);
        }
    }

    /* JADX INFO: renamed from: a */
    public Map<String, String> m17358a() {
        return this.f15318b;
    }

    /* JADX INFO: renamed from: b */
    public URL m17359b() {
        return this.f15317a;
    }
}
