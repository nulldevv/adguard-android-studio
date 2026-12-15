package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import io.sentry.vendor.gson.stream.b;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** App.java */
public final class a$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public a b(M0 value, ILogger iLogger) {
        value.m();
        a value2 = new a();
        ConcurrentHashMap concurrentHashMap = null;

        while (value.peek() == b.NAME) {
            String text = value.a0();
            text.hashCode();
            int number = text.hashCode();
            byte octet = -1;
            switch (number) {
                case -1898053579:
                    if (text.equals("device_app_hash")) {
                        octet = 0;
                    }
                    break;
                case -1573129993:
                    if (text.equals("start_type")) {
                        octet = 1;
                    }
                    break;
                case -1524619986:
                    if (text.equals("view_names")) {
                        octet = 2;
                    }
                    break;
                case -901870406:
                    if (text.equals("app_version")) {
                        octet = 3;
                    }
                    break;
                case -650544995:
                    if (text.equals("in_foreground")) {
                        octet = 4;
                    }
                    break;
                case -470395285:
                    if (text.equals("build_type")) {
                        octet = 5;
                    }
                    break;
                case 746297735:
                    if (text.equals("app_identifier")) {
                        octet = 6;
                    }
                    break;
                case 791585128:
                    if (text.equals("app_start_time")) {
                        octet = 7;
                    }
                    break;
                case 1133704324:
                    if (text.equals("permissions")) {
                        octet = 8;
                    }
                    break;
                case 1167648233:
                    if (text.equals("app_name")) {
                        octet = 9;
                    }
                    break;
                case 1826866896:
                    if (text.equals("app_build")) {
                        octet = 10;
                    }
            }

            switch (octet) {
                case 0:
                    a.c(value2, value.P());
                    break;
                case 1:
                    a.j(value2, value.P());
                    break;
                case 2:
                    List list = (List)value.y0();
                    if (list != null) {
                        value2.u(list);
                    }
                    break;
                case 3:
                    a.f(value2, value.P());
                    break;
                case 4:
                    a.i(value2, value.h0());
                    break;
                case 5:
                    a.d(value2, value.P());
                    break;
                case 6:
                    a.a(value2, value.P());
                    break;
                case 7:
                    a.b(value2, value.d0(iLogger));
                    break;
                case 8:
                    a.h(value2, io.sentry.util.b.d((Map)value.y0()));
                    break;
                case 9:
                    a.e(value2, value.P());
                    break;
                case 10:
                    a.g(value2, value.P());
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

        value2.t(concurrentHashMap);
        value.k();
        return value2;
    }
}
