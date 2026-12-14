package com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt */
public final class FiltersGroupFragment$c extends N4.q {
    public final p1.d g;
    public final C5.a h;
    public final X4.a i;
    public final com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment j;

    public FiltersGroupFragment$c(com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment, p1.d item, boolean flag, C5.a item2, X4.a item3) {
        super((t7.o) new com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c$a(filtersGroupFragment, item, item2, flag, item3), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c$b(item), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c$c(item2, item3), false, 18, (kotlin.jvm.internal.h) null);
        this.j = filtersGroupFragment;
        this.g = item;
        this.h = item2;
        this.i = item3;
    }

    public FiltersGroupFragment$c(com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment, p1.d filterWithMeta, boolean flag, X4.a colorStrategy) {
        this(filtersGroupFragment, filterWithMeta, flag, new C5.a((Object) Boolean.valueOf(filterWithMeta.c().a())), colorStrategy);
        kotlin.jvm.internal.p.g((Object) filterWithMeta, "filterWithMeta");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
    }

    public final X4.a i() {
        return this.i;
    }

    public final C5.a j() {
        return this.h;
    }

    public final p1.d k() {
        return this.g;
    }
}
