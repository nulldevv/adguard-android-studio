package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import io.sentry.i2;
import io.sentry.i2$a;
import io.sentry.protocol.v;
import io.sentry.vendor.gson.stream.b;
import java.util.concurrent.ConcurrentHashMap;

/** SentryStackFrame.java */
public final class v$a implements h0 {
    public Object a(M0 m02, ILogger iLogger) {
        return this.b(m02, iLogger);
    }

    public v b(M0 m02, ILogger iLogger) {
        v v2 = new v();
        m02.m();
        ConcurrentHashMap concurrentHashMap = null;
        block38: while (m02.peek() == b.NAME) {
            String string2 = m02.a0();
            string2.hashCode();
            int n3 = string2.hashCode();
            int n4 = -1;
            switch (n3) {
                default: {
                    break;
                }
                case 1874684019: {
                    if (!string2.equals("platform")) break;
                    n4 = 16;
                    break;
                }
                case 1713445842: {
                    if (!string2.equals("abs_path")) break;
                    n4 = 15;
                    break;
                }
                case 1380938712: {
                    if (!string2.equals("function")) break;
                    n4 = 14;
                    break;
                }
                case 1116694660: {
                    if (!string2.equals("context_line")) break;
                    n4 = 13;
                    break;
                }
                case 410194178: {
                    if (!string2.equals("instruction_addr")) break;
                    n4 = 12;
                    break;
                }
                case 94842689: {
                    if (!string2.equals("colno")) break;
                    n4 = 11;
                    break;
                }
                case 3327275: {
                    if (!string2.equals("lock")) break;
                    n4 = 10;
                    break;
                }
                case -330260936: {
                    if (!string2.equals("symbol_addr")) break;
                    n4 = 9;
                    break;
                }
                case -734768633: {
                    if (!string2.equals("filename")) break;
                    n4 = 8;
                    break;
                }
                case -807062458: {
                    if (!string2.equals("package")) break;
                    n4 = 7;
                    break;
                }
                case -887523944: {
                    if (!string2.equals("symbol")) break;
                    n4 = 6;
                    break;
                }
                case -1052618729: {
                    if (!string2.equals("native")) break;
                    n4 = 5;
                    break;
                }
                case -1068784020: {
                    if (!string2.equals("module")) break;
                    n4 = 4;
                    break;
                }
                case -1102671691: {
                    if (!string2.equals("lineno")) break;
                    n4 = 3;
                    break;
                }
                case -1113875953: {
                    if (!string2.equals("raw_function")) break;
                    n4 = 2;
                    break;
                }
                case -1184392185: {
                    if (!string2.equals("in_app")) break;
                    n4 = 1;
                    break;
                }
                case -1443345323: {
                    if (!string2.equals("image_addr")) break;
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
                    continue block38;
                }
                case 16: {
                    v.b(v2, m02.P());
                    continue block38;
                }
                case 15: {
                    v.m(v2, m02.P());
                    continue block38;
                }
                case 14: {
                    v.c(v2, m02.P());
                    continue block38;
                }
                case 13: {
                    v.n(v2, m02.P());
                    continue block38;
                }
                case 12: {
                    v.f(v2, m02.P());
                    continue block38;
                }
                case 11: {
                    v.l(v2, m02.z());
                    continue block38;
                }
                case 10: {
                    v.i(v2, (i2)m02.q0(iLogger, new i2$a()));
                    continue block38;
                }
                case 9: {
                    v.e(v2, m02.P());
                    continue block38;
                }
                case 8: {
                    v.a(v2, m02.P());
                    continue block38;
                }
                case 7: {
                    v.p(v2, m02.P());
                    continue block38;
                }
                case 6: {
                    v.h(v2, m02.P());
                    continue block38;
                }
                case 5: {
                    v.q(v2, m02.h0());
                    continue block38;
                }
                case 4: {
                    v.j(v2, m02.P());
                    continue block38;
                }
                case 3: {
                    v.k(v2, m02.z());
                    continue block38;
                }
                case 2: {
                    v.g(v2, m02.P());
                    continue block38;
                }
                case 1: {
                    v.o(v2, m02.h0());
                    continue block38;
                }
                case 0:
            }
            v.d(v2, m02.P());
        }
        v2.B(concurrentHashMap);
        m02.k();
        return v2;
    }
}
