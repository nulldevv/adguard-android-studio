package io.sentry;

import io.sentry.V2$c;
import io.sentry.vendor.gson.stream.b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** TraceContext.java */
public final class V2$c$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public V2$c b(M0 value, ILogger iLogger) {
        value.m();
        String text = null;
        String text2 = null;
        Object value2 = text2;

        while (value.peek() == b.NAME) {
            String text3 = value.a0();
            text3.hashCode();
            if (!text3.equals("id")) {
                if (!text3.equals("segment")) {
                    Object value3 = value2;
                    if (value2 == null) {
                        value3 = new ConcurrentHashMap();
                    }

                    value.T(iLogger, (Map)value3, text3);
                    value2 = value3;
                } else {
                    text2 = value.P();
                }
            } else {
                text = value.P();
            }
        }

        V2$c value4 = new V2$c(text, text2, null);
        value4.c((Map)value2);
        value.k();
        return value4;
    }
}
