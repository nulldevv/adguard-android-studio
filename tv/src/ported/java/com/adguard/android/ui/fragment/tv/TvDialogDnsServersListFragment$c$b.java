package com.adguard.android.ui.fragment.tv;

/** TvDialogDnsServersListFragment.kt */
public final class TvDialogDnsServersListFragment$c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final L2.a e;

    public TvDialogDnsServersListFragment$c$b(L2.a item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$c it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        L2.a item = it.g();
        int value = item.c();
        L2.a item2 = this.e;
        int value2 = item2.c();
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$c item = (com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$c) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
