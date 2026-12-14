package G;

/** FilteringLogEvents.kt */
public final class i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final G.i e;

    static {
        G.i item = new G.i();
        e = item;
    }

    public i() {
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
