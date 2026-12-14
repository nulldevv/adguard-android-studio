package io.sentry.transport;

/** R8$$SyntheticClass */
public final class h implements io.sentry.util.j$c {
    public final io.sentry.transport.e$c a;
    public final io.sentry.B1 b;

    public h(io.sentry.transport.e$c item, io.sentry.B1 item2) {
        this.a = item;
        this.b = item2;
    }

    public final void accept(Object object) {
        io.sentry.transport.e$c item = this.a;
        io.sentry.B1 item2 = this.b;
        io.sentry.transport.e$c.e(item, item2, object);
    }
}
