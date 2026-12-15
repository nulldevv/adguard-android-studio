package io.sentry;

import io.sentry.ILogger;
import io.sentry.N0;
import io.sentry.r0;
import io.sentry.util.p;
import io.sentry.util.v;
import java.util.UUID;

/** SpanId.java */
public final class N2 implements r0 {
    public static final N2 i = new N2(new UUID(0L, 0L));
    public final String e;

    public N2() {
        this(UUID.randomUUID());
    }

    public N2(String string2) {
        this.e = (String)p.c((Object)string2, (String)"value is required");
    }

    public N2(UUID uUID) {
        this(v.f(uUID.toString()).replace("-", "").substring(0, 16));
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null && N2.class == object.getClass()) {
            object = (N2)object;
            return this.e.equals(((N2)object).e);
        }
        return false;
    }

    public int hashCode() {
        return this.e.hashCode();
    }

    public void serialize(N0 n02, ILogger iLogger) {
        n02.c(this.e);
    }

    public String toString() {
        return this.e;
    }
}
