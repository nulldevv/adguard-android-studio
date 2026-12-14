package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I2.E$c e;

    public FirewallRuleDetailsFragment$a$c(I2.E$c item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        I2.E$c item = this.e;
        H.B item2 = item.f();
        I2.E$c item3 = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$a.i(it);
        H.B item4 = item3.f();
        boolean flag = kotlin.jvm.internal.p.b((Object) item2, (Object) item4);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        I2.E$c item5 = this.e;
        H.u item6 = item5.b();
        I2.E$c item7 = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$a.i(it);
        H.u item8 = item7.b();
        boolean flag2 = kotlin.jvm.internal.p.b((Object) item6, (Object) item8);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$a item = (com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$a) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
