package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import io.sentry.vendor.gson.stream.b;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/** RRWebVideoEvent.java */
public final class i$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public i b(M0 value, ILogger iLogger) {
        value.m();
        i value2 = new i();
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

        value2.F(hashMap);
        value.k();
        return value2;
    }

    public final void c(i value, M0 value2, ILogger iLogger) {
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

                    i.g(value, text2);
                }
            } else {
                this.d(value, value2, iLogger);
            }
        }

        value.v(concurrentHashMap);
        value2.k();
    }

    public final void d(i value, M0 value2, ILogger iLogger) {
        value2.m();
        ConcurrentHashMap concurrentHashMap = null;

        while (value2.peek() == b.NAME) {
            String text = value2.a0();
            text.hashCode();
            int number = text.hashCode();
            byte octet = 0;
            byte octet2 = 0;
            byte octet3 = 0;
            byte octet4 = 0;
            byte octet5 = 0;
            byte octet6 = 0;
            int number2 = -1;
            switch (number) {
                case -1992012396:
                    if (text.equals("duration")) {
                        number2 = 0;
                    }
                    break;
                case -1627805778:
                    if (text.equals("segmentId")) {
                        number2 = 1;
                    }
                    break;
                case -1221029593:
                    if (text.equals("height")) {
                        number2 = 2;
                    }
                    break;
                case -410956671:
                    if (text.equals("container")) {
                        number2 = 3;
                    }
                    break;
                case -296512606:
                    if (text.equals("frameCount")) {
                        number2 = 4;
                    }
                    break;
                case 115029:
                    if (text.equals("top")) {
                        number2 = 5;
                    }
                    break;
                case 3317767:
                    if (text.equals("left")) {
                        number2 = 6;
                    }
                    break;
                case 3530753:
                    if (text.equals("size")) {
                        number2 = 7;
                    }
                    break;
                case 113126854:
                    if (text.equals("width")) {
                        number2 = 8;
                    }
                    break;
                case 545057773:
                    if (text.equals("frameRate")) {
                        number2 = 9;
                    }
                    break;
                case 1711222099:
                    if (text.equals("encoding")) {
                        number2 = 10;
                    }
                    break;
                case 2135109831:
                    if (text.equals("frameRateType")) {
                        number2 = 11;
                    }
            }

            String text2 = "";
            switch (number2) {
                case 0:
                    i.m(value, value2.B0());
                    break;
                case 1:
                    i.i(value, value2.e0());
                    break;
                case 2:
                    Integer integer = value2.z();
                    if (integer == null) {
                        number2 = octet5;
                    } else {
                        number2 = integer;
                    }

                    i.p(value, number2);
                    break;
                case 3:
                    text = value2.P();
                    if (text != null) {
                        text2 = text;
                    }

                    i.n(value, text2);
                    break;
                case 4:
                    Integer integer2 = value2.z();
                    if (integer2 == null) {
                        number2 = octet4;
                    } else {
                        number2 = integer2;
                    }

                    i.r(value, number2);
                    break;
                case 5:
                    Integer integer3 = value2.z();
                    if (integer3 == null) {
                        number2 = octet3;
                    } else {
                        number2 = integer3;
                    }

                    i.k(value, number2);
                    break;
                case 6:
                    Integer integer4 = value2.z();
                    if (integer4 == null) {
                        number2 = octet2;
                    } else {
                        number2 = integer4;
                    }

                    i.j(value, number2);
                    break;
                case 7:
                    Long value3 = value2.F();
                    long number3;
                    if (value3 == null) {
                        number3 = 0L;
                    } else {
                        number3 = value3;
                    }

                    i.l(value, number3);
                    break;
                case 8:
                    Integer integer5 = value2.z();
                    if (integer5 == null) {
                        number2 = octet;
                    } else {
                        number2 = integer5;
                    }

                    i.q(value, number2);
                    break;
                case 9:
                    Integer integer6 = value2.z();
                    if (integer6 == null) {
                        number2 = octet6;
                    } else {
                        number2 = integer6;
                    }

                    i.s(value, number2);
                    break;
                case 10:
                    text = value2.P();
                    if (text != null) {
                        text2 = text;
                    }

                    i.o(value, text2);
                    break;
                case 11:
                    text = value2.P();
                    if (text != null) {
                        text2 = text;
                    }

                    i.h(value, text2);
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

        value.B(concurrentHashMap);
        value2.k();
    }
}
