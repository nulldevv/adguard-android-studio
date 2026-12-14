package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$l$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final X4.a i;

    public FirewallRuleDetailsFragment$l$d(String text, X4.a item) {
        super(1);
        this.e = text;
        this.i = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = this.e;
        String text2 = it.j();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        X4.a item = this.i;
        X4.a item2 = it.i();
        if (item != item2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l item = (com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
