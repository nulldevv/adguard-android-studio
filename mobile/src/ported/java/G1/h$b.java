package G1;

/** DnsServer_N85_7efee084.kt */
public final class h$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final G1.h$b e;

    static {
        G1.h$b item = new G1.h$b();
        e = item;
    }

    public h$b() {
        super(2);
    }

    public final void a(c4.b arrayView, String item) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.g((Object) item, "item");
        arrayView.g(item);
    }

    public Object invoke(Object object, Object object2) {
        c4.b item = (c4.b) object;
        String text = (String) object2;
        this.a(item, text);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
