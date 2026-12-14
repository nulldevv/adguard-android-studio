package Q2;

/** CidrRange.kt */
public final class b$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final Q2.b$a$b e;

    static {
        Q2.b$a$b item = new Q2.b$a$b();
        e = item;
    }

    public b$a$b() {
        super(2);
    }

    public final String a(int value, int value2) {
        if (value != value2) {
            return "";
        }
        return ":";
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        int value = number.intValue();
        Number number2 = (Number) object2;
        int value2 = number2.intValue();
        String text = this.a(value, value2);
        return text;
    }
}
