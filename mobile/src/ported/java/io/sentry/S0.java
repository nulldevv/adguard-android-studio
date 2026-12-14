package io.sentry;

/** PerformanceCollectionData.java */
public final class S0 {
    public io.sentry.v0 a;
    public io.sentry.g b;

    public S0() {
        this.a = null;
        this.b = null;
    }

    public void a(io.sentry.g item) {
        if (item == null) {
            return;
        }
        this.b = item;
    }

    public void b(io.sentry.v0 item) {
        if (item == null) {
            return;
        }
        this.a = item;
    }

    public io.sentry.g c() {
        return this.b;
    }

    public io.sentry.v0 d() {
        return this.a;
    }
}
