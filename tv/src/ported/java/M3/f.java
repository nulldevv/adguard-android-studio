package M3;

/** SpaceIdFactory.kt */
public final class f {
    public static final M3.f$a b;
    public final java.util.concurrent.atomic.AtomicInteger a;

    static {
        M3.f$a item = new M3.f$a((kotlin.jvm.internal.h) null);
        b = item;
    }

    public f() {
        java.util.concurrent.atomic.AtomicInteger atomicInteger = new java.util.concurrent.atomic.AtomicInteger(0);
        this.a = atomicInteger;
    }

    public f(kotlin.jvm.internal.h item) {
        this();
    }

    public final M3.e a() {
        java.util.concurrent.atomic.AtomicInteger atomicInteger = this.a;
        int value = atomicInteger.getAndIncrement();
        M3.f$b item = new M3.f$b(value);
        return item;
    }
}
