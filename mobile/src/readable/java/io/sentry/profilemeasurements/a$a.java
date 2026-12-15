package io.sentry.profilemeasurements;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import io.sentry.vendor.gson.stream.b;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/** ProfileMeasurement.java */
public final class a$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public a b(M0 value, ILogger iLogger) {
        value.m();
        a value2 = new a();
        ConcurrentHashMap concurrentHashMap = null;

        while (value.peek() == b.NAME) {
            String text = value.a0();
            text.hashCode();
            if (!text.equals("values")) {
                if (!text.equals("unit")) {
                    ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
                    if (concurrentHashMap == null) {
                        concurrentHashMap2 = new ConcurrentHashMap();
                    }

                    value.T(iLogger, concurrentHashMap2, text);
                    concurrentHashMap = concurrentHashMap2;
                } else {
                    String text2 = value.P();
                    if (text2 != null) {
                        a.a(value2, text2);
                    }
                }
            } else {
                List list = value.H0(iLogger, new b$a());
                if (list != null) {
                    a.b(value2, list);
                }
            }
        }

        value2.c(concurrentHashMap);
        value.k();
        return value2;
    }
}
