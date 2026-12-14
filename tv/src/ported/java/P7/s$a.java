package P7;

/** ArrayMapOwner.kt */
public final class s$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final P7.s e;

    public s$a(P7.s item) {
        super(1);
        this.e = item;
    }

    public final Integer a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        P7.s item = this.e;
        java.util.concurrent.atomic.AtomicInteger atomicInteger = P7.s.a(item);
        int value = atomicInteger.getAndIncrement();
        return Integer.valueOf(value);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        Integer integer = this.a(text);
        return integer;
    }
}
