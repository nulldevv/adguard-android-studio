package com.adguard.android.ui.fragment.statistics;
import t7.o;
import e7.E;
import e.l;
import V2.k;
import N4.e0$a;
import N4.P$b;

/** FilterRequestsFragment.kt */
public final class FilterRequestsFragment$e$j$a extends kotlin.jvm.internal.r implements o {
    public final com.adguard.android.ui.fragment.statistics.FilterRequestsFragment e;

    public FilterRequestsFragment$e$j$a(com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment) {
        super(3);
        this.e = filterRequestsFragment;
    }

    public final void a(e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = l.Y7;
        view.setMiddleTitle(value);
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment = this.e;
        k item3 = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.L(filterRequestsFragment);
        boolean flag = item3.n();
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment2 = this.e;
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$j$a$a item4 = new com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$j$a$a(filterRequestsFragment2);
        view.t(flag, (kotlin.jvm.functions.Function1) item4);
        int value2 = l.Y7;
        view.setCompoundButtonTalkback(value2);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI constructCTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) object2;
        P$b item2 = (P$b) object3;
        this.a(item, constructCTI, item2);
        E item3 = E.a;
        return item3;
    }
}
