package com.adguard.android.ui.fragment.preferences.filters;

/** FiltersFragment.kt */
public final class FiltersFragment$h$c$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.filters.FiltersFragment e;
    public final C5.b i;

    public FiltersFragment$h$c$a$a(com.adguard.android.ui.fragment.preferences.filters.FiltersFragment filtersFragment, C5.b item) {
        super(1);
        this.e = filtersFragment;
        this.i = item;
    }

    public final java.util.List a(java.util.List it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.preferences.filters.FiltersFragment filtersFragment = this.e;
        C5.b item = this.i;
        return com.adguard.android.ui.fragment.preferences.filters.FiltersFragment.J(filtersFragment, it, item);
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        java.util.List list2 = this.a(list);
        return list2;
    }
}
