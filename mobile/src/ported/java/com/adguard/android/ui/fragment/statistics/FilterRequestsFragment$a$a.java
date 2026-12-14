package com.adguard.android.ui.fragment.statistics;
import t7.o;
import e7.E;
import e.l;
import V2.k;
import V2.i;
import N4.e0$a;
import N4.P$b;
import C5.b;

/** FilterRequestsFragment.kt */
public final class FilterRequestsFragment$a$a extends kotlin.jvm.internal.r implements o {
    public final com.adguard.android.ui.fragment.statistics.FilterRequestsFragment e;

    public FilterRequestsFragment$a$a(com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment) {
        super(3);
        this.e = filterRequestsFragment;
    }

    public final void a(e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = l.E7;
        view.setMiddleTitle(value);
        int value2 = l.E7;
        view.setCompoundButtonTalkback(value2);
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment = this.e;
        k item3 = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.L(filterRequestsFragment);
        i item4 = item3.d();
        com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c item5 = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.P(filterRequestsFragment, item4);
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment2 = this.e;
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$a$a$a item6 = new com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$a$a$a(filterRequestsFragment2, view);
        view.t(item5, (kotlin.jvm.functions.Function1) item6);
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment3 = this.e;
        b item7 = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.D(filterRequestsFragment3);
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment4 = this.e;
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$a$a$b item8 = new com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$a$a$b(view, filterRequestsFragment4);
        item7.e((Object) item8);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI constructHTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI) object2;
        P$b item2 = (P$b) object3;
        this.a(item, constructHTI, item2);
        E item3 = E.a;
        return item3;
    }
}
