package com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt */
public final class FiltersGroupFragment$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.b e;
    public final com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment i;
    public final androidx.recyclerview.widget.RecyclerView j;

    public FiltersGroupFragment$m(C5.b item, com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment, androidx.recyclerview.widget.RecyclerView recyclerView) {
        super(1);
        this.e = item;
        this.i = filtersGroupFragment;
        this.j = recyclerView;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        C5.b item2 = this.e;
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment = this.i;
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$a item3 = new com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$a(item2, filtersGroupFragment);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item3);
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$b item4 = com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$b.e;
        ((N4.a) item).q((kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$e item5 = new com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$e();
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$c item6 = com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$c.e;
        ((N4.a) item).x((N4.S) item5, (kotlin.jvm.functions.Function1) item6);
        C5.b item7 = this.e;
        Object object = item7.a();
        I2.z$a item8 = (I2.z$a) object;
        if (item8 == null) {
            com.adguard.android.model.filter.FilterGroup filterGroup = com.adguard.android.model.filter.FilterGroup.Custom;
            if (null != filterGroup) {
                return;
            }
            androidx.recyclerview.widget.RecyclerView recyclerView = this.j;
            com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment2 = this.i;
            com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d item9 = new com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d(recyclerView, filtersGroupFragment2);
            ((N4.a) item).v((kotlin.jvm.functions.Function1) item9);
            return;
        }
        com.adguard.android.model.filter.FilterGroup filterGroup2 = item8.d();
        com.adguard.android.model.filter.FilterGroup filterGroup3 = com.adguard.android.model.filter.FilterGroup.Custom;
        if (filterGroup2 != filterGroup3) {
            return;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.j;
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment3 = this.i;
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d item10 = new com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d(recyclerView2, filtersGroupFragment3);
        ((N4.a) item).v((kotlin.jvm.functions.Function1) item10);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
