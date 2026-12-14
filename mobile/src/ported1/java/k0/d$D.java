package k0;

/** TimelineTerminal_N86.kt */
public final class d$D extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final k0.d$D e;

    static {
        k0.d$D item = new k0.d$D();
        e = item;
    }

    public d$D() {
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
