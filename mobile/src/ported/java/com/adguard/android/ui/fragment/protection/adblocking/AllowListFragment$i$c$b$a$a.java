package com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt */
public final class AllowListFragment$i$c$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b e;

    public AllowListFragment$i$c$b$a$a(com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b item) {
        super(1);
        this.e = item;
    }

    public final void a(String rule) {
        kotlin.jvm.internal.p.g((Object) rule, "rule");
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b item = this.e;
        C5.a item2 = item.k();
        item2.b((Object) rule);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        e7.E item = e7.E.a;
        return item;
    }
}
