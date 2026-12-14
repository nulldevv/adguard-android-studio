package com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt */
public final class AllowListFragment$b extends N4.n {
    public final C5.a g;
    public final C5.a h;
    public final X4.a i;
    public final com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment j;

    public AllowListFragment$b(com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment, C5.a item, C5.a item2, kotlin.jvm.functions.Function2 function2, X4.a item3) {
        super((t7.o) new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b$a(item, item2, allowListFragment, item3, function2), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b$b(item), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b$c(item, item3), false, 18, (kotlin.jvm.internal.h) null);
        this.j = allowListFragment;
        this.g = item;
        this.h = item2;
        this.i = item3;
    }

    public AllowListFragment$b(com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment, String host, boolean flag, kotlin.jvm.functions.Function2 setExclusionState, X4.a colorStrategy) {
        this(allowListFragment, new C5.a((Object) host), new C5.a((Object) Boolean.valueOf(flag)), setExclusionState, colorStrategy);
        kotlin.jvm.internal.p.g((Object) host, "host");
        kotlin.jvm.internal.p.g((Object) setExclusionState, "setExclusionState");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
    }

    public final X4.a i() {
        return this.i;
    }

    public final C5.a j() {
        return this.h;
    }

    public final C5.a k() {
        return this.g;
    }
}
