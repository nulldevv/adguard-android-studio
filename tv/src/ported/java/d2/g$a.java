package d2;

/** RandomTextUtils.kt */
public final class g$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final d2.g$a e;

    static {
        d2.g$a item = new d2.g$a();
        e = item;
    }

    public g$a() {
        super(1);
    }

    public final Character a(int value) {
        java.util.Random random = new java.util.Random();
        int value2 = random.nextInt(62);
        char value3 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".charAt(value2);
        return Character.valueOf(value3);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        Character character = this.a(value);
        return character;
    }
}
