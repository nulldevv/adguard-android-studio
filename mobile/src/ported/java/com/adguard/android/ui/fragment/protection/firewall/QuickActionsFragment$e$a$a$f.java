package com.adguard.android.ui.fragment.protection.firewall;

/** QuickActionsFragment.kt */
public final class QuickActionsFragment$e$a$a$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I2.W$f e;
    public final com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment i;

    public QuickActionsFragment$e$a$a$f(I2.W$f item, com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment quickActionsFragment) {
        super(1);
        this.e = item;
        this.i = quickActionsFragment;
    }

    public final void a(L4.c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$item");
        com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment quickActionsFragment = this.i;
        I2.W$f item2 = this.e;
        com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$f$a item3 = new com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$f$a(quickActionsFragment, item2);
        item.f((t7.a) item3);
        I2.W$f item4 = this.e;
        boolean flag = item4.h();
        if (flag) {
            item.h(false);
            return;
        }
        I2.W$f item5 = this.e;
        I2.W$c item6 = item5.d();
        boolean flag2 = item6.getHasAccess();
        if (flag2) {
            item.h(false);
            return;
        }
        item.h(true);
    }

    public Object invoke(Object object) {
        L4.c item = (L4.c) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
