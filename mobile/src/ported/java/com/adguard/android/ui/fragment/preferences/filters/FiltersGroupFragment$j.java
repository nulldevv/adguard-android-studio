package com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt */
public final class FiltersGroupFragment$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment e;
    public final androidx.recyclerview.widget.RecyclerView i;
    public final com.adguard.android.model.filter.FilterGroup j;

    public FiltersGroupFragment$j(com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment, androidx.recyclerview.widget.RecyclerView recyclerView, com.adguard.android.model.filter.FilterGroup filterGroup) {
        super(1);
        this.e = filtersGroupFragment;
        this.i = recyclerView;
        this.j = filterGroup;
    }

    public final void a(I2.z$b item) {
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) filtersGroupFragment).getActivity();
        C5.c item2 = new C5.c((Object) fragmentActivity);
        java.util.List list = item.a();
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment2 = this.e;
        D1.h item3 = com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.y(filtersGroupFragment2);
        String text = item3.i();
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment3 = this.e;
        p0.a item4 = com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.z(filtersGroupFragment3);
        androidx.recyclerview.widget.RecyclerView recyclerView = this.i;
        kotlin.jvm.internal.p.f((Object) recyclerView, "$recyclerView");
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment4 = this.e;
        com.adguard.android.model.filter.FilterGroup filterGroup = this.j;
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$j$a item5 = new com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$j$a(filtersGroupFragment4, item, filterGroup);
        u2.g.f((u2.f) filtersGroupFragment, item2, list, text, item4, (android.view.View) recyclerView, (t7.a) null, (t7.a) null, (t7.a) item5, 96, (Object) null);
    }

    public Object invoke(Object object) {
        I2.z$b item = (I2.z$b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
