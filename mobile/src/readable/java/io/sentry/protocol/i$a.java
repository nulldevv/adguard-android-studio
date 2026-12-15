package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import java.util.HashMap;
import java.util.Map;

/** Mechanism.java */
public final class i$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public i b(M0 value, ILogger iLogger) {
        i value2 = new i();
        value.m();
        HashMap hashMap = null;

        while (value.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String text = value.a0();
            text.hashCode();
            int number = text.hashCode();
            byte octet = -1;
            switch (number) {
                case -1724546052:
                    if (text.equals("description")) {
                        octet = 0;
                    }
                    break;
                case 3076010:
                    if (text.equals("data")) {
                        octet = 1;
                    }
                    break;
                case 3347973:
                    if (text.equals("meta")) {
                        octet = 2;
                    }
                    break;
                case 3575610:
                    if (text.equals("type")) {
                        octet = 3;
                    }
                    break;
                case 692803388:
                    if (text.equals("handled")) {
                        octet = 4;
                    }
                    break;
                case 989128517:
                    if (text.equals("synthetic")) {
                        octet = 5;
                    }
                    break;
                case 1297152568:
                    if (text.equals("help_link")) {
                        octet = 6;
                    }
            }

            switch (octet) {
                case 0:
                    i.b(value2, value.P());
                    break;
                case 1:
                    i.f(value2, io.sentry.util.b.d((Map)value.y0()));
                    break;
                case 2:
                    i.e(value2, io.sentry.util.b.d((Map)value.y0()));
                    break;
                case 3:
                    i.a(value2, value.P());
                    break;
                case 4:
                    i.d(value2, value.h0());
                    break;
                case 5:
                    i.g(value2, value.h0());
                    break;
                case 6:
                    i.c(value2, value.P());
                    break;
                default:
                    HashMap hashMap2 = hashMap;
                    if (hashMap == null) {
                        hashMap2 = new HashMap();
                    }

                    value.T(iLogger, hashMap2, text);
                    hashMap = hashMap2;
            }
        }

        value.k();
        value2.k(hashMap);
        return value2;
    }
}
