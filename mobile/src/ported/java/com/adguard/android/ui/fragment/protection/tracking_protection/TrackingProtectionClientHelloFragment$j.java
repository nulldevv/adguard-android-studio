package com.adguard.android.ui.fragment.protection.tracking_protection;

/** TrackingProtectionClientHelloFragment.kt */
public final class TrackingProtectionClientHelloFragment$j extends kotlin.jvm.internal.r implements t7.a {
    public final C5.b e;

    public TrackingProtectionClientHelloFragment$j(C5.b item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        C5.b item = this.e;
        Object object = item.a();
        I2.Z$b item2 = (I2.Z$b) object;
        if (item2 == null) {
            C5.b item3 = this.e;
            Object object2 = item3.a();
            I2.Z$b item4 = (I2.Z$b) object2;
            if (item4 == null) {
                return Boolean.valueOf(false);
            }
            boolean flag = item4.e();
            if (flag) {
                return Boolean.valueOf(false);
            }
            return Boolean.valueOf(true);
        }
        boolean flag2 = item2.h();
        if (flag2) {
            C5.b item5 = this.e;
            Object object3 = item5.a();
            I2.Z$b item6 = (I2.Z$b) object3;
            if (item6 == null) {
                return Boolean.valueOf(false);
            }
            boolean flag3 = item6.e();
            if (flag3) {
                return Boolean.valueOf(false);
            }
            return Boolean.valueOf(true);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
