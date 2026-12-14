package I2;

/** TrackingProtectionClientHelloViewModel.kt */
public final class Z$f extends kotlin.jvm.internal.r implements t7.a {
    public final I2.Z e;
    public final com.adguard.android.management.filtering.ClientHelloSplitStrategy i;

    public Z$f(I2.Z item, com.adguard.android.management.filtering.ClientHelloSplitStrategy clientHelloSplitStrategy) {
        super(0);
        this.e = item;
        this.i = clientHelloSplitStrategy;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.Z item = this.e;
        com.adguard.android.management.filtering.a item2 = I2.Z.a(item);
        com.adguard.android.management.filtering.ClientHelloSplitStrategy clientHelloSplitStrategy = item2.m1();
        com.adguard.android.management.filtering.ClientHelloSplitStrategy clientHelloSplitStrategy2 = this.i;
        if (clientHelloSplitStrategy != clientHelloSplitStrategy2) {
            I2.Z item3 = this.e;
            com.adguard.android.management.filtering.a item4 = I2.Z.a(item3);
            com.adguard.android.management.filtering.ClientHelloSplitStrategy clientHelloSplitStrategy3 = this.i;
            item4.Da(clientHelloSplitStrategy3);
            I2.Z item5 = this.e;
            I2.Z.c(item5);
            return;
        }
    }
}
