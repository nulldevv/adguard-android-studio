package com.adguard.android.ui.fragment.tv;

/** TvAppsManagementFragment.kt */
public final class TvAppsManagementFragment$b$a extends kotlin.jvm.internal.r implements B6.o {
    public final b2.e$b e;
    public final y4.a i;
    public final com.adguard.android.ui.fragment.tv.TvAppsManagementFragment j;

    public TvAppsManagementFragment$b$a(b2.e$b item, y4.a item2, com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment) {
        super(3);
        this.e = item;
        this.i = item2;
        this.j = tvAppsManagementFragment;
    }

    public static void a(L3.v$a item, com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment, android.view.View view, boolean flag) {
        com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$a.c(item, tvAppsManagementFragment, view, flag);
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
        b2.e$b item3 = this.e;
        java.util.List list = item3.a();
        android.content.Context context = ((android.view.View) view).getContext();
        String text = g.a.a(list, context);
        view.setMiddleTitle(text);
        b2.e$b item4 = this.e;
        java.util.List list2 = item4.a();
        Object object = n6.q.o0(list2);
        h.d$d item5 = (h.d$d) object;
        if (item5 == null) {
            android.content.Context context2 = ((android.view.View) view).getContext();
            int value = l2.d.a;
            android.graphics.drawable.Drawable drawable = androidx.core.content.ContextCompat.getDrawable(context2, value);
            j4.d$a.b((j4.d) view, drawable, false, 2, (Object) null);
            y4.a item6 = this.i;
            Object object2 = item6.a();
            Boolean item7 = (Boolean) object2;
            boolean flag = item7.booleanValue();
            com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment = this.j;
            b2.e$b item8 = this.e;
            y4.a item9 = this.i;
            com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$a$a item10 = new com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$a$a(tvAppsManagementFragment, item8, item9);
            view.k(flag, (kotlin.jvm.functions.Function1) item10);
            com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment2 = this.j;
            G1.h item11 = new G1.h(item, tvAppsManagementFragment2);
            ((android.view.View) view).setOnFocusChangeListener((android.view.View.OnFocusChangeListener) item11);
            return;
        }
        String text2 = item5.b();
        if (text2 == null) {
            android.content.Context context3 = ((android.view.View) view).getContext();
            int value2 = l2.d.a;
            android.graphics.drawable.Drawable drawable2 = androidx.core.content.ContextCompat.getDrawable(context3, value2);
            j4.d$a.b((j4.d) view, drawable2, false, 2, (Object) null);
            y4.a item12 = this.i;
            Object object3 = item12.a();
            Boolean item13 = (Boolean) object3;
            boolean flag2 = item13.booleanValue();
            com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment3 = this.j;
            b2.e$b item14 = this.e;
            y4.a item15 = this.i;
            com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$a$a item16 = new com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$a$a(tvAppsManagementFragment3, item14, item15);
            view.k(flag2, (kotlin.jvm.functions.Function1) item16);
            com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment4 = this.j;
            G1.h item17 = new G1.h(item, tvAppsManagementFragment4);
            ((android.view.View) view).setOnFocusChangeListener((android.view.View.OnFocusChangeListener) item17);
            return;
        }
        com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment5 = this.j;
        t4.n item18 = com.adguard.android.ui.fragment.tv.TvAppsManagementFragment.n(tvAppsManagementFragment5);
        Object object4 = item18.b((Object) text2);
        A4.b item19 = (A4.b) object4;
        if (item19 == null) {
            if (0 != 0) {
                j4.d$a.b((j4.d) view, (android.graphics.drawable.Drawable) null, false, 2, (Object) null);
                y4.a item20 = this.i;
                Object object5 = item20.a();
                Boolean item21 = (Boolean) object5;
                boolean flag3 = item21.booleanValue();
                com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment6 = this.j;
                b2.e$b item22 = this.e;
                y4.a item23 = this.i;
                com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$a$a item24 = new com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$a$a(tvAppsManagementFragment6, item22, item23);
                view.k(flag3, (kotlin.jvm.functions.Function1) item24);
                com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment7 = this.j;
                G1.h item25 = new G1.h(item, tvAppsManagementFragment7);
                ((android.view.View) view).setOnFocusChangeListener((android.view.View.OnFocusChangeListener) item25);
                return;
            }
            android.content.Context context4 = ((android.view.View) view).getContext();
            int value3 = l2.d.a;
            android.graphics.drawable.Drawable drawable3 = androidx.core.content.ContextCompat.getDrawable(context4, value3);
            j4.d$a.b((j4.d) view, drawable3, false, 2, (Object) null);
            y4.a item26 = this.i;
            Object object6 = item26.a();
            Boolean item27 = (Boolean) object6;
            boolean flag4 = item27.booleanValue();
            com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment8 = this.j;
            b2.e$b item28 = this.e;
            y4.a item29 = this.i;
            com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$a$a item30 = new com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$a$a(tvAppsManagementFragment8, item28, item29);
            view.k(flag4, (kotlin.jvm.functions.Function1) item30);
            com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment9 = this.j;
            G1.h item31 = new G1.h(item, tvAppsManagementFragment9);
            ((android.view.View) view).setOnFocusChangeListener((android.view.View.OnFocusChangeListener) item31);
            return;
        }
        android.graphics.drawable.Drawable drawable4 = item19.a();
        if (drawable4 != null) {
            j4.d$a.b((j4.d) view, drawable4, false, 2, (Object) null);
            y4.a item32 = this.i;
            Object object7 = item32.a();
            Boolean item33 = (Boolean) object7;
            boolean flag5 = item33.booleanValue();
            com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment10 = this.j;
            b2.e$b item34 = this.e;
            y4.a item35 = this.i;
            com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$a$a item36 = new com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$a$a(tvAppsManagementFragment10, item34, item35);
            view.k(flag5, (kotlin.jvm.functions.Function1) item36);
            com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment11 = this.j;
            G1.h item37 = new G1.h(item, tvAppsManagementFragment11);
            ((android.view.View) view).setOnFocusChangeListener((android.view.View.OnFocusChangeListener) item37);
            return;
        }
        android.content.Context context5 = ((android.view.View) view).getContext();
        int value4 = l2.d.a;
        android.graphics.drawable.Drawable drawable5 = androidx.core.content.ContextCompat.getDrawable(context5, value4);
        j4.d$a.b((j4.d) view, drawable5, false, 2, (Object) null);
        y4.a item38 = this.i;
        Object object8 = item38.a();
        Boolean item39 = (Boolean) object8;
        boolean flag6 = item39.booleanValue();
        com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment12 = this.j;
        b2.e$b item40 = this.e;
        y4.a item41 = this.i;
        com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$a$a item42 = new com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$a$a(tvAppsManagementFragment12, item40, item41);
        view.k(flag6, (kotlin.jvm.functions.Function1) item42);
        com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment13 = this.j;
        G1.h item43 = new G1.h(item, tvAppsManagementFragment13);
        ((android.view.View) view).setOnFocusChangeListener((android.view.View.OnFocusChangeListener) item43);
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
