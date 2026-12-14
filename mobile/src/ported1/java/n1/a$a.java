package n1;

/** CertificateInfoConverter.kt */
public final class a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final n1.a$a e;

    static {
        n1.a$a item = new n1.a$a();
        e = item;
    }

    public a$a() {
        super(1);
    }

    public final CharSequence a(byte value) {
        Byte item = Byte.valueOf(value);
        Object[] array = new Object[] {item};
        Object[] array2 = java.util.Arrays.copyOf(array, 1);
        String text = String.format("%02X", array2);
        kotlin.jvm.internal.p.f((Object) text, "format(...)");
        return text;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        byte value = number.byteValue();
        CharSequence charSequence = this.a(value);
        return charSequence;
    }
}
