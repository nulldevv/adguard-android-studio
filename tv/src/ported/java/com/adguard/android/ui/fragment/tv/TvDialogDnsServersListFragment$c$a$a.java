package com.adguard.android.ui.fragment.tv;

/** TvDialogDnsServersListFragment.kt */
public final class TvDialogDnsServersListFragment$c$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment e;
    public final L2.a i;
    public final y4.a j;

    public TvDialogDnsServersListFragment$c$a$a(com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment, L2.a item, y4.a item2) {
        super(1);
        this.e = tvDialogDnsServersListFragment;
        this.i = item;
        this.j = item2;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment = this.e;
        b2.o item = com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment.y(tvDialogDnsServersListFragment);
        L2.a item2 = this.i;
        item.l(item2);
        y4.a item3 = this.j;
        Boolean item4 = Boolean.valueOf(flag);
        item3.b((Object) item4);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
