package com.adguard.android.ui.fragment.statistics;
import y4.b;
import l2.V;
import e7.E;
import e.f;
import N4.T;
import N4.K;
import D4.s;
import D4.i;

/** FilterRequestsFragment.kt */
public final class FilterRequestsFragment$g$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;
    public final com.adguard.android.ui.fragment.statistics.FilterRequestsFragment i;

    public FilterRequestsFragment$g$a(java.util.List list, com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment) {
        super(1);
        this.e = list;
        this.i = filterRequestsFragment;
    }

    public static void a(java.util.List list, com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment, android.view.View view, b item) {
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$g$a.c(list, filterRequestsFragment, view, item);
    }

    private static final void c(java.util.List list, com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment, android.view.View view, b dialog) {
        kotlin.jvm.internal.p.g((Object) list, "$companies");
        kotlin.jvm.internal.p.g((Object) filterRequestsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        int value = f.z8;
        android.view.View view2 = view.findViewById(value);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) view2;
        int value2 = f.U7;
        android.view.View view3 = view.findViewById(value2);
        androidx.recyclerview.widget.RecyclerView recyclerView = (androidx.recyclerview.widget.RecyclerView) view3;
        if (recyclerView != null) {
            com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$g$a$a item = new com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$g$a$a(constructLEIT, list, filterRequestsFragment, dialog);
            K.d(recyclerView, (T) null, (kotlin.jvm.functions.Function1) item, 2, (Object) null);
            return;
        }
    }

    public final void b(s item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        item.c(true);
        java.util.List list = this.e;
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment = this.i;
        V item2 = new V(list, filterRequestsFragment);
        item.a((i) item2);
    }

    public Object invoke(Object object) {
        s item = (s) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
