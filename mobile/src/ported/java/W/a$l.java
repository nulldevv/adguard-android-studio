package W;

/** FilteringLogImpExData.kt */
public final class a$l extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final W.a$l e;

    static {
        W.a$l item = new W.a$l();
        e = item;
    }

    public a$l() {
        super(2);
    }

    public final void a(c4.b arrayView, String company) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.g((Object) company, "company");
        arrayView.g(company);
    }

    public Object invoke(Object object, Object object2) {
        c4.b item = (c4.b) object;
        String text = (String) object2;
        this.a(item, text);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
