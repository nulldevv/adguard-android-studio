package com.adguard.android.ui.fragment.tv;

/** TvAppsManagementFragment.kt */
public final class TvAppsManagementFragment$a$a extends kotlin.jvm.internal.r implements B6.o {
    public final b2.e$c e;
    public final com.adguard.android.ui.fragment.tv.TvAppsManagementFragment i;
    public final y4.a j;

    public TvAppsManagementFragment$a$a(b2.e$c item, com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment, y4.a item2) {
        super(3);
        this.e = item;
        this.i = tvAppsManagementFragment;
        this.j = item2;
    }

    public static void a(L3.v$a item, com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment, android.view.View view, boolean flag) {
        com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a$a.c(item, tvAppsManagementFragment, view, flag);
    }

    public static final void c(L3.v$a item, com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment, android.view.View view, boolean flag) {
        kotlin.jvm.internal.p.f((Object) item, "$this_bind");
        kotlin.jvm.internal.p.f((Object) tvAppsManagementFragment, "this$0");
        int value = item.a();
        if (value != 2) {
            return;
        }
        if (!flag) {
            return;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView = com.adguard.android.ui.fragment.tv.TvAppsManagementFragment.p(tvAppsManagementFragment);
        if (recyclerView == null) {
            return;
        }
        recyclerView.smoothScrollToPosition(0);
    }

    public final void b(L3.v$a item, com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS view, L3.n$b item2) {
        kotlin.jvm.internal.p.f((Object) item, "$this$bind");
        kotlin.jvm.internal.p.f((Object) view, "view");
        kotlin.jvm.internal.p.f((Object) item2, "<anonymous parameter 1>");
        b2.e$c item3 = this.e;
        h.d$d item4 = item3.a();
        String text = item4.a();
        view.setMiddleTitle(text);
        com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment = this.i;
        t4.n item5 = com.adguard.android.ui.fragment.tv.TvAppsManagementFragment.n(tvAppsManagementFragment);
        b2.e$c item6 = this.e;
        h.d$d item7 = item6.a();
        String text2 = item7.b();
        Object object = item5.b((Object) text2);
        A4.b item8 = (A4.b) object;
        if (item8 == null) {
            j4.d$a.b((j4.d) view, (android.graphics.drawable.Drawable) null, false, 2, (Object) null);
            b2.e$c item9 = this.e;
            boolean flag = item9.b();
            com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment2 = this.i;
            b2.e$c item10 = this.e;
            y4.a item11 = this.j;
            com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a$a$a item12 = new com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a$a$a(tvAppsManagementFragment2, item10, item11);
            view.k(flag, (kotlin.jvm.functions.Function1) item12);
            com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment3 = this.i;
            G1.g item13 = new G1.g(item, tvAppsManagementFragment3);
            ((android.view.View) view).setOnFocusChangeListener((android.view.View.OnFocusChangeListener) item13);
            return;
        }
        android.graphics.drawable.Drawable drawable = item8.a();
        j4.d$a.b((j4.d) view, drawable, false, 2, (Object) null);
        b2.e$c item14 = this.e;
        boolean flag2 = item14.b();
        com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment4 = this.i;
        b2.e$c item15 = this.e;
        y4.a item16 = this.j;
        com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a$a$a item17 = new com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a$a$a(tvAppsManagementFragment4, item15, item16);
        view.k(flag2, (kotlin.jvm.functions.Function1) item17);
        com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment5 = this.i;
        G1.g item18 = new G1.g(item, tvAppsManagementFragment5);
        ((android.view.View) view).setOnFocusChangeListener((android.view.View.OnFocusChangeListener) item18);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        L3.v$a item = (L3.v$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS = (com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS) object2;
        L3.n$b item2 = (L3.n$b) object3;
        this.b(item, tvConstructITS, item2);
        m6.E item3 = m6.E.a;
        return item3;
    }
}
