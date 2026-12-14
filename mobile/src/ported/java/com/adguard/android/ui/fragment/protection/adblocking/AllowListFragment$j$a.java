package com.adguard.android.ui.fragment.protection.adblocking;
import y4.b;
import t7.a;
import e7.E;
import e2.k;
import e.f;
import W4.c;
import D4.s;
import D4.i;

/** AllowListFragment.kt */
public final class AllowListFragment$j$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment i;
    public final kotlin.jvm.functions.Function1 j;

    public AllowListFragment$j$a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment, kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = item;
        this.i = allowListFragment;
        this.j = function1;
    }

    public static void a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment, kotlin.jvm.functions.Function1 function1, android.view.View view, b item2) {
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j$a.c(item, allowListFragment, function1, view, item2);
    }

    public static final void c(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment, kotlin.jvm.functions.Function1 function1, android.view.View view, b dialog) {
        kotlin.jvm.internal.p.g((Object) item, "$input");
        kotlin.jvm.internal.p.g((Object) allowListFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) function1, "$addExclusionToRecycler");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        int value = f.d6;
        android.view.View view2 = view.findViewById(value);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) view2;
        kotlin.jvm.internal.p.d((Object) constructLEIT);
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j$a$a item2 = new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j$a$a(allowListFragment, constructLEIT, dialog, function1);
        c.b(constructLEIT, (a) item2);
        item.e = view2;
    }

    public final void b(s item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        kotlin.jvm.internal.G item2 = this.e;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment = this.i;
        kotlin.jvm.functions.Function1 function1 = this.j;
        k item3 = new k(item2, allowListFragment, function1);
        item.a((i) item3);
    }

    public Object invoke(Object object) {
        s item = (s) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
