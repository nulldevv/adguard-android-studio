package io.sentry;

/** PropagationContext.java */
public final class X0 {
    public io.sentry.protocol.r a;
    public io.sentry.N2 b;
    public io.sentry.N2 c;
    public Boolean d;
    public io.sentry.d e;

    public X0() {
        this(new io.sentry.protocol.r(), new io.sentry.N2(), (io.sentry.N2) null, (io.sentry.d) null, (Boolean) null);
    }

    public X0(io.sentry.X0 item) {
        this(item.e(), item.d(), item.c(), io.sentry.X0.a(item.b()), item.f());
    }

    public X0(io.sentry.protocol.r item, io.sentry.N2 item2, io.sentry.N2 item3, io.sentry.d item4, Boolean item5) {
        this.a = item;
        this.b = item2;
        this.c = item3;
        this.e = item4;
        this.d = item5;
    }

    public static io.sentry.d a(io.sentry.d item) {
        if (item == null) {
            return null;
        }
        return new io.sentry.d(item);
    }

    public io.sentry.d b() {
        return this.e;
    }

    public io.sentry.N2 c() {
        return this.c;
    }

    public io.sentry.N2 d() {
        return this.b;
    }

    public io.sentry.protocol.r e() {
        return this.a;
    }

    public Boolean f() {
        return this.d;
    }

    public void g(io.sentry.d item) {
        this.e = item;
    }

    public io.sentry.L2 h() {
        io.sentry.protocol.r item = this.a;
        io.sentry.N2 item2 = this.b;
        io.sentry.L2 item3 = new io.sentry.L2(item, item2, "default", (io.sentry.N2) null, (io.sentry.X2) null);
        item3.m("auto");
        return item3;
    }

    public io.sentry.V2 i() {
        io.sentry.d item = this.e;
        if (item == null) {
            return null;
        }
        return item.H();
    }
}
