package io.sentry;

/** SentryEnvelope.java */
public final class B1 {
    public final io.sentry.C1 a;
    public final Iterable b;

    public B1(io.sentry.C1 item, Iterable iterable) {
        Object object = io.sentry.util.p.c((Object) item, "SentryEnvelopeHeader is required.");
        io.sentry.C1 item2 = (io.sentry.C1) object;
        this.a = item2;
        Object object2 = io.sentry.util.p.c((Object) iterable, "SentryEnvelope items are required.");
        Iterable iterable2 = (Iterable) object2;
        this.b = iterable2;
    }

    public B1(io.sentry.protocol.r item, io.sentry.protocol.p item2, io.sentry.Y1 item3) {
        io.sentry.util.p.c((Object) item3, "SentryEnvelopeItem is required.");
        io.sentry.C1 item4 = new io.sentry.C1(item, item2);
        this.a = item4;
        java.util.ArrayList arrayList = new java.util.ArrayList(1);
        ((java.util.List) arrayList).add((Object) item3);
        this.b = arrayList;
    }

    public static io.sentry.B1 a(io.sentry.Z item, io.sentry.F2 item2, io.sentry.protocol.p item3) {
        io.sentry.util.p.c((Object) item, "Serializer is required.");
        io.sentry.util.p.c((Object) item2, "session is required.");
        io.sentry.Y1 item4 = io.sentry.Y1.C(item, item2);
        return new io.sentry.B1((io.sentry.protocol.r) null, item3, item4);
    }

    public io.sentry.C1 b() {
        return this.a;
    }

    public Iterable c() {
        return this.b;
    }
}
