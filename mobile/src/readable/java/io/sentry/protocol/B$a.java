package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import io.sentry.protocol.B;
import io.sentry.protocol.f$a;
import io.sentry.vendor.gson.stream.b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** User.java */
public final class B$a implements h0 {
    public Object a(M0 m02, ILogger iLogger) {
        return this.b(m02, iLogger);
    }

    public B b(M0 m02, ILogger iLogger) {
        m02.m();
        B b4 = new B();
        ConcurrentHashMap concurrentHashMap = null;
        block22: while (m02.peek() == b.NAME) {
            String string2 = m02.a0();
            string2.hashCode();
            int n3 = string2.hashCode();
            int n4 = -1;
            switch (n3) {
                default: {
                    break;
                }
                case 1973722931: {
                    if (!string2.equals("segment")) break;
                    n4 = 8;
                    break;
                }
                case 1480014044: {
                    if (!string2.equals("ip_address")) break;
                    n4 = 7;
                    break;
                }
                case 106069776: {
                    if (!string2.equals("other")) break;
                    n4 = 6;
                    break;
                }
                case 96619420: {
                    if (!string2.equals("email")) break;
                    n4 = 5;
                    break;
                }
                case 3373707: {
                    if (!string2.equals("name")) break;
                    n4 = 4;
                    break;
                }
                case 3076010: {
                    if (!string2.equals("data")) break;
                    n4 = 3;
                    break;
                }
                case 102225: {
                    if (!string2.equals("geo")) break;
                    n4 = 2;
                    break;
                }
                case 3355: {
                    if (!string2.equals("id")) break;
                    n4 = 1;
                    break;
                }
                case -265713450: {
                    if (!string2.equals("username")) break;
                    n4 = 0;
                }
            }
            switch (n4) {
                default: {
                    ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
                    if (concurrentHashMap == null) {
                        concurrentHashMap2 = new ConcurrentHashMap();
                    }
                    m02.T(iLogger, concurrentHashMap2, string2);
                    concurrentHashMap = concurrentHashMap2;
                    continue block22;
                }
                case 8: {
                    B.d(b4, m02.P());
                    continue block22;
                }
                case 7: {
                    B.e(b4, m02.P());
                    continue block22;
                }
                case 6: {
                    if (B.h(b4) != null && !B.h(b4).isEmpty()) continue block22;
                    B.i(b4, io.sentry.util.b.d((Map)m02.y0()));
                    continue block22;
                }
                case 5: {
                    B.a(b4, m02.P());
                    continue block22;
                }
                case 4: {
                    B.f(b4, m02.P());
                    continue block22;
                }
                case 3: {
                    B.i(b4, io.sentry.util.b.d((Map)m02.y0()));
                    continue block22;
                }
                case 2: {
                    B.g(b4, new f$a().b(m02, iLogger));
                    continue block22;
                }
                case 1: {
                    B.b(b4, m02.P());
                    continue block22;
                }
                case 0:
            }
            B.c(b4, m02.P());
        }
        b4.p(concurrentHashMap);
        m02.k();
        return b4;
    }
}
