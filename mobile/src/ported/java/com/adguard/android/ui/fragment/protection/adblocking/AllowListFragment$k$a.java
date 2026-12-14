package com.adguard.android.ui.fragment.protection.adblocking;
import y4.b;
import t7.a;
import e7.E;
import e2.m;
import e.f;
import W4.c;
import D4.s;
import D4.i;

/** AllowListFragment.kt */
public final class AllowListFragment$k$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final String i;
    public final com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment j;
    public final boolean k;
    public final kotlin.jvm.functions.Function1 l;

    public AllowListFragment$k$a(kotlin.jvm.internal.G item, String text, com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment, boolean flag, kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = item;
        this.i = text;
        this.j = allowListFragment;
        this.k = flag;
        this.l = function1;
    }

    public static void a(kotlin.jvm.internal.G item, String text, com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment, boolean flag, kotlin.jvm.functions.Function1 function1, android.view.View view, b item2) {
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$a.c(item, text, allowListFragment, flag, function1, view, item2);
    }

    public static final void c(kotlin.jvm.internal.G item, String text, com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment, boolean flag, kotlin.jvm.functions.Function1 function1, android.view.View view, b dialog) {
        kotlin.jvm.internal.p.g((Object) item, "$input");
        kotlin.jvm.internal.p.g((Object) text, "$exclusion");
        kotlin.jvm.internal.p.g((Object) allowListFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) function1, "$editRuleInRecycler");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        int value = f.d6;
        android.view.View view2 = view.findViewById(value);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) view2;
        if (constructLEIT == null) {
            item.e = null;
            return;
        }
        constructLEIT.setText((CharSequence) text);
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$a$a item2 = new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$a$a(allowListFragment, text, constructLEIT, flag, dialog, function1);
        c.b(constructLEIT, (a) item2);
        item.e = constructLEIT;
    }

    public final void b(s item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        kotlin.jvm.internal.G item2 = this.e;
        String text = this.i;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment = this.j;
        boolean flag = this.k;
        kotlin.jvm.functions.Function1 function1 = this.l;
        m item3 = new m(item2, text, allowListFragment, flag, function1);
        item.a((i) item3);
    }

    public Object invoke(Object object) {
        s item = (s) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
