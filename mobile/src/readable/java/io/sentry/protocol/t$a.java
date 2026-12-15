package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import io.sentry.vendor.gson.stream.b;
import java.util.concurrent.ConcurrentHashMap;

/** SentryRuntime.java */
public final class t$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public t b(M0 value, ILogger iLogger) {
        value.m();
        t value2 = new t();
        ConcurrentHashMap concurrentHashMap = null;

        while (value.peek() == b.NAME) {
            String text = value.a0();
            text.hashCode();
            int number = text.hashCode();
            byte octet = -1;
            switch (number) {
                case -339173787:
                    if (text.equals("raw_description")) {
                        octet = 0;
                    }
                    break;
                case 3373707:
                    if (text.equals("name")) {
                        octet = 1;
                    }
                    break;
                case 351608024:
                    if (text.equals("version")) {
                        octet = 2;
                    }
            }

            switch (octet) {
                case 0:
                    t.c(value2, value.P());
                    break;
                case 1:
                    t.a(value2, value.P());
                    break;
                case 2:
                    t.b(value2, value.P());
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

        value2.g(concurrentHashMap);
        value.k();
        return value2;
    }
}
