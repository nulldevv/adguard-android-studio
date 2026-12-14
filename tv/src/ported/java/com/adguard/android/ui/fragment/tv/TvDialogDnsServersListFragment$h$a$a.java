package com.adguard.android.ui.fragment.tv;

/** TvDialogDnsServersListFragment.kt */
public final class TvDialogDnsServersListFragment$h$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment e;
    public final y4.a i;

    public TvDialogDnsServersListFragment$h$a$a(com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment, y4.a item) {
        super(1);
        this.e = tvDialogDnsServersListFragment;
        this.i = item;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment = this.e;
        b2.o item = com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment.y(tvDialogDnsServersListFragment);
        item.n();
        y4.a item2 = this.i;
        Boolean item3 = Boolean.valueOf(flag);
        item2.b((Object) item3);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
