package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallNotificationsSettingsFragment.kt */
public final class FirewallNotificationsSettingsFragment$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I2.D$c e;

    public FirewallNotificationsSettingsFragment$a$c(I2.D$c item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        I2.D$c item = it.i();
        X4.a item2 = item.a();
        I2.D$c item3 = this.e;
        X4.a item4 = item3.a();
        if (item2 != item4) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$a item = (com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$a) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
