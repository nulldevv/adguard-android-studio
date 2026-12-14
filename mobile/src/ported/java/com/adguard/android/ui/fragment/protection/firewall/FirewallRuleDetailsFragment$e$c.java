package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$e$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;
    public final I2.E$c i;

    public FirewallRuleDetailsFragment$e$c(boolean flag, I2.E$c item) {
        super(1);
        this.e = flag;
        this.i = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$e it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = this.e;
        boolean flag2 = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$e.j(it);
        if (flag != flag2) {
            return Boolean.valueOf(false);
        }
        I2.E$c item = this.i;
        X4.a item2 = item.a();
        I2.E$c item3 = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$e.i(it);
        X4.a item4 = item3.a();
        if (item2 != item4) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$e item = (com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$e) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
