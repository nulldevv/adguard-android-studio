package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import java.util.concurrent.ConcurrentHashMap;

/** OperatingSystem.java */
public final class l$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public l b(M0 value, ILogger iLogger) {
        value.m();
        l value2 = new l();
        ConcurrentHashMap concurrentHashMap = null;

        while (value.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String text = value.a0();
            text.hashCode();
            int number = text.hashCode();
            byte octet = -1;
            switch (number) {
                case -925311743:
                    if (text.equals("rooted")) {
                        octet = 0;
                    }
                    break;
                case -339173787:
                    if (text.equals("raw_description")) {
                        octet = 1;
                    }
                    break;
                case 3373707:
                    if (text.equals("name")) {
                        octet = 2;
                    }
                    break;
                case 94094958:
                    if (text.equals("build")) {
                        octet = 3;
                    }
                    break;
                case 351608024:
                    if (text.equals("version")) {
                        octet = 4;
                    }
                    break;
                case 2015527638:
                    if (text.equals("kernel_version")) {
                        octet = 5;
                    }
            }

            switch (octet) {
                case 0:
                    l.f(value2, value.h0());
                    break;
                case 1:
                    l.c(value2, value.P());
                    break;
                case 2:
                    l.a(value2, value.P());
                    break;
                case 3:
                    l.d(value2, value.P());
                    break;
                case 4:
                    l.b(value2, value.P());
                    break;
                case 5:
                    l.e(value2, value.P());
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

        value2.l(concurrentHashMap);
        value.k();
        return value2;
    }
}
