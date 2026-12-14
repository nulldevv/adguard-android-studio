package S;

/** FilteringLogImpExData.kt */
public final class a$l extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final S.a$l e;

    static {
        S.a$l item = new S.a$l();
        e = item;
    }

    public a$l() {
        super(2);
    }

    public final void a(f3.b arrayView, String company) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.f((Object) company, "company");
        arrayView.d(company);
    }

    public Object invoke(Object object, Object object2) {
        f3.b item = (f3.b) object;
        String text = (String) object2;
        this.a(item, text);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
