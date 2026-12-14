package I2;

/** TrackingProtectionProtectAgainstDpiViewModel.kt */
public final class a0$e extends kotlin.jvm.internal.r implements t7.a {
    public final I2.a0 e;
    public final boolean i;

    public a0$e(I2.a0 item, boolean flag) {
        super(0);
        this.e = item;
        this.i = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.a0 item = this.e;
        com.adguard.android.management.filtering.a item2 = I2.a0.a(item);
        boolean flag = item2.b0();
        boolean flag2 = this.i;
        if (flag != flag2) {
            I2.a0 item3 = this.e;
            com.adguard.android.management.filtering.a item4 = I2.a0.a(item3);
            boolean flag3 = this.i;
            item4.sa(flag3);
            I2.a0 item5 = this.e;
            I2.a0.c(item5);
            return;
        }
    }
}
