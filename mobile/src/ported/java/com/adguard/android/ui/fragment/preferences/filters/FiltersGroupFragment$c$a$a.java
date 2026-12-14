package com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt */
public final class FiltersGroupFragment$c$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment e;
    public final p1.d i;
    public final boolean j;
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS k;
    public final C5.a l;

    public FiltersGroupFragment$c$a$a(com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment, p1.d item, boolean flag, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS, C5.a item2) {
        super(1);
        this.e = filtersGroupFragment;
        this.i = item;
        this.j = flag;
        this.k = constructITDS;
        this.l = item2;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment = this.e;
        p1.d item = this.i;
        p1.a item2 = item.a();
        com.adguard.android.model.filter.FilterGroup filterGroup = item2.c();
        boolean flag2 = com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.A(filtersGroupFragment, filterGroup);
        if (!flag2) {
            com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment2 = this.e;
            com.adguard.android.model.filter.FilterGroup filterGroup2 = com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.w(filtersGroupFragment2);
            if (filterGroup2 == null) {
                return;
            }
            com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment3 = this.e;
            p1.d item3 = this.i;
            C5.a item4 = this.l;
            I2.z item5 = com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.E(filtersGroupFragment3);
            item5.v(filterGroup2, item3, flag);
            Boolean item6 = Boolean.valueOf(flag);
            item4.b((Object) item6);
            return;
        }
        boolean flag3 = this.j;
        if (flag3) {
            com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment4 = this.e;
            com.adguard.android.model.filter.FilterGroup filterGroup3 = com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.w(filtersGroupFragment4);
            if (filterGroup3 == null) {
                return;
            }
            com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment5 = this.e;
            p1.d item7 = this.i;
            C5.a item8 = this.l;
            I2.z item9 = com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.E(filtersGroupFragment5);
            item9.v(filterGroup3, item7, flag);
            Boolean item10 = Boolean.valueOf(flag);
            item8.b((Object) item10);
            return;
        }
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS = this.k;
        constructITDS.setCheckedQuietly(false);
        g5.k item11 = g5.k.a;
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment6 = this.e;
        android.content.Context context = ((androidx.fragment.app.Fragment) filtersGroupFragment6).getContext();
        Class type = com.adguard.android.ui.activity.PromoActivity.class;
        g5.k.x(item11, context, type, (android.os.Bundle) null, (android.content.Intent) null, (android.net.Uri) null, 0, 60, (Object) null);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
