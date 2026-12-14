package L2;

/** DnsServer.kt */
public final class b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final L2.b$b e;

    static {
        L2.b$b item = new L2.b$b();
        e = item;
    }

    public b$b() {
        super(2);
    }

    public final void a(f3.b arrayView, String upstream) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.f((Object) upstream, "upstream");
        arrayView.d(upstream);
    }

    public Object invoke(Object object, Object object2) {
        f3.b item = (f3.b) object;
        String text = (String) object2;
        this.a(item, text);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
