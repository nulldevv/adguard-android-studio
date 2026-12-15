package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import java.util.concurrent.ConcurrentHashMap;

/** Browser.java */
public final class b$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public b b(M0 value, ILogger iLogger) {
        value.l();
        b value2 = new b();
        ConcurrentHashMap concurrentHashMap = null;

        while (value.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String text = value.Z();
            text.hashCode();
            if (!text.equals("name")) {
                if (!text.equals("version")) {
                    ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
                    if (concurrentHashMap == null) {
                        concurrentHashMap2 = new ConcurrentHashMap();
                    }

                    value.V(iLogger, concurrentHashMap2, text);
                    concurrentHashMap = concurrentHashMap2;
                } else {
                    b.b(value2, value.P());
                }
            } else {
                b.a(value2, value.P());
            }
        }

        value2.c(concurrentHashMap);
        value.j();
        return value2;
    }
}
