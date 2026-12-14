package com.adguard.android.ui.fragment.protection.firewall;

/** QuickActionsFragment.kt */
public final class QuickActionsFragment$e$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I2.W$f e;
    public final com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a i;

    public QuickActionsFragment$e$c(I2.W$f item, com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        I2.W$f item = this.e;
        I2.W$c item2 = item.d();
        I2.W$f item3 = it.j();
        I2.W$c item4 = item3.d();
        if (item2 != item4) {
            return Boolean.valueOf(false);
        }
        com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a item5 = this.i;
        int value = item5.e();
        com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a item6 = com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e.i(it);
        int value2 = item6.e();
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e item = (com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
