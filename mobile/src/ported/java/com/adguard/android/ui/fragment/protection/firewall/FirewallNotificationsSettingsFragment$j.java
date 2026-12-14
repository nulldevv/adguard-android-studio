package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallNotificationsSettingsFragment.kt */
public final class FirewallNotificationsSettingsFragment$j extends kotlin.jvm.internal.r implements t7.a {
    public final C5.b e;

    public FirewallNotificationsSettingsFragment$j(C5.b item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        C5.b item = this.e;
        Object object = item.a();
        I2.D$e item2 = (I2.D$e) object;
        if (item2 == null) {
            return Boolean.valueOf(false);
        }
        boolean flag = item2.d();
        if (flag) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
