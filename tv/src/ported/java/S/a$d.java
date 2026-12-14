package S;

/** FilteringLogImpExData.kt */
public final class a$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final S.a$d e;

    static {
        S.a$d item = new S.a$d();
        e = item;
    }

    public a$d() {
        super(1);
    }

    public final E.e a(f3.a arrayView) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        E.e$a item = E.e.Companion;
        String text = arrayView.e();
        return item.a(text);
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        E.e item2 = this.a(item);
        return item2;
    }
}
