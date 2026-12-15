package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import io.sentry.vendor.gson.stream.b;
import java.util.HashMap;

/** SdkInfo.java */
public final class o$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public o b(M0 value, ILogger iLogger) {
        o value2 = new o();
        value.m();
        HashMap hashMap = null;

        while (value.peek() == b.NAME) {
            String text = value.a0();
            text.hashCode();
            int number = text.hashCode();
            byte octet = -1;
            switch (number) {
                case 270207856:
                    if (text.equals("sdk_name")) {
                        octet = 0;
                    }
                    break;
                case 696101379:
                    if (text.equals("version_patchlevel")) {
                        octet = 1;
                    }
                    break;
                case 1111241618:
                    if (text.equals("version_major")) {
                        octet = 2;
                    }
                    break;
                case 1111483790:
                    if (text.equals("version_minor")) {
                        octet = 3;
                    }
            }

            switch (octet) {
                case 0:
                    o.a(value2, value.P());
                    break;
                case 1:
                    o.d(value2, value.z());
                    break;
                case 2:
                    o.b(value2, value.z());
                    break;
                case 3:
                    o.c(value2, value.z());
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
        value2.e(hashMap);
        return value2;
    }
}
