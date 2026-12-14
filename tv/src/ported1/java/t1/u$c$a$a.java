package t1;

/** FiltersStorageImpl.kt */
public final class u$c$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final t1.u$c$a$a e;

    static {
        t1.u$c$a$a item = new t1.u$c$a$a();
        e = item;
    }

    public u$c$a$a() {
        super(1);
    }

    public final Integer a(f3.a arrayView) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        return arrayView.d();
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        Integer integer = this.a(item);
        return integer;
    }
}
