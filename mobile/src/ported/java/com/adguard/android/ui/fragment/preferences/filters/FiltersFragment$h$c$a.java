package com.adguard.android.ui.fragment.preferences.filters;

/** FiltersFragment.kt */
public final class FiltersFragment$h$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.filters.FiltersFragment e;
    public final C5.b i;

    public FiltersFragment$h$c$a(com.adguard.android.ui.fragment.preferences.filters.FiltersFragment filtersFragment, C5.b item) {
        super(1);
        this.e = filtersFragment;
        this.i = item;
    }

    public final void a(N4.V item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$entitiesToFilter");
        com.adguard.android.ui.fragment.preferences.filters.FiltersFragment filtersFragment = this.e;
        C5.b item2 = this.i;
        com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$c$a$a item3 = new com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$c$a$a(filtersFragment, item2);
        item.d((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        N4.V item = (N4.V) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
