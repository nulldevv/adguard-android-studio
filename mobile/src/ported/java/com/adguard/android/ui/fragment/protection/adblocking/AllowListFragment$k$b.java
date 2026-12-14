package com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt */
public final class AllowListFragment$k$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment i;
    public final String j;
    public final boolean k;
    public final kotlin.jvm.functions.Function1 l;

    public AllowListFragment$k$b(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment, String text, boolean flag, kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = item;
        this.i = allowListFragment;
        this.j = text;
        this.k = flag;
        this.l = function1;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        kotlin.jvm.internal.G item2 = this.e;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment = this.i;
        String text = this.j;
        boolean flag = this.k;
        kotlin.jvm.functions.Function1 function1 = this.l;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$b$a item3 = new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$b$a(item2, allowListFragment, text, flag, function1);
        item.q((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
