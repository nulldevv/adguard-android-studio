package U;

/** HttpsFilteringSettingsImpExData.kt */
public final class a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final U.a$b e;

    static {
        U.a$b item = new U.a$b();
        e = item;
    }

    public a$b() {
        super(2);
    }

    public final void a(f3.b arrayView, String item) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.f((Object) item, "item");
        arrayView.d(item);
    }

    public Object invoke(Object object, Object object2) {
        f3.b item = (f3.b) object;
        String text = (String) object2;
        this.a(item, text);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
