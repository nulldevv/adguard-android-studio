package e3;

/** PrimitiveValueMapDeserializer.kt */
public final class d$a$d extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public static final e3.d$a$d e;

    static {
        e3.d$a$d item = new e3.d$a$d();
        e = item;
    }

    public d$a$d() {
        super(2, f3.a.class, "getString", "getString(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    public Object invoke(Object object, Object object2) {
        f3.a item = (f3.a) object;
        String text = (String) object2;
        String text2 = this.t(item, text);
        return text2;
    }

    public final String t(f3.a p0, String p1) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        kotlin.jvm.internal.p.f((Object) p1, "p1");
        return p0.o(p1);
    }
}
