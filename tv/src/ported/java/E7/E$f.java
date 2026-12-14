package E7;

/** TypeDeserializer.kt */
public final class E$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final E7.E$f e;

    static {
        E7.E$f item = new E7.E$f();
        e = item;
    }

    public E$f() {
        super(1);
    }

    public final Integer a(l7.q it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        int value = it.U();
        return Integer.valueOf(value);
    }

    public Object invoke(Object object) {
        l7.q item = (l7.q) object;
        Integer integer = this.a(item);
        return integer;
    }
}
