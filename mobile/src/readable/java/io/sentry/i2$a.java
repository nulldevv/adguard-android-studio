package io.sentry;

import io.sentry.vendor.gson.stream.b;
import java.util.concurrent.ConcurrentHashMap;

/** SentryLockReason.java */
public final class i2$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public i2 b(M0 value, ILogger iLogger) {
        i2 value2 = new i2();
        value.m();
        ConcurrentHashMap concurrentHashMap = null;

        while (value.peek() == b.NAME) {
            String text = value.a0();
            text.hashCode();
            int number = text.hashCode();
            byte octet = -1;
            switch (number) {
                case -1877165340:
                    if (text.equals("package_name")) {
                        octet = 0;
                    }
                    break;
                case -1562235024:
                    if (text.equals("thread_id")) {
                        octet = 1;
                    }
                    break;
                case -1147692044:
                    if (text.equals("address")) {
                        octet = 2;
                    }
                    break;
                case -290474766:
                    if (text.equals("class_name")) {
                        octet = 3;
                    }
                    break;
                case 3575610:
                    if (text.equals("type")) {
                        octet = 4;
                    }
            }

            switch (octet) {
                case 0:
                    i2.c(value2, value.P());
                    break;
                case 1:
                    i2.e(value2, value.F());
                    break;
                case 2:
                    i2.b(value2, value.P());
                    break;
                case 3:
                    i2.d(value2, value.P());
                    break;
                case 4:
                    i2.a(value2, value.e0());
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
