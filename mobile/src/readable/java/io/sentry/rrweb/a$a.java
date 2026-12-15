package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import io.sentry.h2;
import io.sentry.vendor.gson.stream.b;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** RRWebBreadcrumbEvent.java */
public final class a$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public a b(M0 value, ILogger iLogger) {
        value.m();
        a value2 = new a();
        io.sentry.rrweb.b$a value3 = new io.sentry.rrweb.b$a();
        HashMap hashMap = null;

        while (value.peek() == b.NAME) {
            String text = value.a0();
            text.hashCode();
            if (!text.equals("data")) {
                if (!value3.a(value2, text, value, iLogger)) {
                    HashMap hashMap2 = hashMap;
                    if (hashMap == null) {
                        hashMap2 = new HashMap();
                    }

                    value.T(iLogger, hashMap2, text);
                    hashMap = hashMap2;
                }
            } else {
                this.c(value2, value, iLogger);
            }
        }

        value2.z(hashMap);
        value.k();
        return value2;
    }

    public final void c(a value, M0 value2, ILogger iLogger) {
        value2.m();
        ConcurrentHashMap concurrentHashMap = null;

        while (value2.peek() == b.NAME) {
            String text = value2.a0();
            text.hashCode();
            if (!text.equals("payload")) {
                if (!text.equals("tag")) {
                    ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
                    if (concurrentHashMap == null) {
                        concurrentHashMap2 = new ConcurrentHashMap();
                    }

                    value2.T(iLogger, concurrentHashMap2, text);
                    concurrentHashMap = concurrentHashMap2;
                } else {
                    text = value2.P();
                    String text2 = text;
                    if (text == null) {
                        text2 = "";
                    }

                    a.g(value, text2);
                }
            } else {
                this.d(value, value2, iLogger);
            }
        }

        value.v(concurrentHashMap);
        value2.k();
    }

    public final void d(a value, M0 value2, ILogger iLogger) {
        value2.m();
        ConcurrentHashMap concurrentHashMap = null;

        while (value2.peek() == b.NAME) {
            String text = value2.a0();
            text.hashCode();
            int number = text.hashCode();
            byte octet = -1;
            switch (number) {
                case 3076010:
                    if (text.equals("data")) {
                        octet = 0;
                    }
                    break;
                case 3575610:
                    if (text.equals("type")) {
                        octet = 1;
                    }
                    break;
                case 50511102:
                    if (text.equals("category")) {
                        octet = 2;
                    }
                    break;
                case 55126294:
                    if (text.equals("timestamp")) {
                        octet = 3;
                    }
                    break;
                case 102865796:
                    if (text.equals("level")) {
                        octet = 4;
                    }
                    break;
                case 954925063:
                    if (text.equals("message")) {
                        octet = 5;
                    }
            }

            switch (octet) {
                case 0:
                    Map map = io.sentry.util.b.d((Map)value2.y0());
                    if (map != null) {
                        a.m(value, map);
                    }
                    break;
                case 1:
                    a.h(value, value2.P());
                    break;
                case 2:
                    a.j(value, value2.P());
                    break;
                case 3:
                    a.i(value, value2.O());
                    break;
                case 4:
                    try {
                        io.sentry.h2$a value3 = new io.sentry.h2$a();
                        a.l(value, value3.b(value2, iLogger));
                    } catch (Exception error) {
                        iLogger.a(h2.DEBUG, error, "Error when deserializing SentryLevel", new Object[0]);
                    }
                    break;
                case 5:
                    a.k(value, value2.P());
                    break;
                default:
                    ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
                    if (concurrentHashMap == null) {
                        concurrentHashMap2 = new ConcurrentHashMap();
                    }

                    value2.T(iLogger, concurrentHashMap2, text);
                    concurrentHashMap = concurrentHashMap2;
            }
        }

        value.y(concurrentHashMap);
        value2.k();
    }
}
