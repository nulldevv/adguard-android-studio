package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import io.sentry.vendor.gson.stream.b;
import java.util.HashMap;

/** RRWebInteractionMoveEvent.java */
public final class f$b$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public f$b b(M0 value, ILogger iLogger) {
        value.l();
        f$b value2 = new f$b();
        HashMap hashMap = null;

        while (value.peek() == b.NAME) {
            String text = value.Z();
            text.hashCode();
            int number = text.hashCode();
            byte octet = -1;
            switch (number) {
                case 120:
                    if (text.equals("x")) {
                        octet = 0;
                    }
                    break;
                case 121:
                    if (text.equals("y")) {
                        octet = 1;
                    }
                    break;
                case 3355:
                    if (text.equals("id")) {
                        octet = 2;
                    }
                    break;
                case 665490880:
                    if (text.equals("timeOffset")) {
                        octet = 3;
                    }
            }

            switch (octet) {
                case 0:
                    f$b.b(value2, value.M());
                    break;
                case 1:
                    f$b.c(value2, value.M());
                    break;
                case 2:
                    f$b.a(value2, value.e0());
                    break;
                case 3:
                    f$b.d(value2, value.x0());
                    break;
                default:
                    HashMap hashMap2 = hashMap;
                    if (hashMap == null) {
                        hashMap2 = new HashMap();
                    }

                    value.V(iLogger, hashMap2, text);
                    hashMap = hashMap2;
            }
        }

        value2.h(hashMap);
        value.j();
        return value2;
    }
}
