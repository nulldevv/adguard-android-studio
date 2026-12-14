package I2;

/** TrackingProtectionProtectAgainstDpiViewModel.kt */
public final class a0$j extends kotlin.jvm.internal.r implements t7.a {
    public final I2.a0 e;
    public final Integer i;

    public a0$j(I2.a0 item, Integer integer) {
        super(0);
        this.e = item;
        this.i = integer;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.a0 item = this.e;
        com.adguard.android.management.filtering.a item2 = I2.a0.a(item);
        int value = item2.n1();
        Integer integer = this.i;
        if (integer != null) {
            int value2 = integer.intValue();
            if (value != value2) {
                I2.a0 item3 = this.e;
                com.adguard.android.management.filtering.a item4 = I2.a0.a(item3);
                Integer integer2 = this.i;
                item4.Qa(integer2);
                return;
            }
            return;
        }
        I2.a0 item5 = this.e;
        com.adguard.android.management.filtering.a item6 = I2.a0.a(item5);
        Integer integer3 = this.i;
        item6.Qa(integer3);
    }
}
