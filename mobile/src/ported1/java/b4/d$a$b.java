package b4;

/** PrimitiveValueMapDeserializer.kt */
public final class d$a$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public static final b4.d$a$b e;

    static {
        b4.d$a$b item = new b4.d$a$b();
        e = item;
    }

    public d$a$b() {
        super(2, c4.a.class, "getInt", "getInt(Ljava/lang/String;)Ljava/lang/Integer;", 0);
    }

    public final Integer b(c4.a p0, String p1) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        kotlin.jvm.internal.p.g((Object) p1, "p1");
        return p0.b(p1);
    }

    public Object invoke(Object object, Object object2) {
        c4.a item = (c4.a) object;
        String text = (String) object2;
        Integer integer = this.b(item, text);
        return integer;
    }
}
