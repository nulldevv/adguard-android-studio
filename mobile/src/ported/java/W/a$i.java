package W;

/** FilteringLogImpExData.kt */
public final class a$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final W.a$i e;

    static {
        W.a$i item = new W.a$i();
        e = item;
    }

    public a$i() {
        super(2);
    }

    public final void a(c4.b arrayView, G.e type) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.g((Object) type, "type");
        String text = type.toJsonString();
        arrayView.g(text);
    }

    public Object invoke(Object object, Object object2) {
        c4.b item = (c4.b) object;
        G.e item2 = (G.e) object2;
        this.a(item, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
