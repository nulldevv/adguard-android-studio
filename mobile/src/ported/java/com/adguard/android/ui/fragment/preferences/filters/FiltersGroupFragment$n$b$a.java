package com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt */
public final class FiltersGroupFragment$n$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment e;

    public FiltersGroupFragment$n$b$a(com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment) {
        super(1);
        this.e = filtersGroupFragment;
    }

    public final void a(C4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$invoke");
        i5.d item2 = item.d();
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment = this.e;
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$a$a item3 = new com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$a$a(filtersGroupFragment);
        item2.j((kotlin.jvm.functions.Function1) item3);
        item.h(true);
    }

    public Object invoke(Object object) {
        C4.e item = (C4.e) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
