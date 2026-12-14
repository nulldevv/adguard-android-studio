package N3;

/** CidrRange.kt */
public final class b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final N3.b$a$a e;

    static {
        N3.b$a$a item = new N3.b$a$a();
        e = item;
    }

    public b$a$a() {
        super(1);
    }

    public final CharSequence a(int value) {
        int value2 = N8.a.a(16);
        String text = Integer.toString(value, value2);
        kotlin.jvm.internal.p.f((Object) text, "toString(...)");
        return text;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        CharSequence charSequence = this.a(value);
        return charSequence;
    }
}
