package Q2;

/** CidrRange.kt */
public final class b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final Q2.b$b e;

    static {
        Q2.b$b item = new Q2.b$b();
        e = item;
    }

    public b$b() {
        super(1);
    }

    public final CharSequence a(int value) {
        int value2 = V7.a.a(16);
        String text = Integer.toString(value, value2);
        kotlin.jvm.internal.p.e((Object) text, "toString(...)");
        return text;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        CharSequence charSequence = this.a(value);
        return charSequence;
    }
}
