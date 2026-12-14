package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallNotificationsSettingsFragment.kt */
public final class FirewallNotificationsSettingsFragment$c$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I2.D$b e;

    public FirewallNotificationsSettingsFragment$c$d(I2.D$b item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$c it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        I2.D$b item = it.i();
        X4.a item2 = item.a();
        I2.D$b item3 = this.e;
        X4.a item4 = item3.a();
        if (item2 != item4) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$c item = (com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$c) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
