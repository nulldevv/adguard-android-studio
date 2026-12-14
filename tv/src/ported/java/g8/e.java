package g8;

/** Semaphore.kt */
public final class e {
    public static final int a;
    public static final c8.F b;
    public static final c8.F c;
    public static final c8.F d;
    public static final c8.F e;
    public static final int f;

    private e() {}

    static {
        int value = c8.G.g("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, (Object) null);
        a = value;
        c8.F item = new c8.F("PERMIT");
        b = item;
        c8.F item2 = new c8.F("TAKEN");
        c = item2;
        c8.F item3 = new c8.F("BROKEN");
        d = item3;
        c8.F item4 = new c8.F("CANCELLED");
        e = item4;
        int value2 = c8.G.g("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, (Object) null);
        f = value2;
    }

    public static final g8.f a(long value, g8.f item) {
        return g8.e.h(value, item);
    }

    public static final c8.F b() {
        return g8.e.d;
    }

    public static final c8.F c() {
        return g8.e.e;
    }

    public static final int d() {
        return g8.e.a;
    }

    public static final c8.F e() {
        return g8.e.b;
    }

    public static final int f() {
        return g8.e.f;
    }

    public static final c8.F g() {
        return g8.e.c;
    }

    public static final g8.f h(long value, g8.f item) {
        return new g8.f(value, item, 0);
    }
}
