package k0;

/** TimelineTerminal_N88.kt */
public final class f$M extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final k0.f$M e;

    static {
        k0.f$M item = new k0.f$M();
        e = item;
    }

    public f$M() {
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
