package k0;

/** TimelineTerminal_N87.kt */
public final class e$L extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final k0.e$L e;

    static {
        k0.e$L item = new k0.e$L();
        e = item;
    }

    public e$L() {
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
