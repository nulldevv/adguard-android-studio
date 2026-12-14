package com.adguard.android.ui.fragment.protection.adblocking;
import y4.d$b;
import y4.b;
import i5.d;
import e7.E;
import e.l;
import D4.j;
import D4.e;

/** AllowListFragment.kt */
public final class AllowListFragment$j$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment i;
    public final kotlin.jvm.functions.Function1 j;

    public AllowListFragment$j$b$a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment, kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = item;
        this.i = allowListFragment;
        this.j = function1;
    }

    public static void a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment, kotlin.jvm.functions.Function1 function1, b item2, j item3) {
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j$b$a.c(item, allowListFragment, function1, item2, item3);
    }

    public static final void c(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment, kotlin.jvm.functions.Function1 function1, b dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) item, "$input");
        kotlin.jvm.internal.p.g((Object) allowListFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) function1, "$addExclusionToRecycler");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        Object object = item.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object;
        if (constructLEIT != null) {
            com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j$b$a$a item3 = new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j$b$a$a(function1);
            com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment.D(allowListFragment, constructLEIT, (kotlin.jvm.functions.Function1) item3, dialog);
            return;
        }
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.d();
        int value = l.j1;
        item2.h(value);
        kotlin.jvm.internal.G item3 = this.e;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment = this.i;
        kotlin.jvm.functions.Function1 function1 = this.j;
        e2.l item4 = new e2.l(item3, allowListFragment, function1);
        item.e((d$b) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
