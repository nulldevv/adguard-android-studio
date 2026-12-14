package b4;

/** PrimitiveValueMapDeserializer.kt */
public final class d$a$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public static final b4.d$a$a e;

    static {
        b4.d$a$a item = new b4.d$a$a();
        e = item;
    }

    public d$a$a() {
        super(2, c4.a.class, "getBool", "getBool(Ljava/lang/String;)Ljava/lang/Boolean;", 0);
    }

    public final Boolean b(c4.a p0, String p1) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        kotlin.jvm.internal.p.g((Object) p1, "p1");
        return p0.g(p1);
    }

    public Object invoke(Object object, Object object2) {
        c4.a item = (c4.a) object;
        String text = (String) object2;
        Boolean item2 = this.b(item, text);
        return item2;
    }
}
