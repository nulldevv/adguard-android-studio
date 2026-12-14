package com.adguard.android.ui.fragment.protection.firewall;
import e7.E;
import e.f;
import L4.e;

/** QuickActionsFragment.kt */
public final class QuickActionsFragment$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment e;
    public final android.view.View i;

    public QuickActionsFragment$i(com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment quickActionsFragment, android.view.View view) {
        super(1);
        this.e = quickActionsFragment;
        this.i = view;
    }

    public final void a(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$popup");
        int value = f.I3;
        com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment quickActionsFragment = this.e;
        com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$i$a item2 = new com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$i$a(quickActionsFragment);
        item.c(value, (kotlin.jvm.functions.Function1) item2);
        int value2 = f.H3;
        com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment quickActionsFragment2 = this.e;
        com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$i$b item3 = new com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$i$b(quickActionsFragment2);
        item.c(value2, (kotlin.jvm.functions.Function1) item3);
        int value3 = f.G3;
        com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment quickActionsFragment3 = this.e;
        com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$i$c item4 = new com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$i$c(quickActionsFragment3);
        item.c(value3, (kotlin.jvm.functions.Function1) item4);
        int value4 = f.c2;
        android.view.View view = this.i;
        com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment quickActionsFragment4 = this.e;
        com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$i$d item5 = new com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$i$d(view, quickActionsFragment4);
        item.c(value4, (kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
