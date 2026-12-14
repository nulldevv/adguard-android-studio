package I2;

/** DnsFilterDetailsViewModel.kt */
public final class t$d extends kotlin.jvm.internal.r implements t7.a {
    public final I2.t e;
    public final w3.e i;

    public t$d(I2.t item, w3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.t item = this.e;
        Integer integer = I2.t.b(item);
        if (integer == null) {
            return;
        }
        int value = integer.intValue();
        I2.t item2 = this.e;
        w3.e item3 = this.i;
        w3.c item4 = item3.a();
        I2.t.e(item2, value, item4);
    }
}
