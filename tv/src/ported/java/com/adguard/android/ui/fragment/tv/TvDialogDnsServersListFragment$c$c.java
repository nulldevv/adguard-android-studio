package com.adguard.android.ui.fragment.tv;

/** TvDialogDnsServersListFragment.kt */
public final class TvDialogDnsServersListFragment$c$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final y4.a e;

    public TvDialogDnsServersListFragment$c$c(y4.a item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$c it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        y4.a item = it.h();
        Object object = item.a();
        Boolean item2 = (Boolean) object;
        boolean flag = item2.booleanValue();
        y4.a item3 = this.e;
        Object object2 = item3.a();
        Boolean item4 = (Boolean) object2;
        boolean flag2 = item4.booleanValue();
        if (flag != flag2) {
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
