package io.sentry;

/** Stack.java */
public final class R2$a {
    public final io.sentry.q2 a;
    public volatile io.sentry.X b;
    public volatile io.sentry.V c;

    public R2$a(io.sentry.R2$a item) {
        io.sentry.q2 item2 = item.a;
        this.a = item2;
        io.sentry.X item3 = item.b;
        this.b = item3;
        io.sentry.V item4 = item.c;
        io.sentry.V item5 = item4.j();
        this.c = item5;
    }

    public R2$a(io.sentry.q2 item, io.sentry.X item2, io.sentry.V item3) {
        Object object = io.sentry.util.p.c((Object) item2, "ISentryClient is required.");
        io.sentry.X item4 = (io.sentry.X) object;
        this.b = item4;
        Object object2 = io.sentry.util.p.c((Object) item3, "Scope is required.");
        io.sentry.V item5 = (io.sentry.V) object2;
        this.c = item5;
        Object object3 = io.sentry.util.p.c((Object) item, "Options is required");
        io.sentry.q2 item6 = (io.sentry.q2) object3;
        this.a = item6;
    }

    public io.sentry.X a() {
        return this.b;
    }

    public io.sentry.q2 b() {
        return this.a;
    }

    public io.sentry.V c() {
        return this.c;
    }
}
