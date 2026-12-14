package A;

/** ExtensionMeta.kt */
public final class c$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final A.c$d e;

    static {
        A.c$d item = new A.c$d();
        e = item;
    }

    public c$d() {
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
