package com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt */
public final class AllowListFragment$i$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function2 e;
    public final t7.o i;
    public final t7.o j;

    public AllowListFragment$i$c(kotlin.jvm.functions.Function2 function2, t7.o item, t7.o item2) {
        super(1);
        this.e = function2;
        this.i = item;
        this.j = item2;
    }

    public final void a(N4.b0 item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$onSwipe");
        N4.Z item2 = N4.Z.Left;
        kotlin.jvm.functions.Function2 function2 = this.e;
        t7.o item3 = this.i;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a item4 = new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a(function2, item3);
        item.c(item2, (kotlin.jvm.functions.Function1) item4);
        N4.Z item5 = N4.Z.Right;
        t7.o item6 = this.j;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$b item7 = new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$b(item6);
        item.a(item5, (kotlin.jvm.functions.Function1) item7);
    }

    public Object invoke(Object object) {
        N4.b0 item = (N4.b0) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
