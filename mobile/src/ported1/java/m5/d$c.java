package m5;

/** ChartAdapter.kt */
public final class d$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final m5.d$c e;

    static {
        m5.d$c item = new m5.d$c();
        e = item;
    }

    public d$c() {
        super(2);
    }

    public final Integer a(m5.a item, m5.a item2) {
        m5.d$a item3 = new m5.d$a();
        Number number = item.a();
        Number number2 = item2.a();
        int value = item3.a(number, number2);
        return Integer.valueOf(value);
    }

    public Object invoke(Object object, Object object2) {
        m5.a item = (m5.a) object;
        m5.a item2 = (m5.a) object2;
        Integer integer = this.a(item, item2);
        return integer;
    }
}
