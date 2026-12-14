package com.adguard.android.ui.fragment.tv;

/** TvDialogDnsServersListFragment.kt */
public final class TvDialogDnsServersListFragment$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment e;

    public TvDialogDnsServersListFragment$k(com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment) {
        super(1);
        this.e = tvDialogDnsServersListFragment;
    }

    public final void a(y4.b configurationHolder) {
        kotlin.jvm.internal.p.f((Object) configurationHolder, "configurationHolder");
        com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment = this.e;
        L3.o item = com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment.s(tvDialogDnsServersListFragment);
        if (item == null) {
            com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment2 = this.e;
            androidx.recyclerview.widget.RecyclerView recyclerView = com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment.w(tvDialogDnsServersListFragment2);
            if (recyclerView == null) {
                com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment.A(tvDialogDnsServersListFragment2, (L3.o) null);
                Object object = configurationHolder.a();
                b2.o$c item2 = (b2.o$c) object;
                if (item2 == null) {
                    if (0 == 0) {
                        return;
                    }
                    com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment3 = this.e;
                    com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment.z(tvDialogDnsServersListFragment3);
                    return;
                }
                L2.b item3 = item2.d();
                if (item3 == null) {
                    return;
                }
                com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment4 = this.e;
                com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment.z(tvDialogDnsServersListFragment4);
                return;
            }
            com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment5 = this.e;
            L3.o item4 = com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment.B(tvDialogDnsServersListFragment5, recyclerView, configurationHolder);
            com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment.A(tvDialogDnsServersListFragment2, item4);
            Object object2 = configurationHolder.a();
            b2.o$c item5 = (b2.o$c) object2;
            if (item5 == null) {
                if (0 == 0) {
                    return;
                }
                com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment6 = this.e;
                com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment.z(tvDialogDnsServersListFragment6);
                return;
            }
            L2.b item6 = item5.d();
            if (item6 == null) {
                return;
            }
            com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment7 = this.e;
            com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment.z(tvDialogDnsServersListFragment7);
            return;
        }
        item.a();
    }

    public Object invoke(Object object) {
        y4.b item = (y4.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
