package com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt */
public final class FiltersGroupFragment$n$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment e;
    public final int i;

    public FiltersGroupFragment$n$a(com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment, int value) {
        super(1);
        this.e = filtersGroupFragment;
        this.i = value;
    }

    public final void a(F4.d item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$onStart");
        item.c(true);
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment = this.e;
        int value = this.i;
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$a$a item2 = new com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$a$a(filtersGroupFragment, value);
        item.b((kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object) {
        F4.d item = (F4.d) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
