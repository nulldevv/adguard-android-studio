package io.sentry.transport;

/** ITransport.java */
public interface q extends java.io.Closeable {
    void Q(io.sentry.B1 item, io.sentry.C item2);

    void b(boolean flag);

    io.sentry.transport.z d();

    default boolean e() {
        return true;
    }

    void g(long value);

    default void t0(io.sentry.B1 item) {
        io.sentry.C item2 = new io.sentry.C();
        this.Q(item, item2);
    }
}
