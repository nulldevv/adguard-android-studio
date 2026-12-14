package W;

/** FilteringLogImpExData.kt */
public final class a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final W.a$c e;

    static {
        W.a$c item = new W.a$c();
        e = item;
    }

    public a$c() {
        super(1);
    }

    public final G.f a(c4.a arrayView) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        G.f$a item = G.f.Companion;
        String text = arrayView.e();
        return item.a(text);
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        G.f item2 = this.a(item);
        return item2;
    }
}
