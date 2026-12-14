package Y8;

/** Semaphore.kt */
public final class e {
    public static final int a;
    public static final U8.F b;
    public static final U8.F c;
    public static final U8.F d;
    public static final U8.F e;
    public static final int f;

    private e() {}

    static {
        int value = U8.G.g("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, (Object) null);
        a = value;
        U8.F item = new U8.F("PERMIT");
        b = item;
        U8.F item2 = new U8.F("TAKEN");
        c = item2;
        U8.F item3 = new U8.F("BROKEN");
        d = item3;
        U8.F item4 = new U8.F("CANCELLED");
        e = item4;
        int value2 = U8.G.g("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, (Object) null);
        f = value2;
    }

    public static final Y8.f a(long value, Y8.f item) {
        return Y8.e.h(value, item);
    }

    public static final U8.F b() {
        return Y8.e.d;
    }

    public static final U8.F c() {
        return Y8.e.e;
    }

    public static final int d() {
        return Y8.e.a;
    }

    public static final U8.F e() {
        return Y8.e.b;
    }

    public static final int f() {
        return Y8.e.f;
    }

    public static final U8.F g() {
        return Y8.e.c;
    }

    public static final Y8.f h(long value, Y8.f item) {
        return new Y8.f(value, item, 0);
    }
}
