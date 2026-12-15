package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import io.sentry.h2;
import io.sentry.vendor.gson.stream.b;
import java.util.concurrent.ConcurrentHashMap;

/** MeasurementValue.java */
public final class h$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public h b(M0 value, ILogger iLogger) {
        value.m();
        Number number = null;
        String text = null;
        ConcurrentHashMap concurrentHashMap = null;

        while (value.peek() == b.NAME) {
            String text2 = value.a0();
            text2.hashCode();
            if (!text2.equals("unit")) {
                if (!text2.equals("value")) {
                    ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
                    if (concurrentHashMap == null) {
                        concurrentHashMap2 = new ConcurrentHashMap();
                    }

                    value.T(iLogger, concurrentHashMap2, text2);
                    concurrentHashMap = concurrentHashMap2;
                } else {
                    number = (Number)value.y0();
                }
            } else {
                text = value.P();
            }
        }

        value.k();
        if (number != null) {
            h value2 = new h(number, text);
            value2.a(concurrentHashMap);
            return value2;
        } else {
            IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"value\"");
            iLogger.b(h2.ERROR, "Missing required field \"value\"", illegalStateException);
            throw illegalStateException;
        }
    }
}
