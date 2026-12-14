package E;

/** FilteringLogEvents.kt */
public final class i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final E.i e;

    static {
        E.i item = new E.i();
        e = item;
    }

    public i() {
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
