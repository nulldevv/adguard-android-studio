package x5;

/** Android.kt */
public final class a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final x5.a$a e;

    static {
        x5.a$a item = new x5.a$a();
        e = item;
    }

    public a$a() {
        super(1);
    }

    public final CharSequence a(byte value) {
        int value2 = ((int) value & 255);
        int value3 = (value2 + 256);
        int value4 = N8.a.a(16);
        String text = Integer.toString(value3, value4);
        kotlin.jvm.internal.p.f((Object) text, "toString(...)");
        String text2 = text.substring(1);
        kotlin.jvm.internal.p.f((Object) text2, "substring(...)");
        return text2;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        byte value = number.byteValue();
        CharSequence charSequence = this.a(value);
        return charSequence;
    }
}
