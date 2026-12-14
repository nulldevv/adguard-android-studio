package com.adguard.android.ui.fragment.tv;

/** TvDialogDnsServersListFragment.kt */
public final class TvDialogDnsServersListFragment$c extends com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$j {
    public final L2.a g;
    public final y4.a h;
    public final boolean i;
    public final com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment j;

    public TvDialogDnsServersListFragment$c(com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment, L2.a provider, y4.a selected, boolean flag) {
        super((B6.o) new com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$c$a(provider, tvDialogDnsServersListFragment, selected, flag), (B6.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$c$b(provider), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$c$c(selected), 2, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) provider, "provider");
        kotlin.jvm.internal.p.f((Object) selected, "selected");
        this.j = tvDialogDnsServersListFragment;
        this.g = provider;
        this.h = selected;
        this.i = flag;
    }

    public final L2.a g() {
        return this.g;
    }

    public final y4.a h() {
        return this.h;
    }
}
