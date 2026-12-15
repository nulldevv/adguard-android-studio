package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import io.sentry.vendor.gson.stream.b;
import java.util.concurrent.ConcurrentHashMap;

/** Geo.java */
public final class f$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public f b(M0 value, ILogger iLogger) {
        value.m();
        f value2 = new f();
        ConcurrentHashMap concurrentHashMap = null;

        while (value.peek() == b.NAME) {
            String text = value.a0();
            text.hashCode();
            int number = text.hashCode();
            byte octet = -1;
            switch (number) {
                case -934795532:
                    if (text.equals("region")) {
                        octet = 0;
                    }
                    break;
                case 3053931:
                    if (text.equals("city")) {
                        octet = 1;
                    }
                    break;
                case 1481071862:
                    if (text.equals("country_code")) {
                        octet = 2;
                    }
            }

            switch (octet) {
                case 0:
                    f.c(value2, value.P());
                    break;
                case 1:
                    f.a(value2, value.P());
                    break;
                case 2:
                    f.b(value2, value.P());
                    break;
                default:
                    ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
                    if (concurrentHashMap == null) {
                        concurrentHashMap2 = new ConcurrentHashMap();
                    }

                    value.T(iLogger, concurrentHashMap2, text);
                    concurrentHashMap = concurrentHashMap2;
            }
        }

        value2.d(concurrentHashMap);
        value.k();
        return value2;
    }
}
