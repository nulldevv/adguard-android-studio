package com.adguard.android.ui.fragment.statistics;
import y4.d$c;
import i5.d;
import e7.E;
import e.l;
import e.g;
import N4.Q;
import C4.f;
import C4.b;
import C4.a;

/** FilterRequestsFragment.kt */
public final class FilterRequestsFragment$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;
    public final com.adguard.android.ui.fragment.statistics.FilterRequestsFragment i;

    public FilterRequestsFragment$f(java.util.List list, com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment) {
        super(1);
        this.e = list;
        this.i = filterRequestsFragment;
    }

    public static void a(com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment, y4.b item) {
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f.c(filterRequestsFragment, item);
    }

    public static final void c(com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment, y4.b it) {
        kotlin.jvm.internal.p.g((Object) filterRequestsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) it, "it");
        Q item = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.H(filterRequestsFragment);
        if (item == null) {
            return;
        }
        item.a();
    }

    public final void b(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.o7;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.n7;
        item3.g(value2);
        int value3 = g.p5;
        java.util.List list = this.e;
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment = this.i;
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a item4 = new com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a(list, filterRequestsFragment);
        item.C(value3, (kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment2 = this.i;
        l2.Q item5 = new l2.Q(filterRequestsFragment2);
        ((a) item).w((d$c) item5);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
