package i;

/** ApkStorage.kt */
public final class b$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final i.b$c e;

    static {
        i.b$c item = new i.b$c();
        e = item;
    }

    public b$c() {
        super(1);
    }

    public final CharSequence a(byte value) {
        Byte item = Byte.valueOf(value);
        Object[] array = new Object[] {item};
        Object[] array2 = java.util.Arrays.copyOf(array, 1);
        String text = String.format("%02x", array2);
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
