package com.adguard.android.ui.fragment.statistics;

/** FilterRequestsFragment.kt */
public final class FilterRequestsFragment$e$g$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.FilterRequestsFragment e;
    public final d3.a i;

    public FilterRequestsFragment$e$g$a$a(com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment, d3.a item) {
        super(1);
        this.e = filterRequestsFragment;
        this.i = item;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment = this.e;
        V2.k item = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.L(filterRequestsFragment);
        d3.a item2 = this.i;
        item.w(item2, flag);
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment2 = this.e;
        C5.b item3 = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.M(filterRequestsFragment2);
        Object object = item3.a();
        t7.a item4 = (t7.a) object;
        if (item4 == null) {
            return;
        }
        item4.invoke();
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
