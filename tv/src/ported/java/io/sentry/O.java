package io.sentry;

/** IHub.java */
public interface O {
    void b(boolean flag);

    io.sentry.transport.z d();

    boolean e();

    void g(long value);

    void h(io.sentry.e item, io.sentry.C item2);

    io.sentry.a0 i();

    boolean isEnabled();

    io.sentry.O j();

    io.sentry.b0 k();

    void l(io.sentry.e item);

    io.sentry.protocol.r m(io.sentry.B1 item, io.sentry.C item2);

    void n();

    default io.sentry.protocol.r o(io.sentry.B1 item) {
        io.sentry.C item2 = new io.sentry.C();
        return this.m(item, item2);
    }

    void p();

    io.sentry.b0 q(io.sentry.Y2 item, io.sentry.a3 item2);

    default io.sentry.protocol.r r(io.sentry.protocol.y item, io.sentry.V2 item2, io.sentry.C item3) {
        return this.y(item, item2, item3, (io.sentry.V0) null);
    }

    void s(io.sentry.f1 item);

    io.sentry.protocol.r t(io.sentry.r2 item, io.sentry.C item2);

    void u(Throwable throwable, io.sentry.a0 item, String text);

    io.sentry.q2 v();

    default io.sentry.protocol.r w(Throwable throwable) {
        io.sentry.C item = new io.sentry.C();
        return this.x(throwable, item);
    }

    io.sentry.protocol.r x(Throwable throwable, io.sentry.C item);

    io.sentry.protocol.r y(io.sentry.protocol.y item, io.sentry.V2 item2, io.sentry.C item3, io.sentry.V0 item4);

    io.sentry.protocol.r z(io.sentry.a2 item, io.sentry.C item2);
}
