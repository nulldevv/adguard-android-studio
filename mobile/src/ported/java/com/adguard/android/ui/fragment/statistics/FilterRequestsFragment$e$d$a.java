package com.adguard.android.ui.fragment.statistics;

/** FilterRequestsFragment.kt */
public final class FilterRequestsFragment$e$d$a extends kotlin.jvm.internal.r implements t7.o {
    public final int e;
    public final com.adguard.android.ui.fragment.statistics.FilterRequestsFragment i;
    public final G.e j;

    public FilterRequestsFragment$e$d$a(int value, com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment, G.e item) {
        super(3);
        this.e = value;
        this.i = filterRequestsFragment;
        this.j = item;
    }

    public final void a(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = this.e;
        view.setMiddleTitle(value);
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment = this.i;
        V2.k item3 = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.L(filterRequestsFragment);
        java.util.Set set = item3.g();
        G.e item4 = this.j;
        boolean flag = set.contains((Object) item4);
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment2 = this.i;
        G.e item5 = this.j;
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$d$a$a item6 = new com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$d$a$a(filterRequestsFragment2, item5);
        view.t(flag, (kotlin.jvm.functions.Function1) item6);
        int value2 = this.e;
        view.setCompoundButtonTalkback(value2);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI constructCTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.a(item, constructCTI, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
