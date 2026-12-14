package A;

/** ExtensionMeta.kt */
public final class c$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final A.c$c e;

    static {
        A.c$c item = new A.c$c();
        e = item;
    }

    public c$c() {
        super(2);
    }

    public final void a(f3.b arrayView, String url) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.f((Object) url, "url");
        arrayView.d(url);
    }

    public Object invoke(Object object, Object object2) {
        f3.b item = (f3.b) object;
        String text = (String) object2;
        this.a(item, text);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
