package io.sentry;

import io.sentry.util.p;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.Map;

/** RequestDetails.java */
public final class b1 {
    public final URL a;
    public final Map b;

    public b1(String text, Map map) {
        p.c(text, "url is required");
        p.c(map, "headers is required");

        try {
            this.a = URI.create(text).toURL();
        } catch (MalformedURLException malformedURLException) {
            throw new IllegalArgumentException("Failed to compose the Sentry's server URL.", malformedURLException);
        }

        this.b = map;
    }

    public Map a() {
        return this.b;
    }

    public URL b() {
        return this.a;
    }
}
