package T8;

/** SafeCollector.kt */
public final class p$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final T8.p$a e;

    static {
        T8.p$a item = new T8.p$a();
        e = item;
    }

    public p$a() {
        super(2);
    }

    public final Integer a(int value, j7.g$b item) {
        int value2 = (value + 1);
        return Integer.valueOf(value2);
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        int value = number.intValue();
        j7.g$b item = (j7.g$b) object2;
        Integer integer = this.a(value, item);
        return integer;
    }
}
