package io.sentry;

import io.sentry.util.Objects;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.b1, reason: use source file name */
/* JADX INFO: compiled from: RequestDetails.java */
/* JADX INFO: loaded from: classes3.dex */
public final class RequestDetails {

    /* JADX INFO: renamed from: a */
    public final URL f35169a;

    /* JADX INFO: renamed from: b */
    public final Map<String, String> f35170b;

    public RequestDetails(String str, Map<String, String> map) {
        Objects.m32754c(str, "url is required");
        Objects.m32754c(map, "headers is required");
        try {
            this.f35169a = URI.create(str).toURL();
            this.f35170b = map;
        } catch (MalformedURLException e10) {
            throw new IllegalArgumentException("Failed to compose the Sentry's server URL.", e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public Map<String, String> m31538a() {
        return this.f35170b;
    }

    /* JADX INFO: renamed from: b */
    public URL m31539b() {
        return this.f35169a;
    }
}
