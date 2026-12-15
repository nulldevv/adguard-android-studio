package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.L2$a;
import io.sentry.M0;
import io.sentry.h0;
import io.sentry.protocol.a$a;
import io.sentry.protocol.b$a;
import io.sentry.protocol.c;
import io.sentry.protocol.e$a;
import io.sentry.protocol.g$a;
import io.sentry.protocol.l$a;
import io.sentry.protocol.n$a;
import io.sentry.protocol.t$a;
import io.sentry.vendor.gson.stream.b;
import java.util.AbstractMap;

/** Contexts.java */
public final class c$a implements h0 {
    public Object a(M0 m02, ILogger iLogger) {
        return this.b(m02, iLogger);
    }

    public c b(M0 m02, ILogger iLogger) {
        c c4 = new c();
        m02.m();
        block20: while (m02.peek() == b.NAME) {
            String string2 = m02.a0();
            string2.hashCode();
            int n3 = string2.hashCode();
            int n4 = -1;
            switch (n3) {
                default: {
                    break;
                }
                case 1550962648: {
                    if (!string2.equals("runtime")) break;
                    n4 = 7;
                    break;
                }
                case 150940456: {
                    if (!string2.equals("browser")) break;
                    n4 = 6;
                    break;
                }
                case 110620997: {
                    if (!string2.equals("trace")) break;
                    n4 = 5;
                    break;
                }
                case 102572: {
                    if (!string2.equals("gpu")) break;
                    n4 = 4;
                    break;
                }
                case 96801: {
                    if (!string2.equals("app")) break;
                    n4 = 3;
                    break;
                }
                case 3556: {
                    if (!string2.equals("os")) break;
                    n4 = 2;
                    break;
                }
                case -340323263: {
                    if (!string2.equals("response")) break;
                    n4 = 1;
                    break;
                }
                case -1335157162: {
                    if (!string2.equals("device")) break;
                    n4 = 0;
                }
            }
            switch (n4) {
                default: {
                    Object object = m02.y0();
                    if (object == null) continue block20;
                    ((AbstractMap)c4).put(string2, object);
                    continue block20;
                }
                case 7: {
                    c4.l(new t$a().b(m02, iLogger));
                    continue block20;
                }
                case 6: {
                    c4.g(new b$a().b(m02, iLogger));
                    continue block20;
                }
                case 5: {
                    c4.m(new L2$a().b(m02, iLogger));
                    continue block20;
                }
                case 4: {
                    c4.i(new g$a().b(m02, iLogger));
                    continue block20;
                }
                case 3: {
                    c4.f(new a$a().b(m02, iLogger));
                    continue block20;
                }
                case 2: {
                    c4.j(new l$a().b(m02, iLogger));
                    continue block20;
                }
                case 1: {
                    c4.k(new n$a().b(m02, iLogger));
                    continue block20;
                }
                case 0:
            }
            c4.h(new e$a().b(m02, iLogger));
        }
        m02.k();
        return c4;
    }
}
