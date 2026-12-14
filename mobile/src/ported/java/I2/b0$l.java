package I2;

/** TrackingProtectionViewModel.kt */
public final class b0$l extends kotlin.jvm.internal.r implements t7.a {
    public final I2.b0 e;
    public final int i;

    public b0$l(I2.b0 item, int value) {
        super(0);
        this.e = item;
        this.i = value;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.b0 item = this.e;
        com.adguard.android.management.filtering.a item2 = I2.b0.c(item);
        int value = item2.X0();
        int value2 = this.i;
        if (value != value2) {
            I2.b0 item3 = this.e;
            com.adguard.android.management.filtering.a item4 = I2.b0.c(item3);
            int value3 = this.i;
            Integer integer = Integer.valueOf(value3);
            item4.b7(integer);
            return;
        }
    }
}
