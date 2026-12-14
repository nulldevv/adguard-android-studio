package b8;

/** SafeCollector.kt */
public final class p$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final b8.p$a e;

    static {
        b8.p$a item = new b8.p$a();
        e = item;
    }

    public p$a() {
        super(2);
    }

    public final Integer a(int value, r6.g$b item) {
        int value2 = (value + 1);
        return Integer.valueOf(value2);
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        int value = number.intValue();
        r6.g$b item = (r6.g$b) object2;
        Integer integer = this.a(value, item);
        return integer;
    }
}
