package W;

/** FilteringLogImpExData.kt */
public final class a$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final W.a$h e;

    static {
        W.a$h item = new W.a$h();
        e = item;
    }

    public a$h() {
        super(2);
    }

    public final void a(c4.b arrayView, G.f origin) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.g((Object) origin, "origin");
        String text = origin.toJsonString();
        arrayView.g(text);
    }

    public Object invoke(Object object, Object object2) {
        c4.b item = (c4.b) object;
        G.f item2 = (G.f) object2;
        this.a(item, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
