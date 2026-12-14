package com.adguard.android.ui.fragment.preferences.filters;
import t7.o;
import p5.m;
import p1.d;
import e7.E;
import e.f;
import X4.b;
import X1.j;
import N4.e0$a;
import N4.P$b;
import I2.z;
import C5.a;

/** FiltersGroupFragment.kt */
public final class FiltersGroupFragment$c$a extends kotlin.jvm.internal.r implements o {
    public final com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment e;
    public final d i;
    public final a j;
    public final boolean k;
    public final X4.a l;

    public FiltersGroupFragment$c$a(com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment, d item, a item2, boolean flag, X4.a item3) {
        super(3);
        this.e = filtersGroupFragment;
        this.i = item;
        this.j = item2;
        this.k = flag;
        this.l = item3;
    }

    public static void a(com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment, d item, android.view.View view) {
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c$a.c(filtersGroupFragment, item, view);
    }

    public static final void c(com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment, d item, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) filtersGroupFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$filterWithMeta");
        int value = f.s;
        android.os.Bundle bundle = new android.os.Bundle();
        int value2 = item.b();
        ((android.os.BaseBundle) bundle).putInt("filter_id", value2);
        E item2 = E.a;
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.F(filtersGroupFragment, value, bundle);
    }

    public final void b(e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment = this.e;
        z item3 = com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.E(filtersGroupFragment);
        d item4 = this.i;
        p1.a item5 = item4.a();
        String text = item3.l(item5);
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment2 = this.e;
        d item6 = this.i;
        p1.a item7 = item6.a();
        String text2 = com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.x(filtersGroupFragment2, item7);
        view.t((CharSequence) text, (CharSequence) text2);
        view.setMiddleTitleSingleLine(true);
        a item8 = this.j;
        Object object = item8.a();
        Boolean item9 = (Boolean) object;
        boolean flag = item9.booleanValue();
        if (!flag) {
            view.setCheckedQuietly(false);
            com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment3 = this.e;
            d item10 = this.i;
            boolean flag2 = this.k;
            a item11 = this.j;
            com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c$a$a item12 = new com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c$a$a(filtersGroupFragment3, item10, flag2, view, item11);
            view.setOnSwitchCheckedChangeListener((kotlin.jvm.functions.Function1) item12);
            view.setSwitchTalkback(text);
            com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment4 = this.e;
            d item13 = this.i;
            j item14 = new j(filtersGroupFragment4, item13);
            ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener((android.view.View.OnClickListener) item14);
            X4.a item15 = this.l;
            b.h((m) view, item15);
            return;
        }
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment5 = this.e;
        d item16 = this.i;
        p1.a item17 = item16.a();
        com.adguard.android.model.filter.FilterGroup filterGroup = item17.c();
        boolean flag3 = com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.A(filtersGroupFragment5, filterGroup);
        if (!flag3) {
            view.setCheckedQuietly(true);
            com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment6 = this.e;
            d item18 = this.i;
            boolean flag4 = this.k;
            a item19 = this.j;
            com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c$a$a item20 = new com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c$a$a(filtersGroupFragment6, item18, flag4, view, item19);
            view.setOnSwitchCheckedChangeListener((kotlin.jvm.functions.Function1) item20);
            view.setSwitchTalkback(text);
            com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment7 = this.e;
            d item21 = this.i;
            j item22 = new j(filtersGroupFragment7, item21);
            ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener((android.view.View.OnClickListener) item22);
            X4.a item23 = this.l;
            b.h((m) view, item23);
            return;
        }
        boolean flag5 = this.k;
        if (!flag5) {
            view.setCheckedQuietly(false);
            com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment8 = this.e;
            d item24 = this.i;
            boolean flag6 = this.k;
            a item25 = this.j;
            com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c$a$a item26 = new com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c$a$a(filtersGroupFragment8, item24, flag6, view, item25);
            view.setOnSwitchCheckedChangeListener((kotlin.jvm.functions.Function1) item26);
            view.setSwitchTalkback(text);
            com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment9 = this.e;
            d item27 = this.i;
            j item28 = new j(filtersGroupFragment9, item27);
            ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener((android.view.View.OnClickListener) item28);
            X4.a item29 = this.l;
            b.h((m) view, item29);
            return;
        }
        view.setCheckedQuietly(true);
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment10 = this.e;
        d item30 = this.i;
        boolean flag7 = this.k;
        a item31 = this.j;
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c$a$a item32 = new com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c$a$a(filtersGroupFragment10, item30, flag7, view, item31);
        view.setOnSwitchCheckedChangeListener((kotlin.jvm.functions.Function1) item32);
        view.setSwitchTalkback(text);
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment11 = this.e;
        d item33 = this.i;
        j item34 = new j(filtersGroupFragment11, item33);
        ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener((android.view.View.OnClickListener) item34);
        X4.a item35 = this.l;
        b.h((m) view, item35);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) object2;
        P$b item2 = (P$b) object3;
        this.b(item, constructITDS, item2);
        E item3 = E.a;
        return item3;
    }
}
