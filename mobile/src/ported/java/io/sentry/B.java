package io.sentry;

/** FullyDisplayedReporter.java */
public final class B {
    public static final io.sentry.B b;
    public final java.util.List a;

    static {
        io.sentry.B item = new io.sentry.B();
        b = item;
    }

    public B() {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = new java.util.concurrent.CopyOnWriteArrayList();
        this.a = copyOnWriteArrayList;
    }

    public static io.sentry.B a() {
        return io.sentry.B.b;
    }

    public void b(io.sentry.B$a item) {
        java.util.List list = this.a;
        list.add((Object) item);
    }
}
