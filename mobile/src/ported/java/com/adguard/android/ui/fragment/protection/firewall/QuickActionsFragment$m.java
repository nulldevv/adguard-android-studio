package com.adguard.android.ui.fragment.protection.firewall;
import z.e;
import x3.c;
import e7.E;
import e.f;
import J3.k;

/** QuickActionsFragment.kt */
public final class QuickActionsFragment$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment e;

    public QuickActionsFragment$m(com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment quickActionsFragment) {
        super(1);
        this.e = quickActionsFragment;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment quickActionsFragment = this.e;
        int value = f.L4;
        android.os.Bundle bundle = new android.os.Bundle();
        com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment quickActionsFragment2 = this.e;
        e item = quickActionsFragment2.T();
        android.os.Bundle bundle2 = c.i(bundle, (k) item);
        com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.K(quickActionsFragment, value, bundle2);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        E item = E.a;
        return item;
    }
}
