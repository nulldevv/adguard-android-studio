package io.sentry;

/** NoOpHub.java */
public final class z0 implements io.sentry.O {
    public static final io.sentry.z0 j;
    public final io.sentry.q2 e;
    public final io.sentry.metrics.g i;

    static {
        io.sentry.z0 item = new io.sentry.z0();
        j = item;
    }

    public z0() {
        io.sentry.q2 item = io.sentry.q2.empty();
        this.e = item;
        io.sentry.metrics.i item2 = io.sentry.metrics.i.f();
        io.sentry.metrics.g item3 = new io.sentry.metrics.g((io.sentry.metrics.g$a) item2);
        this.i = item3;
    }

    public static io.sentry.z0 a() {
        return io.sentry.z0.j;
    }

    public void b(boolean flag) {

    }

    public Object clone() {
        io.sentry.O item = this.j();
        return item;
    }

    public io.sentry.transport.z d() {
        return null;
    }

    public boolean e() {
        return true;
    }

    public void g(long value) {

    }

    public void h(io.sentry.e item, io.sentry.C item2) {

    }

    public io.sentry.a0 i() {
        return null;
    }

    public boolean isEnabled() {
        return false;
    }

    public io.sentry.O j() {
        io.sentry.z0 item = io.sentry.z0.j;
        return item;
    }

    public io.sentry.b0 k() {
        return null;
    }

    public void l(io.sentry.e item) {

    }

    public io.sentry.protocol.r m(io.sentry.B1 item, io.sentry.C item2) {
        return io.sentry.protocol.r.i;
    }

    public void n() {

    }

    public void p() {

    }

    public io.sentry.b0 q(io.sentry.Y2 item, io.sentry.a3 item2) {
        io.sentry.I0 item3 = io.sentry.I0.y();
        return item3;
    }

    public void s(io.sentry.f1 item) {

    }

    public io.sentry.protocol.r t(io.sentry.r2 item, io.sentry.C item2) {
        return io.sentry.protocol.r.i;
    }

    public void u(Throwable throwable, io.sentry.a0 item, String text) {

    }

    public io.sentry.q2 v() {
        return this.e;
    }

    public io.sentry.protocol.r x(Throwable throwable, io.sentry.C item) {
        return io.sentry.protocol.r.i;
    }

    public io.sentry.protocol.r y(io.sentry.protocol.y item, io.sentry.V2 item2, io.sentry.C item3, io.sentry.V0 item4) {
        return io.sentry.protocol.r.i;
    }

    public io.sentry.protocol.r z(io.sentry.a2 item, io.sentry.C item2) {
        return io.sentry.protocol.r.i;
    }
}
