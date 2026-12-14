package W;

/** FilteringLogImpExData.kt */
public final class a$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final W.a$g e;

    static {
        W.a$g item = new W.a$g();
        e = item;
    }

    public a$g() {
        super(2);
    }

    public final void a(c4.b arrayView, G.g type) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.g((Object) type, "type");
        String text = type.toJsonString();
        arrayView.g(text);
    }

    public Object invoke(Object object, Object object2) {
        c4.b item = (c4.b) object;
        G.g item2 = (G.g) object2;
        this.a(item, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
