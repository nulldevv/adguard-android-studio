package com.adguard.android.ui.fragment.protection.firewall;
import h5.a;
import e7.E;
import e.f;
import N4.Q;
import A2.b;

/** FirewallNotificationsSettingsFragment.kt */
public final class FirewallNotificationsSettingsFragment$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment e;
    public final android.view.View i;

    public FirewallNotificationsSettingsFragment$e(com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment, android.view.View view) {
        super(1);
        this.e = firewallNotificationsSettingsFragment;
        this.i = view;
    }

    public final void a(C5.b item) {
        com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment = this.e;
        android.view.View view = this.i;
        kotlin.jvm.internal.p.d((Object) item);
        com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment.J(firewallNotificationsSettingsFragment, view, item);
        com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment2 = this.e;
        b item2 = com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment.E(firewallNotificationsSettingsFragment2);
        if (item2 == null) {
            com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment3 = this.e;
            Q item3 = com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment.C(firewallNotificationsSettingsFragment3);
            if (item3 == null) {
                com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment4 = this.e;
                androidx.recyclerview.widget.RecyclerView recyclerView = com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment.D(firewallNotificationsSettingsFragment4);
                if (recyclerView == null) {
                    return;
                }
                com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment5 = this.e;
                android.view.View view2 = this.i;
                Q item4 = com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment.I(firewallNotificationsSettingsFragment5, recyclerView, item);
                com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment.H(firewallNotificationsSettingsFragment5, item4);
                a item5 = a.a;
                int value = f.u7;
                android.view.View view3 = view2.findViewById(value);
                kotlin.jvm.internal.p.f((Object) view3, "findViewById(...)");
                a.p(item5, view3, (android.view.View) recyclerView, (t7.a) null, 4, (Object) null);
                return;
            }
            item3.a();
            return;
        }
        item2.c();
        com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment6 = this.e;
        Q item6 = com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment.C(firewallNotificationsSettingsFragment6);
        if (item6 == null) {
            com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment7 = this.e;
            androidx.recyclerview.widget.RecyclerView recyclerView2 = com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment.D(firewallNotificationsSettingsFragment7);
            if (recyclerView2 == null) {
                return;
            }
            com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment8 = this.e;
            android.view.View view4 = this.i;
            Q item7 = com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment.I(firewallNotificationsSettingsFragment8, recyclerView2, item);
            com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment.H(firewallNotificationsSettingsFragment8, item7);
            a item8 = a.a;
            int value2 = f.u7;
            android.view.View view5 = view4.findViewById(value2);
            kotlin.jvm.internal.p.f((Object) view5, "findViewById(...)");
            a.p(item8, view5, (android.view.View) recyclerView2, (t7.a) null, 4, (Object) null);
            return;
        }
        item6.a();
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
