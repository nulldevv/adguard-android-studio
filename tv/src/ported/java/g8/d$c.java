package g8;

/** Semaphore.kt */
public final class d$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public static final g8.d$c e;

    static {
        g8.d$c item = new g8.d$c();
        e = item;
    }

    public d$c() {
        super(2, g8.e.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        long value = number.longValue();
        g8.f item = (g8.f) object2;
        g8.f item2 = this.t(value, item);
        return item2;
    }

    public final g8.f t(long value, g8.f item) {
        return g8.e.a(value, item);
    }
}
