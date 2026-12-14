package com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt */
public final class AllowListFragment$j$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment i;
    public final kotlin.jvm.functions.Function1 j;

    public AllowListFragment$j$b(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment, kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = item;
        this.i = allowListFragment;
        this.j = function1;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        kotlin.jvm.internal.G item2 = this.e;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment = this.i;
        kotlin.jvm.functions.Function1 function1 = this.j;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j$b$a item3 = new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j$b$a(item2, allowListFragment, function1);
        item.q((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
