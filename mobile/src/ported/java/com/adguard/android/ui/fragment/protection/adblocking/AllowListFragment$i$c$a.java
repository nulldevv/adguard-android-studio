package com.adguard.android.ui.fragment.protection.adblocking;
import t7.o;
import i5.d;
import e7.E;
import e.l;
import N4.d0;
import N4.a0;

/** AllowListFragment.kt */
public final class AllowListFragment$i$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function2 e;
    public final o i;

    public AllowListFragment$i$c$a(kotlin.jvm.functions.Function2 function2, o item) {
        super(1);
        this.e = function2;
        this.i = item;
    }

    public final void a(d0 item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$remove");
        kotlin.jvm.internal.G item2 = new kotlin.jvm.internal.G();
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a$d item3 = com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a$d.e;
        item2.e = item3;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a$a item4 = com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a$a.e;
        ((a0) item).i((kotlin.jvm.functions.Function1) item4);
        kotlin.jvm.functions.Function2 function2 = this.e;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a$b item5 = new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a$b(function2, item2);
        ((a0) item).a((kotlin.jvm.functions.Function1) item5);
        o item6 = this.i;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a$c item7 = new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a$c(item6, item2);
        ((a0) item).j((kotlin.jvm.functions.Function1) item7);
        d item8 = ((a0) item).f();
        int value = l.A1;
        item8.h(value);
    }

    public Object invoke(Object object) {
        d0 item = (d0) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
