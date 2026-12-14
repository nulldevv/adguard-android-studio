package com.adguard.android.ui.fragment.protection.firewall;
import y4.b;
import e7.E;
import e.f;
import X4.a;
import N4.T;
import N4.K;
import D4.s;
import D4.i;

/** AppRulesFragment.kt */
public final class AppRulesFragment$t$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;
    public final com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment i;
    public final a j;
    public final java.util.Map k;

    public AppRulesFragment$t$a(java.util.List list, com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment, a item, java.util.Map map) {
        super(1);
        this.e = list;
        this.i = appRulesFragment;
        this.j = item;
        this.k = map;
    }

    public static void a(java.util.List list, com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment, a item, java.util.Map map, android.view.View view, b item2) {
        com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a.c(list, appRulesFragment, item, map, view, item2);
    }

    public static final void c(java.util.List list, com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment, a item, java.util.Map map, android.view.View view, b dialog) {
        kotlin.jvm.internal.p.g((Object) list, "$installedAppsWithoutRules");
        kotlin.jvm.internal.p.g((Object) appRulesFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$colorStrategy");
        kotlin.jvm.internal.p.g((Object) map, "$filterTrafficStates");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        int value = f.z8;
        android.view.View view2 = view.findViewById(value);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) view2;
        int value2 = f.U7;
        android.view.View view3 = view.findViewById(value2);
        androidx.recyclerview.widget.RecyclerView recyclerView = (androidx.recyclerview.widget.RecyclerView) view3;
        if (recyclerView != null) {
            com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a item2 = new com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a(constructLEIT, list, appRulesFragment, dialog, item, map);
            K.d(recyclerView, (T) null, (kotlin.jvm.functions.Function1) item2, 2, (Object) null);
            return;
        }
    }

    public final void b(s item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        item.c(true);
        java.util.List list = this.e;
        com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment = this.i;
        a item2 = this.j;
        java.util.Map map = this.k;
        i2.i item3 = new i2.i(list, appRulesFragment, item2, map);
        item.a((i) item3);
    }

    public Object invoke(Object object) {
        s item = (s) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
