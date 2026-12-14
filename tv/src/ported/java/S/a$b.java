package S;

/** FilteringLogImpExData.kt */
public final class a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final S.a$b e;

    static {
        S.a$b item = new S.a$b();
        e = item;
    }

    public a$b() {
        super(1);
    }

    public final E.g a(f3.a arrayView) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        E.g$a item = E.g.Companion;
        String text = arrayView.e();
        return item.a(text);
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        E.g item2 = this.a(item);
        return item2;
    }
}
