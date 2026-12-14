package com.adguard.android.ui.fragment.statistics;

/** FilterRequestsFragment.kt */
public final class FilterRequestsFragment$g$a$a$c$a extends kotlin.jvm.internal.r implements t7.o {
    public final t1.c e;
    public final com.adguard.android.ui.fragment.statistics.FilterRequestsFragment i;
    public final y4.b j;

    public FilterRequestsFragment$g$a$a$c$a(t1.c item, com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment, y4.b item2) {
        super(3);
        this.e = item;
        this.i = filterRequestsFragment;
        this.j = item2;
    }

    public static void a(com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment, t1.c item, y4.b item2, android.view.View view) {
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$g$a$a$c$a.c(filterRequestsFragment, item, item2, view);
    }

    public static final void c(com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment, t1.c item, y4.b item2, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) filterRequestsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$company");
        kotlin.jvm.internal.p.g((Object) item2, "$dialog");
        V2.k item3 = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.L(filterRequestsFragment);
        String text = item.e();
        item3.s(text, true);
        ((y4.d) item2).dismiss();
    }

    public final void b(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        t1.c item3 = this.e;
        String text = item3.c();
        view.setMiddleTitle(text);
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment = this.i;
        t1.c item4 = this.e;
        y4.b item5 = this.j;
        l2.W item6 = new l2.W(filterRequestsFragment, item4, item5);
        ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener((android.view.View.OnClickListener) item6);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.b(item, constructITI, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
