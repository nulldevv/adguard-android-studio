package io.sentry;

import io.sentry.vendor.gson.stream.b;
import java.util.concurrent.ConcurrentHashMap;

/** ProfilingTransactionData.java */
public final class W0$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public W0 b(M0 value, ILogger iLogger) {
        value.m();
        W0 value2 = new W0();
        ConcurrentHashMap concurrentHashMap = null;

        while (value.peek() == b.NAME) {
            String text = value.a0();
            text.hashCode();
            int number = text.hashCode();
            byte octet = -1;
            switch (number) {
                case -112372011:
                    if (text.equals("relative_start_ns")) {
                        octet = 0;
                    }
                    break;
                case -84607876:
                    if (text.equals("relative_end_ns")) {
                        octet = 1;
                    }
                    break;
                case 3355:
                    if (text.equals("id")) {
                        octet = 2;
                    }
                    break;
                case 3373707:
                    if (text.equals("name")) {
                        octet = 3;
                    }
                    break;
                case 1270300245:
                    if (text.equals("trace_id")) {
                        octet = 4;
                    }
                    break;
                case 1566648660:
                    if (text.equals("relative_cpu_end_ms")) {
                        octet = 5;
                    }
                    break;
                case 1902256621:
                    if (text.equals("relative_cpu_start_ms")) {
                        octet = 6;
                    }
            }

            switch (octet) {
                case 0:
                    Long value3 = value.F();
                    if (value3 != null) {
                        W0.d(value2, value3);
                    }
                    break;
                case 1:
                    Long value4 = value.F();
                    if (value4 != null) {
                        W0.e(value2, value4);
                    }
                    break;
                case 2:
                    String text2 = value.P();
                    if (text2 != null) {
                        W0.a(value2, text2);
                    }
                    break;
                case 3:
                    String text3 = value.P();
                    if (text3 != null) {
                        W0.c(value2, text3);
                    }
                    break;
                case 4:
                    String text4 = value.P();
                    if (text4 != null) {
                        W0.b(value2, text4);
                    }
                    break;
                case 5:
                    Long value5 = value.F();
                    if (value5 != null) {
                        W0.g(value2, value5);
                    }
                    break;
                case 6:
                    Long value6 = value.F();
                    if (value6 != null) {
                        W0.f(value2, value6);
                    }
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
