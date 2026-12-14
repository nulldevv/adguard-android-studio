package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallNotificationsSettingsFragment.kt */
public final class FirewallNotificationsSettingsFragment$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment e;
    public final C5.b i;

    public FirewallNotificationsSettingsFragment$h(com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment, C5.b item) {
        super(1);
        this.e = firewallNotificationsSettingsFragment;
        this.i = item;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment = this.e;
        A2.b item = com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment.E(firewallNotificationsSettingsFragment);
        if (item == null) {
            C5.b item2 = this.i;
            Object object = item2.a();
            I2.D$e item3 = (I2.D$e) object;
            if (item3 == null) {
                return;
            }
            com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment2 = this.e;
            boolean flag = item3.g();
            if (flag) {
                boolean flag2 = item3.d();
                if (flag2) {
                    return;
                }
                I2.D item4 = com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment.F(firewallNotificationsSettingsFragment2);
                item4.o();
                return;
            }
            String text = item3.f();
            com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment.K(firewallNotificationsSettingsFragment2, text, it);
            return;
        }
        item.b();
        C5.b item5 = this.i;
        Object object2 = item5.a();
        I2.D$e item6 = (I2.D$e) object2;
        if (item6 == null) {
            return;
        }
        com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment3 = this.e;
        boolean flag3 = item6.g();
        if (flag3) {
            boolean flag4 = item6.d();
            if (flag4) {
                return;
            }
            I2.D item7 = com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment.F(firewallNotificationsSettingsFragment3);
            item7.o();
            return;
        }
        String text2 = item6.f();
        com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment.K(firewallNotificationsSettingsFragment3, text2, it);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}
