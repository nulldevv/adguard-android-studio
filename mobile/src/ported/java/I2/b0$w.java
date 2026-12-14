package I2;

/** TrackingProtectionViewModel.kt */
public final class b0$w extends kotlin.jvm.internal.r implements t7.a {
    public final I2.b0 e;
    public final com.adguard.android.management.filtering.StealthModeLevel i;

    public b0$w(I2.b0 item, com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel) {
        super(0);
        this.e = item;
        this.i = stealthModeLevel;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.b0 item = this.e;
        com.adguard.android.management.filtering.a item2 = I2.b0.c(item);
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.i;
        item2.m6(stealthModeLevel);
    }
}
