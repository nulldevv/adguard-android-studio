package P;

/** DnsSettingsImpExData.kt */
public final class c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final P.c$b e;

    static {
        P.c$b item = new P.c$b();
        e = item;
    }

    public c$b() {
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
