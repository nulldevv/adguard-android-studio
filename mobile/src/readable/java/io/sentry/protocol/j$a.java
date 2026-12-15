package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import io.sentry.vendor.gson.stream.b;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/** Message.java */
public final class j$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public j b(M0 value, ILogger iLogger) {
        value.m();
        j value2 = new j();
        ConcurrentHashMap concurrentHashMap = null;

        while (value.peek() == b.NAME) {
            String text = value.a0();
            text.hashCode();
            int number = text.hashCode();
            byte octet = -1;
            switch (number) {
                case -995427962:
                    if (text.equals("params")) {
                        octet = 0;
                    }
                    break;
                case 954925063:
                    if (text.equals("message")) {
                        octet = 1;
                    }
                    break;
                case 1811591356:
                    if (text.equals("formatted")) {
                        octet = 2;
                    }
            }

            switch (octet) {
                case 0:
                    List list = (List)value.y0();
                    if (list != null) {
                        j.c(value2, list);
                    }
                    break;
                case 1:
                    j.b(value2, value.P());
                    break;
                case 2:
                    j.a(value2, value.P());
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

        value2.e(concurrentHashMap);
        value.k();
        return value2;
    }
}
