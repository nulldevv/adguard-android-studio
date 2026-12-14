package k0;

/** TimelineTerminal_N86.kt */
public final class d$C extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final k0.d$C e;

    static {
        k0.d$C item = new k0.d$C();
        e = item;
    }

    public d$C() {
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
