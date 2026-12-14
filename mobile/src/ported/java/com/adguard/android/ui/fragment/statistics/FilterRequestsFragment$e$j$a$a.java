package com.adguard.android.ui.fragment.statistics;

/** FilterRequestsFragment.kt */
public final class FilterRequestsFragment$e$j$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.FilterRequestsFragment e;

    public FilterRequestsFragment$e$j$a$a(com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment) {
        super(1);
        this.e = filterRequestsFragment;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment = this.e;
        V2.k item = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.L(filterRequestsFragment);
        item.y(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
