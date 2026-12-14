package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$b$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.a e;

    public FirewallRuleDetailsFragment$b$d(C5.a item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        C5.a item = this.e;
        Object object = item.a();
        Boolean item2 = (Boolean) object;
        boolean flag = item2.booleanValue();
        C5.a item3 = it.i();
        Object object2 = item3.a();
        Boolean item4 = (Boolean) object2;
        boolean flag2 = item4.booleanValue();
        if (flag != flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b item = (com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
