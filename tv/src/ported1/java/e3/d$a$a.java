package e3;

/** PrimitiveValueMapDeserializer.kt */
public final class d$a$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public static final e3.d$a$a e;

    static {
        e3.d$a$a item = new e3.d$a$a();
        e = item;
    }

    public d$a$a() {
        super(2, f3.a.class, "getBool", "getBool(Ljava/lang/String;)Ljava/lang/Boolean;", 0);
    }

    public Object invoke(Object object, Object object2) {
        f3.a item = (f3.a) object;
        String text = (String) object2;
        Boolean item2 = this.t(item, text);
        return item2;
    }

    public final Boolean t(f3.a p0, String p1) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        kotlin.jvm.internal.p.f((Object) p1, "p1");
        return p0.g(p1);
    }
}
