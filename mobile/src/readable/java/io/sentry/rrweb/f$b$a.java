package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import io.sentry.rrweb.f$b;
import io.sentry.vendor.gson.stream.b;
import java.util.HashMap;

/** RRWebInteractionMoveEvent.java */
public final class f$b$a implements h0 {
    public Object a(M0 m02, ILogger iLogger) {
        return this.b(m02, iLogger);
    }

    public f$b b(M0 m02, ILogger iLogger) {
        m02.m();
        f$b f$b = new f$b();
        HashMap hashMap = null;
        block12: while (m02.peek() == b.NAME) {
            String string2 = m02.a0();
            string2.hashCode();
            int n3 = string2.hashCode();
            int n4 = -1;
            switch (n3) {
                default: {
                    break;
                }
                case 665490880: {
                    if (!string2.equals("timeOffset")) break;
                    n4 = 3;
                    break;
                }
                case 3355: {
                    if (!string2.equals("id")) break;
                    n4 = 2;
                    break;
                }
                case 121: {
                    if (!string2.equals("y")) break;
                    n4 = 1;
                    break;
                }
                case 120: {
                    if (!string2.equals("x")) break;
                    n4 = 0;
                }
            }
            switch (n4) {
                default: {
                    HashMap hashMap2 = hashMap;
                    if (hashMap == null) {
                        hashMap2 = new HashMap();
                    }
                    m02.T(iLogger, hashMap2, string2);
                    hashMap = hashMap2;
                    continue block12;
                }
                case 3: {
                    f$b.d(f$b, m02.B0());
                    continue block12;
                }
                case 2: {
                    f$b.a(f$b, m02.e0());
                    continue block12;
                }
                case 1: {
                    f$b.c(f$b, m02.M());
                    continue block12;
                }
                case 0:
            }
            f$b.b(f$b, m02.M());
        }
        f$b.h(hashMap);
        m02.k();
        return f$b;
    }
}
