package io.sentry.metrics;

import java.nio.charset.Charset;
import java.util.Map;
import java.util.Map.Entry;

/** EncodedMetrics.java */
public final class a {
    public static final Charset b = Charset.forName("UTF-8");
    public final Map a;

    public a(Map map) {
        this.a = map;
    }

    public byte[] a() {
        StringBuilder builder = new StringBuilder();

        for (Object elementOfvar2 : this.a.entrySet()) {
            Entry entry = (Entry) elementOfvar2;
            h.a((Long)entry.getKey(), ((Map)entry.getValue()).values(), builder);
        }

        return builder.toString().getBytes(b);
    }
}
