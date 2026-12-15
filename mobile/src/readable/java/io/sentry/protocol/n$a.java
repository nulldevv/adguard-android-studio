package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Response.java */
public final class n$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public n b(M0 value, ILogger iLogger) {
        value.m();
        n value2 = new n();
        ConcurrentHashMap concurrentHashMap = null;

        while (value.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String text = value.a0();
            text.hashCode();
            int number = text.hashCode();
            byte octet = -1;
            switch (number) {
                case -891699686:
                    if (text.equals("status_code")) {
                        octet = 0;
                    }
                    break;
                case 3076010:
                    if (text.equals("data")) {
                        octet = 1;
                    }
                    break;
                case 795307910:
                    if (text.equals("headers")) {
                        octet = 2;
                    }
                    break;
                case 952189583:
                    if (text.equals("cookies")) {
                        octet = 3;
                    }
                    break;
                case 1252988030:
                    if (text.equals("body_size")) {
                        octet = 4;
                    }
            }

            switch (octet) {
                case 0:
                    n.c(value2, value.z());
                    break;
                case 1:
                    n.e(value2, value.y0());
                    break;
                case 2:
                    Map map = (Map)value.y0();
                    if (map != null) {
                        n.b(value2, io.sentry.util.b.d(map));
                    }
                    break;
                case 3:
                    n.a(value2, value.P());
                    break;
                case 4:
                    n.d(value2, value.F());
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
