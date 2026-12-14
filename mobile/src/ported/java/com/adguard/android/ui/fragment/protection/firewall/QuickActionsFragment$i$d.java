package com.adguard.android.ui.fragment.protection.firewall;
import t7.a;
import e7.E;
import e.b;
import L4.c;

/** QuickActionsFragment.kt */
public final class QuickActionsFragment$i$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;
    public final com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment i;

    public QuickActionsFragment$i$d(android.view.View view, com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment quickActionsFragment) {
        super(1);
        this.e = view;
        this.i = quickActionsFragment;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$item");
        android.view.View view = this.e;
        android.content.Context context = view.getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value = b.G;
        int value2 = y3.c.a(context, value);
        Integer integer = Integer.valueOf(value2);
        item.g(integer);
        com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment quickActionsFragment = this.i;
        com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$i$d$a item2 = new com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$i$d$a(quickActionsFragment);
        item.f((a) item2);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
