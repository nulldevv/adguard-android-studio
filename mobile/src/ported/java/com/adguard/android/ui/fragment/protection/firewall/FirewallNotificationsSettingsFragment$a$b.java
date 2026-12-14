package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallNotificationsSettingsFragment.kt */
public final class FirewallNotificationsSettingsFragment$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I2.D$c e;

    public FirewallNotificationsSettingsFragment$a$b(I2.D$c item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        I2.D$c item = it.i();
        int value = item.f();
        I2.D$c item2 = this.e;
        int value2 = item2.f();
        if (value != value2) {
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
