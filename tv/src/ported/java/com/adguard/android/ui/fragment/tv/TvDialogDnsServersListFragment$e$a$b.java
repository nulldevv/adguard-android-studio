package com.adguard.android.ui.fragment.tv;

/** View.kt */
public final class TvDialogDnsServersListFragment$e$a$b implements Runnable {
    public final android.view.View e;
    public final com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITR i;
    public final com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment j;
    public final y4.a k;

    public TvDialogDnsServersListFragment$e$a$b(android.view.View view, com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITR tvConstructITR, com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment, y4.a item) {
        this.e = view;
        this.i = tvConstructITR;
        this.j = tvDialogDnsServersListFragment;
        this.k = item;
    }

    public final void run() {
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITR tvConstructITR = this.i;
        ((android.view.View) tvConstructITR).requestFocus();
        com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment = this.j;
        androidx.recyclerview.widget.RecyclerView recyclerView = com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment.w(tvDialogDnsServersListFragment);
        if (recyclerView == null) {
            y4.a item = this.k;
            Boolean item2 = Boolean.FALSE;
            item.b((Object) item2);
            return;
        }
        recyclerView.stopScroll();
        y4.a item3 = this.k;
        Boolean item4 = Boolean.FALSE;
        item3.b((Object) item4);
    }
}
