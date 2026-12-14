package com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt */
public final class FiltersGroupFragment$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment e;

    public FiltersGroupFragment$a$a$a(com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment) {
        super(1);
        this.e = filtersGroupFragment;
    }

    public final D.a a(String url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment = this.e;
        return com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.H(filtersGroupFragment, url);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        D.a item = this.a(text);
        return item;
    }
}
