package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import io.sentry.protocol.DebugImage$a;
import io.sentry.protocol.d;
import io.sentry.protocol.o;
import io.sentry.protocol.o$a;
import io.sentry.vendor.gson.stream.b;
import java.util.HashMap;

/** DebugMeta.java */
public final class d$a implements h0 {
    public Object a(M0 m02, ILogger iLogger) {
        return this.b(m02, iLogger);
    }

    public d b(M0 m02, ILogger iLogger) {
        d d4 = new d();
        m02.l();
        HashMap hashMap = null;
        while (m02.peek() == b.NAME) {
            String string2 = m02.Z();
            string2.hashCode();
            if (!string2.equals("images")) {
                if (!string2.equals("sdk_info")) {
                    HashMap hashMap2 = hashMap;
                    if (hashMap == null) {
                        hashMap2 = new HashMap();
                    }
                    m02.V(iLogger, hashMap2, string2);
                    hashMap = hashMap2;
                    continue;
                }
                d.a(d4, (o)m02.p0(iLogger, new o$a()));
                continue;
            }
            d.b(d4, m02.C0(iLogger, new DebugImage$a()));
        }
        m02.j();
        d4.e(hashMap);
        return d4;
    }
}
