package com.adguard.android.ui.fragment.preferences.network.proxy;

/** AppsOperatingThroughOutboundProxyFragment.kt */
public final class AppsOperatingThroughOutboundProxyFragment$m extends kotlin.jvm.internal.r implements t7.a {
    public final C5.b e;

    public AppsOperatingThroughOutboundProxyFragment$m(C5.b item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        C5.b item = this.e;
        Object object = item.a();
        I2.l$e item2 = (I2.l$e) object;
        if (item2 == null) {
            return Boolean.valueOf(false);
        }
        boolean flag = item2.e();
        if (flag) {
            return Boolean.valueOf(false);
        }
        C5.b item3 = this.e;
        Object object2 = item3.a();
        I2.l$e item4 = (I2.l$e) object2;
        if (item4 == null) {
            return Boolean.valueOf(false);
        }
        boolean flag2 = item4.d();
        if (flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
