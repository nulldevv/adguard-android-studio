package io.sentry;

/** HubAdapter.java */
public final class K implements io.sentry.O {
    public static final io.sentry.K e;

    static {
        io.sentry.K item = new io.sentry.K();
        e = item;
    }

    public K() {}

    public static io.sentry.K a() {
        return io.sentry.K.e;
    }

    public void b(boolean flag) {
        io.sentry.r1.k();
    }

    public Object clone() {
        io.sentry.O item = this.j();
        return item;
    }

    public io.sentry.transport.z d() {
        io.sentry.O item = io.sentry.r1.p();
        return item.d();
    }

    public boolean e() {
        return io.sentry.r1.w();
    }

    public void g(long value) {
        io.sentry.r1.o(value);
    }

    public void h(io.sentry.e item, io.sentry.C item2) {
        io.sentry.r1.f(item, item2);
    }

    public io.sentry.a0 i() {
        io.sentry.O item = io.sentry.r1.p();
        return item.i();
    }

    public boolean isEnabled() {
        return io.sentry.r1.v();
    }

    public io.sentry.O j() {
        io.sentry.O item = io.sentry.r1.p();
        return item.j();
    }

    public io.sentry.b0 k() {
        io.sentry.O item = io.sentry.r1.p();
        return item.k();
    }

    public void l(io.sentry.e item) {
        io.sentry.C item2 = new io.sentry.C();
        this.h(item, item2);
    }

    public io.sentry.protocol.r m(io.sentry.B1 item, io.sentry.C item2) {
        io.sentry.O item3 = io.sentry.r1.p();
        return item3.m(item, item2);
    }

    public void n() {
        io.sentry.r1.m();
    }

    public void p() {
        io.sentry.r1.D();
    }

    public io.sentry.b0 q(io.sentry.Y2 item, io.sentry.a3 item2) {
        return io.sentry.r1.E(item, item2);
    }

    public void s(io.sentry.f1 item) {
        io.sentry.r1.l(item);
    }

    public io.sentry.protocol.r t(io.sentry.r2 item, io.sentry.C item2) {
        io.sentry.O item3 = io.sentry.r1.p();
        return item3.t(item, item2);
    }

    public void u(Throwable throwable, io.sentry.a0 item, String text) {
        io.sentry.O item2 = io.sentry.r1.p();
        item2.u(throwable, item, text);
    }

    public io.sentry.q2 v() {
        io.sentry.O item = io.sentry.r1.p();
        return item.v();
    }

    public io.sentry.protocol.r x(Throwable throwable, io.sentry.C item) {
        return io.sentry.r1.j(throwable, item);
    }

    public io.sentry.protocol.r y(io.sentry.protocol.y item, io.sentry.V2 item2, io.sentry.C item3, io.sentry.V0 item4) {
        io.sentry.O item5 = io.sentry.r1.p();
        return item5.y(item, item2, item3, item4);
    }

    public io.sentry.protocol.r z(io.sentry.a2 item, io.sentry.C item2) {
        return io.sentry.r1.h(item, item2);
    }
}
