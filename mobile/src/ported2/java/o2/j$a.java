package o2;

/** CatalogGenerations.kt */
public final class j$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public static final o2.j$a e;

    static {
        o2.j$a item = new o2.j$a();
        e = item;
    }

    public j$a() {
        super(2, Long.TYPE, "plus", "plus(J)J", 0);
    }

    public final Long b(long value, long value2) {
        long value3 = (value + value2);
        return Long.valueOf(value3);
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        long value = number.longValue();
        Number number2 = (Number) object2;
        long value2 = number2.longValue();
        Long item = this.b(value, value2);
        return item;
    }
}
