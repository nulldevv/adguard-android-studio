package W;

/** FilteringLogImpExData.kt */
public final class a$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final W.a$f e;

    static {
        W.a$f item = new W.a$f();
        e = item;
    }

    public a$f() {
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
