package H8;

/** ArrayMapOwner.kt */
public final class s$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final H8.s e;

    public s$a(H8.s item) {
        super(1);
        this.e = item;
    }

    public final Integer a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        H8.s item = this.e;
        java.util.concurrent.atomic.AtomicInteger atomicInteger = H8.s.a(item);
        int value = atomicInteger.getAndIncrement();
        return Integer.valueOf(value);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        Integer integer = this.a(text);
        return integer;
    }
}
