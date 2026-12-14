package I1;

/** DnsServer_N90_53d8b62d.kt */
public final class b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final I1.b$b e;

    static {
        I1.b$b item = new I1.b$b();
        e = item;
    }

    public b$b() {
        super(2);
    }

    public final void a(c4.b arrayView, String upstream) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.g((Object) upstream, "upstream");
        arrayView.g(upstream);
    }

    public Object invoke(Object object, Object object2) {
        c4.b item = (c4.b) object;
        String text = (String) object2;
        this.a(item, text);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
