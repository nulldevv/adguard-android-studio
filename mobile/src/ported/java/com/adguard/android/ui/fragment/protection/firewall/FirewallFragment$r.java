package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallFragment.kt */
public final class FirewallFragment$r extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallFragment e;
    public final android.widget.ImageView i;

    public FirewallFragment$r(com.adguard.android.ui.fragment.protection.firewall.FirewallFragment firewallFragment, android.widget.ImageView imageView) {
        super(1);
        this.e = firewallFragment;
        this.i = imageView;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.firewall.FirewallFragment firewallFragment = this.e;
        I2.F item = com.adguard.android.ui.fragment.protection.firewall.FirewallFragment.B(firewallFragment);
        item.j(flag);
        com.adguard.android.ui.fragment.protection.firewall.FirewallFragment firewallFragment2 = this.e;
        android.widget.ImageView imageView = this.i;
        com.adguard.android.ui.fragment.protection.firewall.FirewallFragment.C(firewallFragment2, imageView, flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
