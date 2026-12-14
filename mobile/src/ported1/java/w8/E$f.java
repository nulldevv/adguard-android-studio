package w8;

/** TypeDeserializer.kt */
public final class E$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final w8.E$f e;

    static {
        w8.E$f item = new w8.E$f();
        e = item;
    }

    public E$f() {
        super(1);
    }

    public final Integer a(d8.q it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        int value = it.U();
        return Integer.valueOf(value);
    }

    public Object invoke(Object object) {
        d8.q item = (d8.q) object;
        Integer integer = this.a(item);
        return integer;
    }
}
