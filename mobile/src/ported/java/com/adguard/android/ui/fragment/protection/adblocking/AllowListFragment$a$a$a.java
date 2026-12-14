package com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt */
public final class AllowListFragment$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N4.P$b e;
    public final com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment i;
    public final kotlin.jvm.functions.Function2 j;
    public final X4.a k;

    public AllowListFragment$a$a$a(N4.P$b item, com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment, kotlin.jvm.functions.Function2 function2, X4.a item2) {
        super(1);
        this.e = item;
        this.i = allowListFragment;
        this.j = function2;
        this.k = item2;
    }

    public final void a(String rule) {
        kotlin.jvm.internal.p.g((Object) rule, "rule");
        N4.P$b item = this.e;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment = this.i;
        kotlin.jvm.functions.Function2 function2 = this.j;
        X4.a item2 = this.k;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b item3 = new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b(allowListFragment, rule, true, function2, item2);
        item.f((N4.S) item3);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        e7.E item = e7.E.a;
        return item;
    }
}
