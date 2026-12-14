package I2;

/** ProxyServerViewModel.kt */
public final class V$c extends kotlin.jvm.internal.r implements t7.a {
    public final I0.c e;
    public final I2.V i;

    public V$c(I0.c item, I2.V item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final Integer a() {
        I0.c item = this.e;
        Integer integer = item.e();
        if (integer == null) {
            return Integer.valueOf(-1);
        }
        I2.V item2 = this.i;
        int value = ((Number) integer).intValue();
        I0.d item3 = I2.V.a(item2);
        item3.n9(value);
        int value2 = ((Number) integer).intValue();
        return Integer.valueOf(value2);
    }

    public Object invoke() {
        Integer integer = this.a();
        return integer;
    }
}
