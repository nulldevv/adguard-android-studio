package b4;

/** PrimitiveValueMapDeserializer.kt */
public final class d$a$d extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public static final b4.d$a$d e;

    static {
        b4.d$a$d item = new b4.d$a$d();
        e = item;
    }

    public d$a$d() {
        super(2, c4.a.class, "getString", "getString(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    public final String b(c4.a p0, String p1) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        kotlin.jvm.internal.p.g((Object) p1, "p1");
        return p0.p(p1);
    }

    public Object invoke(Object object, Object object2) {
        c4.a item = (c4.a) object;
        String text = (String) object2;
        String text2 = this.b(item, text);
        return text2;
    }
}
