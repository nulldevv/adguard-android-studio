package t1;

/** FiltersStorageImpl.kt */
public final class u$d$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final t1.u$d$a$a e;

    static {
        t1.u$d$a$a item = new t1.u$d$a$a();
        e = item;
    }

    public u$d$a$a() {
        super(1);
    }

    public final String a(f3.a arrayView) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        return arrayView.e();
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        String text = this.a(item);
        return text;
    }
}
