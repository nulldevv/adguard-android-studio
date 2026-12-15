package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import io.sentry.protocol.v$a;
import io.sentry.protocol.w;
import io.sentry.vendor.gson.stream.b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** SentryStackTrace.java */
public final class w$a implements h0 {
    public Object a(M0 m02, ILogger iLogger) {
        return this.b(m02, iLogger);
    }

    public w b(M0 m02, ILogger iLogger) {
        w w3 = new w();
        m02.m();
        ConcurrentHashMap concurrentHashMap = null;
        block10: while (m02.peek() == b.NAME) {
            String string2 = m02.a0();
            string2.hashCode();
            int n3 = string2.hashCode();
            int n4 = -1;
            switch (n3) {
                default: {
                    break;
                }
                case 284874180: {
                    if (!string2.equals("snapshot")) break;
                    n4 = 2;
                    break;
                }
                case 78226992: {
                    if (!string2.equals("registers")) break;
                    n4 = 1;
                    break;
                }
                case -1266514778: {
                    if (!string2.equals("frames")) break;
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
                    continue block10;
                }
                case 2: {
                    w.c(w3, m02.h0());
                    continue block10;
                }
                case 1: {
                    w.b(w3, io.sentry.util.b.d((Map)m02.y0()));
                    continue block10;
                }
                case 0:
            }
            w.a(w3, m02.H0(iLogger, new v$a()));
        }
        w3.f(concurrentHashMap);
        m02.k();
        return w3;
    }
}
