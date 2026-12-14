package com.adguard.android.ui.fragment.tv;

/** TvDialogDnsServersListFragment.kt */
public final class TvDialogDnsServersListFragment$e$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final L2.b e;

    public TvDialogDnsServersListFragment$e$b(L2.b item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        L2.b item = it.h();
        int value = item.a();
        L2.b item2 = this.e;
        int value2 = item2.a();
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e item = (com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
