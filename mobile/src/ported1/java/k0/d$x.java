package k0;

/** TimelineTerminal_N86.kt */
public final class d$x extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final k0.d$x e;

    static {
        k0.d$x item = new k0.d$x();
        e = item;
    }

    public d$x() {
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
