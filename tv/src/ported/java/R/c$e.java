package R;

/** FilteringSettingsImpExData.kt */
public final class c$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final R.c$e e;

    static {
        R.c$e item = new R.c$e();
        e = item;
    }

    public c$e() {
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
