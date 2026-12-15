package io.sentry;

import io.sentry.protocol.t;

/** SentryRuntimeEventProcessor.java */
public final class t2 implements y {
    public final String e;
    public final String i;

    public t2() {
        this(System.getProperty("java.version"), System.getProperty("java.vendor"));
    }

    public t2(String text, String text2) {
        this.e = text;
        this.i = text2;
    }

    public final u1 a(u1 value) {
        if (value.C().d() == null) {
            value.C().l(new t());
        }

        t value2 = value.C().d();
        if (value2 != null && value2.d() == null && value2.e() == null) {
            value2.f(this.i);
            value2.h(this.e);
        }

        return value;
    }

    public a2 i(a2 value, C value2) {
        return (a2)this.a(value);
    }

    public io.sentry.protocol.y n(io.sentry.protocol.y value, C value2) {
        return (io.sentry.protocol.y)this.a(value);
    }
}
