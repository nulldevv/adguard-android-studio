package I2;

/** TrackingProtectionClientHelloViewModel.kt */
public final class Z$e extends kotlin.jvm.internal.r implements t7.a {
    public final I2.Z e;
    public final boolean i;

    public Z$e(I2.Z item, boolean flag) {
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
        I2.Z item = this.e;
        com.adguard.android.management.filtering.a item2 = I2.Z.a(item);
        boolean flag = item2.b0();
        boolean flag2 = this.i;
        if (flag != flag2) {
            I2.Z item3 = this.e;
            com.adguard.android.management.filtering.a item4 = I2.Z.a(item3);
            boolean flag3 = this.i;
            item4.sa(flag3);
            I2.Z item5 = this.e;
            I2.Z.c(item5);
            return;
        }
    }
}
