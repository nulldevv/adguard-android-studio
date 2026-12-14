package com.adguard.android.ui.fragment.protection.firewall;

/** QuickActionsFragment.kt */
public final class QuickActionsFragment$l extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment e;
    public final A7.f i;

    public QuickActionsFragment$l(com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment quickActionsFragment, A7.f item) {
        super(1);
        this.e = quickActionsFragment;
        this.i = item;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment quickActionsFragment = this.e;
        A2.b item = com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.I(quickActionsFragment);
        if (item == null) {
            A7.f item2 = this.i;
            t7.a item3 = (t7.a) item2;
            Object object = item3.invoke();
            I2.W$e item4 = (I2.W$e) object;
            if (item4 == null) {
                return;
            }
            com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment quickActionsFragment2 = this.e;
            boolean flag = item4.g();
            if (flag) {
                boolean flag2 = item4.c();
                if (flag2) {
                    return;
                }
                I2.W item5 = com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.J(quickActionsFragment2);
                item5.E();
                return;
            }
            String text = item4.f();
            com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.Q(quickActionsFragment2, text, it);
            return;
        }
        item.b();
        A7.f item6 = this.i;
        t7.a item7 = (t7.a) item6;
        Object object2 = item7.invoke();
        I2.W$e item8 = (I2.W$e) object2;
        if (item8 == null) {
            return;
        }
        com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment quickActionsFragment3 = this.e;
        boolean flag3 = item8.g();
        if (flag3) {
            boolean flag4 = item8.c();
            if (flag4) {
                return;
            }
            I2.W item9 = com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.J(quickActionsFragment3);
            item9.E();
            return;
        }
        String text2 = item8.f();
        com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.Q(quickActionsFragment3, text2, it);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}
