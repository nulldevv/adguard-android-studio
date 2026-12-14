package Y8;

/** Semaphore.kt */
public final class d$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public static final Y8.d$c e;

    static {
        Y8.d$c item = new Y8.d$c();
        e = item;
    }

    public d$c() {
        super(2, Y8.e.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
    }

    public final Y8.f b(long value, Y8.f item) {
        return Y8.e.a(value, item);
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        long value = number.longValue();
        Y8.f item = (Y8.f) object2;
        Y8.f item2 = this.b(value, item);
        return item2;
    }
}
