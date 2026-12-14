package com.adguard.android.ui.fragment.statistics;

/** FilterRequestsFragment.kt */
public final class FilterRequestsFragment$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.FilterRequestsFragment e;
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI i;

    public FilterRequestsFragment$a$a$a(com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment, com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI constructHTI) {
        super(1);
        this.e = filterRequestsFragment;
        this.i = constructHTI;
    }

    public final void a(com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c item) {
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 0>");
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment = this.e;
        V2.k item2 = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.L(filterRequestsFragment);
        item2.z();
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI constructHTI = this.i;
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment2 = this.e;
        V2.k item3 = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.L(filterRequestsFragment2);
        V2.i item4 = item3.d();
        com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c item5 = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.P(filterRequestsFragment2, item4);
        constructHTI.setStateQuietly(item5);
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment3 = this.e;
        C5.b item6 = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.F(filterRequestsFragment3);
        Object object = item6.a();
        kotlin.jvm.functions.Function1 function1 = (kotlin.jvm.functions.Function1) object;
        if (function1 == null) {
            com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment4 = this.e;
            C5.b item7 = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.E(filterRequestsFragment4);
            Object object2 = item7.a();
            kotlin.jvm.functions.Function1 function12 = (kotlin.jvm.functions.Function1) object2;
            if (function12 == null) {
                return;
            }
            com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment5 = this.e;
            V2.k item8 = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.L(filterRequestsFragment5);
            java.util.Set set = item8.g();
            G.e item9 = G.e.Connection;
            boolean flag = set.contains((Object) item9);
            Boolean item10 = Boolean.valueOf(flag);
            function12.invoke((Object) item10);
            return;
        }
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment6 = this.e;
        V2.k item11 = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.L(filterRequestsFragment6);
        java.util.Set set2 = item11.g();
        G.e item12 = G.e.Firewall;
        boolean flag2 = set2.contains((Object) item12);
        Boolean item13 = Boolean.valueOf(flag2);
        function1.invoke((Object) item13);
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment7 = this.e;
        C5.b item14 = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.E(filterRequestsFragment7);
        Object object3 = item14.a();
        kotlin.jvm.functions.Function1 function13 = (kotlin.jvm.functions.Function1) object3;
        if (function13 == null) {
            return;
        }
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment8 = this.e;
        V2.k item15 = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.L(filterRequestsFragment8);
        java.util.Set set3 = item15.g();
        G.e item16 = G.e.Connection;
        boolean flag3 = set3.contains((Object) item16);
        Boolean item17 = Boolean.valueOf(flag3);
        function13.invoke((Object) item17);
    }

    public Object invoke(Object object) {
        com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c item = (com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
