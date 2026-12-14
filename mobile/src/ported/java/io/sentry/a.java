package io.sentry;

/** AsyncHttpTransportFactory.java */
public final class a implements io.sentry.d0 {
    public a() {}

    public io.sentry.transport.q a(io.sentry.q2 item, io.sentry.b1 item2) {
        io.sentry.util.p.c((Object) item, "options is required");
        io.sentry.util.p.c((Object) item2, "requestDetails is required");
        io.sentry.transport.z item3 = new io.sentry.transport.z(item);
        io.sentry.transport.r item4 = item.getTransportGate();
        io.sentry.transport.e item5 = new io.sentry.transport.e(item, item3, item4, item2);
        return item5;
    }
}
