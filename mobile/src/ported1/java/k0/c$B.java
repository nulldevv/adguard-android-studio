package k0;

/** TimelineTerminal_N85.kt */
public final class c$B extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final k0.c$B e;

    static {
        k0.c$B item = new k0.c$B();
        e = item;
    }

    public c$B() {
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
