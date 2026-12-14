package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallFragment.kt */
public final class FirewallFragment$q extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS e;
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallFragment i;
    public final I2.F$b j;

    public FirewallFragment$q(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS, com.adguard.android.ui.fragment.protection.firewall.FirewallFragment firewallFragment, I2.F$b item) {
        super(1);
        this.e = constructITS;
        this.i = firewallFragment;
        this.j = item;
    }

    public final void a(boolean flag) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = this.e;
        constructITS.setCheckedQuietly(false);
        com.adguard.android.ui.fragment.protection.firewall.FirewallFragment firewallFragment = this.i;
        I2.F$b item = this.j;
        String text = item.o();
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS2 = this.e;
        com.adguard.android.ui.fragment.protection.firewall.FirewallFragment.F(firewallFragment, text, (android.view.View) constructITS2);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
