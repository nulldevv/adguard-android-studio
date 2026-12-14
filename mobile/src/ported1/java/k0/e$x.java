package k0;

/** TimelineTerminal_N87.kt */
public final class e$x extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final k0.e$x e;

    static {
        k0.e$x item = new k0.e$x();
        e = item;
    }

    public e$x() {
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
