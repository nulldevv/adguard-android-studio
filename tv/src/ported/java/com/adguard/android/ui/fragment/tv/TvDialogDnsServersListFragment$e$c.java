package com.adguard.android.ui.fragment.tv;

/** TvDialogDnsServersListFragment.kt */
public final class TvDialogDnsServersListFragment$e$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final L2.b e;
    public final y4.a i;

    public TvDialogDnsServersListFragment$e$c(L2.b item, y4.a item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final Boolean a(com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        L2.b item = it.h();
        String text = item.b();
        L2.b item2 = this.e;
        String text2 = item2.b();
        boolean flag = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        L2.b item3 = it.h();
        java.util.List list = item3.d();
        L2.b item4 = this.e;
        java.util.List list2 = item4.d();
        boolean flag2 = kotlin.jvm.internal.p.a((Object) list, (Object) list2);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        y4.a item5 = it.g();
        Object object = item5.a();
        Boolean item6 = (Boolean) object;
        boolean flag3 = item6.booleanValue();
        y4.a item7 = this.i;
        Object object2 = item7.a();
        Boolean item8 = (Boolean) object2;
        boolean flag4 = item8.booleanValue();
        if (flag3 != flag4) {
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
