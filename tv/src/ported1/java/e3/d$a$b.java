package e3;

/** PrimitiveValueMapDeserializer.kt */
public final class d$a$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public static final e3.d$a$b e;

    static {
        e3.d$a$b item = new e3.d$a$b();
        e = item;
    }

    public d$a$b() {
        super(2, f3.a.class, "getInt", "getInt(Ljava/lang/String;)Ljava/lang/Integer;", 0);
    }

    public Object invoke(Object object, Object object2) {
        f3.a item = (f3.a) object;
        String text = (String) object2;
        Integer integer = this.t(item, text);
        return integer;
    }

    public final Integer t(f3.a p0, String p1) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        kotlin.jvm.internal.p.f((Object) p1, "p1");
        return p0.b(p1);
    }
}
