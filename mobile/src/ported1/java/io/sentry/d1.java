package io.sentry;

/** SamplingContext.java */
public final class d1 {
    public final io.sentry.Y2 a;
    public final io.sentry.h b;

    public d1(io.sentry.Y2 item, io.sentry.h item2) {
        Object object = io.sentry.util.p.c((Object) item, "transactionContexts is required");
        io.sentry.Y2 item3 = (io.sentry.Y2) object;
        this.a = item3;
        this.b = item2;
    }

    public io.sentry.Y2 a() {
        return this.a;
    }
}
