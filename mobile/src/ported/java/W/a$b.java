package W;

/** FilteringLogImpExData.kt */
public final class a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final W.a$b e;

    static {
        W.a$b item = new W.a$b();
        e = item;
    }

    public a$b() {
        super(1);
    }

    public final G.g a(c4.a arrayView) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        G.g$a item = G.g.Companion;
        String text = arrayView.e();
        return item.a(text);
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        G.g item2 = this.a(item);
        return item2;
    }
}
