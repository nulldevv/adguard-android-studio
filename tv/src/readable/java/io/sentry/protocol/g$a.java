package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import io.sentry.vendor.gson.stream.b;
import java.util.concurrent.ConcurrentHashMap;

/** Gpu.java */
public final class g$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public g b(M0 value, ILogger iLogger) {
        value.l();
        g value2 = new g();
        ConcurrentHashMap concurrentHashMap = null;

        while (value.peek() == b.NAME) {
            String text = value.Z();
            text.hashCode();
            int number = text.hashCode();
            byte octet = -1;
            switch (number) {
                case -1421884745:
                    if (text.equals("npot_support")) {
                        octet = 0;
                    }
                    break;
                case -1085970574:
                    if (text.equals("vendor_id")) {
                        octet = 1;
                    }
                    break;
                case -1009234244:
                    if (text.equals("multi_threaded_rendering")) {
                        octet = 2;
                    }
                    break;
                case 3355:
                    if (text.equals("id")) {
                        octet = 3;
                    }
                    break;
                case 3373707:
                    if (text.equals("name")) {
                        octet = 4;
                    }
                    break;
                case 59480866:
                    if (text.equals("vendor_name")) {
                        octet = 5;
                    }
                    break;
                case 351608024:
                    if (text.equals("version")) {
                        octet = 6;
                    }
                    break;
                case 967446079:
                    if (text.equals("api_type")) {
                        octet = 7;
                    }
                    break;
                case 1418777727:
                    if (text.equals("memory_size")) {
                        octet = 8;
                    }
            }

            switch (octet) {
                case 0:
                    g.i(value2, value.P());
                    break;
                case 1:
                    g.c(value2, value.P());
                    break;
                case 2:
                    g.g(value2, value.i0());
                    break;
                case 3:
                    g.b(value2, value.y());
                    break;
                case 4:
                    g.a(value2, value.P());
                    break;
                case 5:
                    g.d(value2, value.P());
                    break;
                case 6:
                    g.h(value2, value.P());
                    break;
                case 7:
                    g.f(value2, value.P());
                    break;
                case 8:
                    g.e(value2, value.y());
                    break;
                default:
                    ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
                    if (concurrentHashMap == null) {
                        concurrentHashMap2 = new ConcurrentHashMap();
                    }

                    value.V(iLogger, concurrentHashMap2, text);
                    concurrentHashMap = concurrentHashMap2;
            }
        }

        value2.j(concurrentHashMap);
        value.j();
        return value2;
    }
}
