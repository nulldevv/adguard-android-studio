package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import java.util.HashMap;

/** SentryException.java */
public final class q$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public q b(M0 value, ILogger iLogger) {
        q value2 = new q();
        value.m();
        HashMap hashMap = null;

        while (value.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String text = value.a0();
            text.hashCode();
            int number = text.hashCode();
            byte octet = -1;
            switch (number) {
                case -1562235024:
                    if (text.equals("thread_id")) {
                        octet = 0;
                    }
                    break;
                case -1068784020:
                    if (text.equals("module")) {
                        octet = 1;
                    }
                    break;
                case 3575610:
                    if (text.equals("type")) {
                        octet = 2;
                    }
                    break;
                case 111972721:
                    if (text.equals("value")) {
                        octet = 3;
                    }
                    break;
                case 1225089881:
                    if (text.equals("mechanism")) {
                        octet = 4;
                    }
                    break;
                case 2055832509:
                    if (text.equals("stacktrace")) {
                        octet = 5;
                    }
            }

            switch (octet) {
                case 0:
                    q.d(value2, value.F());
                    break;
                case 1:
                    q.c(value2, value.P());
                    break;
                case 2:
                    q.a(value2, value.P());
                    break;
                case 3:
                    q.b(value2, value.P());
                    break;
                case 4:
                    q.f(value2, (i)value.q0(iLogger, new i$a()));
                    break;
                case 5:
                    q.e(value2, (w)value.q0(iLogger, new w$a()));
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
        value2.q(hashMap);
        return value2;
    }
}
