package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallNotificationsSettingsFragment.kt */
public final class FirewallNotificationsSettingsFragment$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment e;
    public final I2.D$c i;

    public FirewallNotificationsSettingsFragment$a$a$a(com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment, I2.D$c item) {
        super(1);
        this.e = firewallNotificationsSettingsFragment;
        this.i = item;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment = this.e;
        I2.D item = com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment.F(firewallNotificationsSettingsFragment);
        I2.D$c item2 = this.i;
        int value = item2.f();
        item.p(value, flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
