package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import io.sentry.protocol.i;
import io.sentry.protocol.i$a;
import io.sentry.protocol.q;
import io.sentry.protocol.w;
import io.sentry.protocol.w$a;
import io.sentry.vendor.gson.stream.b;
import java.util.HashMap;

/** SentryException.java */
public final class q$a implements h0 {
    public Object a(M0 m02, ILogger iLogger) {
        return this.b(m02, iLogger);
    }

    public q b(M0 m02, ILogger iLogger) {
        q q3 = new q();
        m02.l();
        HashMap hashMap = null;
        block16: while (m02.peek() == b.NAME) {
            String string2 = m02.Z();
            string2.hashCode();
            int n3 = string2.hashCode();
            int n4 = -1;
            switch (n3) {
                default: {
                    break;
                }
                case 2055832509: {
                    if (!string2.equals("stacktrace")) break;
                    n4 = 5;
                    break;
                }
                case 1225089881: {
                    if (!string2.equals("mechanism")) break;
                    n4 = 4;
                    break;
                }
                case 111972721: {
                    if (!string2.equals("value")) break;
                    n4 = 3;
                    break;
                }
                case 3575610: {
                    if (!string2.equals("type")) break;
                    n4 = 2;
                    break;
                }
                case -1068784020: {
                    if (!string2.equals("module")) break;
                    n4 = 1;
                    break;
                }
                case -1562235024: {
                    if (!string2.equals("thread_id")) break;
                    n4 = 0;
                }
            }
            switch (n4) {
                default: {
                    HashMap hashMap2 = hashMap;
                    if (hashMap == null) {
                        hashMap2 = new HashMap();
                    }
                    m02.V(iLogger, hashMap2, string2);
                    hashMap = hashMap2;
                    continue block16;
                }
                case 5: {
                    q.e(q3, (w)m02.p0(iLogger, new w$a()));
                    continue block16;
                }
                case 4: {
                    q.f(q3, (i)m02.p0(iLogger, new i$a()));
                    continue block16;
                }
                case 3: {
                    q.b(q3, m02.P());
                    continue block16;
                }
                case 2: {
                    q.a(q3, m02.P());
                    continue block16;
                }
                case 1: {
                    q.c(q3, m02.P());
                    continue block16;
                }
                case 0:
            }
            q.d(q3, m02.D());
        }
        m02.j();
        q3.q(hashMap);
        return q3;
    }
}
