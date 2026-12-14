package io.sentry.util;

/** SentryRandom.java */
public class u$b extends ThreadLocal {
    public u$b() {
        super();
    }

    public u$b(io.sentry.util.u$a item) {
        this();
    }

    public io.sentry.util.s a() {
        return new io.sentry.util.s();
    }

    public Object initialValue() {
        io.sentry.util.s item = this.a();
        return item;
    }
}
