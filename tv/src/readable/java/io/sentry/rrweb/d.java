package io.sentry.rrweb;

/** RRWebIncrementalSnapshotEvent.java */
public abstract class d extends b {
    public io.sentry.rrweb.d$b j;

    public d(io.sentry.rrweb.d$b value) {
        super(c.IncrementalSnapshot);
        this.j = value;
    }

    public static io.sentry.rrweb.d$b g(d value) {
        return value.j;
    }

    public static io.sentry.rrweb.d$b h(d value, io.sentry.rrweb.d$b value2) {
        value.j = value2;
        return value2;
    }
}
