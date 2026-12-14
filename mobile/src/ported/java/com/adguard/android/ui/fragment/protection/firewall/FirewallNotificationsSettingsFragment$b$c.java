package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallNotificationsSettingsFragment.kt */
public final class FirewallNotificationsSettingsFragment$b$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I2.D$a e;

    public FirewallNotificationsSettingsFragment$b$c(I2.D$a item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        I2.D$a item = it.i();
        X4.a item2 = item.b();
        I2.D$a item3 = this.e;
        X4.a item4 = item3.b();
        if (item2 != item4) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b item = (com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
