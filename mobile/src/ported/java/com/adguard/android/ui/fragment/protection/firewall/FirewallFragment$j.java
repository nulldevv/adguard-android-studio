package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallFragment.kt */
public final class FirewallFragment$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallFragment e;

    public FirewallFragment$j(com.adguard.android.ui.fragment.protection.firewall.FirewallFragment firewallFragment) {
        super(1);
        this.e = firewallFragment;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.firewall.FirewallFragment firewallFragment = this.e;
        I2.F item = com.adguard.android.ui.fragment.protection.firewall.FirewallFragment.B(firewallFragment);
        item.k(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
