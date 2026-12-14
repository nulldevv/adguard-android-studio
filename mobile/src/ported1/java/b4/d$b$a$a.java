package b4;

/** PrimitiveValueMapDeserializer.kt */
public final class d$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final b4.d$b$a$a e;

    static {
        b4.d$b$a$a item = new b4.d$b$a$a();
        e = item;
    }

    public d$b$a$a() {
        super(1);
    }

    public final Integer a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        return N8.o.m(it);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        Integer integer = this.a(text);
        return integer;
    }
}
