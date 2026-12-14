package io.sentry;

/** ISentryClient.java */
public interface X {
    void a(io.sentry.F2 item, io.sentry.C item2);

    void b(boolean flag);

    io.sentry.protocol.r c(io.sentry.r2 item, io.sentry.V item2, io.sentry.C item3);

    io.sentry.transport.z d();

    default boolean e() {
        return true;
    }

    void g(long value);

    io.sentry.protocol.r h(io.sentry.protocol.y item, io.sentry.V2 item2, io.sentry.V item3, io.sentry.C item4, io.sentry.V0 item5);

    io.sentry.protocol.r i(io.sentry.a2 item, io.sentry.V item2, io.sentry.C item3);

    io.sentry.protocol.r m(io.sentry.B1 item, io.sentry.C item2);

    default io.sentry.protocol.r o(io.sentry.B1 item) {
        return this.m(item, (io.sentry.C) null);
    }
}
