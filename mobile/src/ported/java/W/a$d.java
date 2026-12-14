package W;

/** FilteringLogImpExData.kt */
public final class a$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final W.a$d e;

    static {
        W.a$d item = new W.a$d();
        e = item;
    }

    public a$d() {
        super(1);
    }

    public final G.e a(c4.a arrayView) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        G.e$a item = G.e.Companion;
        String text = arrayView.e();
        return item.a(text);
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        G.e item2 = this.a(item);
        return item2;
    }
}
