package I2;

/** DnsFilterDetailsViewModel.kt */
public final class t$c extends kotlin.jvm.internal.r implements t7.a {
    public final I2.t e;

    public t$c(I2.t item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.t item = this.e;
        I0.d item2 = I2.t.c(item);
        boolean flag = item2.f0();
        if (flag) {
            I2.t item3 = this.e;
            I0.d item4 = I2.t.c(item3);
            I0.c item5 = item4.h5();
            if (item5 != null) {
                I0.c$a item6 = item5.h();
                item6.n(false);
                I2.t item7 = this.e;
                I0.d item8 = I2.t.c(item7);
                item8.E7(item5, true);
                I2.t item9 = this.e;
                Integer integer = I2.t.b(item9);
                if (integer == null) {
                    return;
                }
                I2.t item10 = this.e;
                int value = ((Number) integer).intValue();
                I2.t.o(item10, value, (w3.c) null, 2, (Object) null);
                return;
            }
            return;
        }
    }
}
