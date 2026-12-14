package I2;

/** TrackingProtectionClientHelloViewModel.kt */
public final class Z$c extends kotlin.jvm.internal.r implements t7.a {
    public final I2.Z e;

    public Z$c(I2.Z item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.Z item = this.e;
        Integer integer = I2.Z.b(item);
        if (integer == null) {
            return;
        }
        int value = integer.intValue();
        I2.Z item2 = this.e;
        com.adguard.android.management.filtering.a item3 = I2.Z.a(item2);
        int value2 = item3.p1();
        if (value2 != value) {
            I2.Z item4 = this.e;
            com.adguard.android.management.filtering.a item5 = I2.Z.a(item4);
            item5.i8(integer);
            return;
        }
    }
}
