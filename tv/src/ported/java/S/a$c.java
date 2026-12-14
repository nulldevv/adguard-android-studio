package S;

/** FilteringLogImpExData.kt */
public final class a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final S.a$c e;

    static {
        S.a$c item = new S.a$c();
        e = item;
    }

    public a$c() {
        super(1);
    }

    public final E.f a(f3.a arrayView) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        E.f$a item = E.f.Companion;
        String text = arrayView.e();
        return item.a(text);
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        E.f item2 = this.a(item);
        return item2;
    }
}
