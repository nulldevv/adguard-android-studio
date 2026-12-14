package L1;

/** DnsServer_N93_3707ec4543.kt */
public final class j$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final L1.j$b e;

    static {
        L1.j$b item = new L1.j$b();
        e = item;
    }

    public j$b() {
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
