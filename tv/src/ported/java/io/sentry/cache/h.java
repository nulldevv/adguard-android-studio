package io.sentry.cache;

/** PersistingOptionsObserver.java */
public final class h implements io.sentry.Q {
    public final io.sentry.q2 a;

    public h(io.sentry.q2 item) {
        this.a = item;
    }

    public static Object b(io.sentry.q2 item, String text, Class type) {
        return io.sentry.cache.h.j(item, text, type, (io.sentry.h0) null);
    }

    public static Object j(io.sentry.q2 item, String text, Class type, io.sentry.h0 item2) {
        return io.sentry.cache.d.c(item, ".options-cache", text, type, item2);
    }

    public final void a(String text) {
        io.sentry.q2 item = this.a;
        io.sentry.cache.d.a(item, ".options-cache", text);
    }

    public void c(java.util.Map map) {
        this.k((Object) map, "tags.json");
    }

    public void d(String text) {
        if (text != null) {
            this.k((Object) text, "environment.json");
            return;
        }
        this.a("environment.json");
    }

    public void e(io.sentry.protocol.p item) {
        if (item != null) {
            this.k((Object) item, "sdk-version.json");
            return;
        }
        this.a("sdk-version.json");
    }

    public void f(String text) {
        if (text != null) {
            this.k((Object) text, "dist.json");
            return;
        }
        this.a("dist.json");
    }

    public void g(Double item) {
        if (item != null) {
            String text = item.toString();
            this.k((Object) text, "replay-error-sample-rate.json");
            return;
        }
        this.a("replay-error-sample-rate.json");
    }

    public void h(String text) {
        if (text != null) {
            this.k((Object) text, "proguard-uuid.json");
            return;
        }
        this.a("proguard-uuid.json");
    }

    public void i(String text) {
        if (text != null) {
            this.k((Object) text, "release.json");
            return;
        }
        this.a("release.json");
    }

    public final void k(Object object, String text) {
        io.sentry.q2 item = this.a;
        io.sentry.cache.d.d(item, object, ".options-cache", text);
    }
}
