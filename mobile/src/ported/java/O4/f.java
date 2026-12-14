package O4;

/** SpaceIdFactory.kt */
public final class f {
    public static final O4.f$a b;
    public final java.util.concurrent.atomic.AtomicInteger a;

    static {
        O4.f$a item = new O4.f$a((kotlin.jvm.internal.h) null);
        b = item;
    }

    public f() {
        java.util.concurrent.atomic.AtomicInteger atomicInteger = new java.util.concurrent.atomic.AtomicInteger(0);
        this.a = atomicInteger;
    }

    public f(kotlin.jvm.internal.h item) {
        this();
    }

    public final O4.e a() {
        java.util.concurrent.atomic.AtomicInteger atomicInteger = this.a;
        int value = atomicInteger.getAndIncrement();
        O4.f$b item = new O4.f$b(value);
        return item;
    }
}
