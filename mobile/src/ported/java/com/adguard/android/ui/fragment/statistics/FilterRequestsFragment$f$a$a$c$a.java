package com.adguard.android.ui.fragment.statistics;

/** FilterRequestsFragment.kt */
public final class FilterRequestsFragment$f$a$a$c$a extends kotlin.jvm.internal.r implements t7.o {
    public final com.adguard.android.ui.fragment.statistics.FilterRequestsFragment e;
    public final h.d$d i;
    public final y4.b j;

    public FilterRequestsFragment$f$a$a$c$a(com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment, h.d$d item, y4.b item2) {
        super(3);
        this.e = filterRequestsFragment;
        this.i = item;
        this.j = item2;
    }

    public static void a(com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment, h.d$d item, y4.b item2, android.view.View view) {
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$c$a.c(filterRequestsFragment, item, item2, view);
    }

    public static final void c(com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment, h.d$d item, y4.b item2, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) filterRequestsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$app");
        kotlin.jvm.internal.p.g((Object) item2, "$dialog");
        V2.k item3 = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.L(filterRequestsFragment);
        String text = item.b();
        item3.r(text, true);
        ((y4.d) item2).dismiss();
    }

    public final void b(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment = this.e;
        x5.n item3 = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.G(filterRequestsFragment);
        h.d$d item4 = this.i;
        String text = item4.b();
        Object object = item3.i((Object) text);
        E5.b item5 = (E5.b) object;
        if (item5 == null) {
            p5.l$a.b((p5.l) view, (android.graphics.drawable.Drawable) null, false, 2, (Object) null);
            h.d$d item6 = this.i;
            String text2 = item6.a();
            view.setMiddleTitle(text2);
            com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment2 = this.e;
            h.d$d item7 = this.i;
            y4.b item8 = this.j;
            l2.T item9 = new l2.T(filterRequestsFragment2, item7, item8);
            ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener((android.view.View.OnClickListener) item9);
            return;
        }
        android.graphics.drawable.Drawable drawable = item5.a();
        p5.l$a.b((p5.l) view, drawable, false, 2, (Object) null);
        h.d$d item10 = this.i;
        String text3 = item10.a();
        view.setMiddleTitle(text3);
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment3 = this.e;
        h.d$d item11 = this.i;
        y4.b item12 = this.j;
        l2.T item13 = new l2.T(filterRequestsFragment3, item11, item12);
        ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener((android.view.View.OnClickListener) item13);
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
