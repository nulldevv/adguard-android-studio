package E1;

/** FiltersStorageImpl.kt */
public final class u$c$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final E1.u$c$a$a e;

    static {
        E1.u$c$a$a item = new E1.u$c$a$a();
        e = item;
    }

    public u$c$a$a() {
        super(1);
    }

    public final Integer a(c4.a arrayView) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        return arrayView.d();
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        Integer integer = this.a(item);
        return integer;
    }
}
