package io.sentry.transport;

/** R8$$SyntheticClass */
public final class f implements io.sentry.util.j$a {
    public final io.sentry.transport.e$c a;
    public final io.sentry.transport.B b;

    public f(io.sentry.transport.e$c item, io.sentry.transport.B item2) {
        this.a = item;
        this.b = item2;
    }

    public final void accept(Object object) {
        io.sentry.transport.e$c item = this.a;
        io.sentry.transport.B item2 = this.b;
        io.sentry.hints.p item3 = (io.sentry.hints.p) object;
        io.sentry.transport.e$c.a(item, item2, item3);
    }
}
