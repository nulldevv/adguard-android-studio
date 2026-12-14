package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$s$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;

    public FirewallRuleDetailsFragment$s$c(boolean flag) {
        super(1);
        this.e = flag;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = this.e;
        boolean flag2 = it.i();
        if (flag != flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s item = (com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
