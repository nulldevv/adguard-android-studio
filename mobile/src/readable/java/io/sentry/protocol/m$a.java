package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import io.sentry.vendor.gson.stream.b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Request.java */
public final class m$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public m b(M0 value, ILogger iLogger) {
        value.m();
        m value2 = new m();
        ConcurrentHashMap concurrentHashMap = null;

        while (value.peek() == b.NAME) {
            String text = value.a0();
            text.hashCode();
            int number = text.hashCode();
            byte octet = -1;
            switch (number) {
                case -1650269616:
                    if (text.equals("fragment")) {
                        octet = 0;
                    }
                    break;
                case -1077554975:
                    if (text.equals("method")) {
                        octet = 1;
                    }
                    break;
                case 100589:
                    if (text.equals("env")) {
                        octet = 2;
                    }
                    break;
                case 116079:
                    if (text.equals("url")) {
                        octet = 3;
                    }
                    break;
                case 3076010:
                    if (text.equals("data")) {
                        octet = 4;
                    }
                    break;
                case 106069776:
                    if (text.equals("other")) {
                        octet = 5;
                    }
                    break;
                case 795307910:
                    if (text.equals("headers")) {
                        octet = 6;
                    }
                    break;
                case 952189583:
                    if (text.equals("cookies")) {
                        octet = 7;
                    }
                    break;
                case 1252988030:
                    if (text.equals("body_size")) {
                        octet = 8;
                    }
                    break;
                case 1595298664:
                    if (text.equals("query_string")) {
                        octet = 9;
                    }
                    break;
                case 1980646230:
                    if (text.equals("api_target")) {
                        octet = 10;
                    }
            }

            switch (octet) {
                case 0:
                    m.j(value2, value.P());
                    break;
                case 1:
                    m.c(value2, value.P());
                    break;
                case 2:
                    Map map = (Map)value.y0();
                    if (map != null) {
                        m.h(value2, io.sentry.util.b.d(map));
                    }
                    break;
                case 3:
                    m.a(value2, value.P());
                    break;
                case 4:
                    m.e(value2, value.y0());
                    break;
                case 5:
                    Map map2 = (Map)value.y0();
                    if (map2 != null) {
                        m.i(value2, io.sentry.util.b.d(map2));
                    }
                    break;
                case 6:
                    Map map3 = (Map)value.y0();
                    if (map3 != null) {
                        m.g(value2, io.sentry.util.b.d(map3));
                    }
                    break;
                case 7:
                    m.f(value2, value.P());
                    break;
                case 8:
                    m.k(value2, value.F());
                    break;
                case 9:
                    m.d(value2, value.P());
                    break;
                case 10:
                    m.b(value2, value.P());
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

        value2.m(concurrentHashMap);
        value.k();
        return value2;
    }
}
