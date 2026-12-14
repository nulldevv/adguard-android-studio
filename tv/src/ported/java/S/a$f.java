package S;

/** FilteringLogImpExData.kt */
public final class a$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final S.a$f e;

    static {
        S.a$f item = new S.a$f();
        e = item;
    }

    public a$f() {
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
