package E1;

/** FiltersStorageImpl.kt */
public final class u$e$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final E1.u$e$a$a e;

    static {
        E1.u$e$a$a item = new E1.u$e$a$a();
        e = item;
    }

    public u$e$a$a() {
        super(1);
    }

    public final String a(c4.a arrayView) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        return arrayView.e();
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        String text = this.a(item);
        return text;
    }
}
