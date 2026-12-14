package com.adguard.android.ui.fragment.protection.firewall;
import z.e;
import x3.c;
import e7.E;
import e.f;
import J3.k;

/** FirewallNotificationsSettingsFragment.kt */
public final class FirewallNotificationsSettingsFragment$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment e;

    public FirewallNotificationsSettingsFragment$i(com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment) {
        super(1);
        this.e = firewallNotificationsSettingsFragment;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment = this.e;
        int value = f.L4;
        android.os.Bundle bundle = new android.os.Bundle();
        com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment2 = this.e;
        e item = firewallNotificationsSettingsFragment2.M();
        android.os.Bundle bundle2 = c.i(bundle, (k) item);
        com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment.G(firewallNotificationsSettingsFragment, value, bundle2);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        E item = E.a;
        return item;
    }
}
