package I2;

/** TrackingProtectionProtectAgainstDpiViewModel.kt */
public final class a0$c extends kotlin.jvm.internal.r implements t7.a {
    public final I2.a0 e;

    public a0$c(I2.a0 item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.a0 item = this.e;
        Integer integer = I2.a0.b(item);
        if (integer == null) {
            return;
        }
        int value = integer.intValue();
        I2.a0 item2 = this.e;
        I2.a0.d(item2, (Integer) null);
        I2.a0 item3 = this.e;
        com.adguard.android.management.filtering.a item4 = I2.a0.a(item3);
        int value2 = item4.Q0();
        if (value2 != value) {
            I2.a0 item5 = this.e;
            com.adguard.android.management.filtering.a item6 = I2.a0.a(item5);
            item6.qa(integer);
            return;
        }
    }
}
