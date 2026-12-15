package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** MetricSummary.java */
public final class k$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public k b(M0 value, ILogger iLogger) {
        k value2 = new k();
        value.m();
        ConcurrentHashMap concurrentHashMap = null;

        while (value.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String text = value.a0();
            text.hashCode();
            int number = text.hashCode();
            byte octet = -1;
            switch (number) {
                case 107876:
                    if (text.equals("max")) {
                        octet = 0;
                    }
                    break;
                case 108114:
                    if (text.equals("min")) {
                        octet = 1;
                    }
                    break;
                case 114251:
                    if (text.equals("sum")) {
                        octet = 2;
                    }
                    break;
                case 3552281:
                    if (text.equals("tags")) {
                        octet = 3;
                    }
                    break;
                case 94851343:
                    if (text.equals("count")) {
                        octet = 4;
                    }
            }

            switch (octet) {
                case 0:
                    value2.c(value.O());
                    break;
                case 1:
                    value2.d(value.O());
                    break;
                case 2:
                    value2.e(value.O());
                    break;
                case 3:
                    k.a(value2, io.sentry.util.b.d((Map)value.y0()));
                    break;
                case 4:
                    value2.b(value.e0());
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

        value2.f(concurrentHashMap);
        value.k();
        return value2;
    }
}
