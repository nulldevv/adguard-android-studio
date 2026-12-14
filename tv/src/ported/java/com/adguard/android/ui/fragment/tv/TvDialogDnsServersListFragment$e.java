package com.adguard.android.ui.fragment.tv;

/** TvDialogDnsServersListFragment.kt */
public final class TvDialogDnsServersListFragment$e extends com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$j {
    public L2.b g;
    public final y4.a h;
    public final y4.a i;
    public final com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment j;

    public TvDialogDnsServersListFragment$e(com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment, L2.b server, y4.a selected, y4.a newCustomDnsServer) {
        super((B6.o) new com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e$a(newCustomDnsServer, server, selected, tvDialogDnsServersListFragment), (B6.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e$b(server), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e$c(server, selected), 2, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) server, "server");
        kotlin.jvm.internal.p.f((Object) selected, "selected");
        kotlin.jvm.internal.p.f((Object) newCustomDnsServer, "newCustomDnsServer");
        this.j = tvDialogDnsServersListFragment;
        this.g = server;
        this.h = selected;
        this.i = newCustomDnsServer;
    }

    public final y4.a g() {
        return this.h;
    }

    public final L2.b h() {
        return this.g;
    }
}
