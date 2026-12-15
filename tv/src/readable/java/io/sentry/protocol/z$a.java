package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import io.sentry.vendor.gson.stream.b;
import java.util.concurrent.ConcurrentHashMap;

/** TransactionInfo.java */
public final class z$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public z b(M0 value, ILogger iLogger) {
        value.l();
        String text = null;
        ConcurrentHashMap concurrentHashMap = null;

        while (value.peek() == b.NAME) {
            String text2 = value.Z();
            text2.hashCode();
            if (!text2.equals("source")) {
                ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
                if (concurrentHashMap == null) {
                    concurrentHashMap2 = new ConcurrentHashMap();
                }

                value.V(iLogger, concurrentHashMap2, text2);
                concurrentHashMap = concurrentHashMap2;
            } else {
                text = value.P();
            }
        }

        z value2 = new z(text);
        value2.a(concurrentHashMap);
        value.j();
        return value2;
    }
}
