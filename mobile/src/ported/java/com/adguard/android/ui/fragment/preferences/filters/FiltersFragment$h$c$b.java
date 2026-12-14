package com.adguard.android.ui.fragment.preferences.filters;

/** FiltersFragment.kt */
public final class FiltersFragment$h$c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.ui.fragment.preferences.filters.FiltersFragment e;

    public FiltersFragment$h$c$b(com.adguard.android.ui.fragment.preferences.filters.FiltersFragment filtersFragment) {
        super(2);
        this.e = filtersFragment;
    }

    public final Boolean a(N4.S item, String query) {
        kotlin.jvm.internal.p.g((Object) item, "$this$filterWithNormalizedQuery");
        kotlin.jvm.internal.p.g((Object) query, "query");
        com.adguard.android.ui.fragment.preferences.filters.FiltersFragment filtersFragment = this.e;
        boolean flag = com.adguard.android.ui.fragment.preferences.filters.FiltersFragment.C(filtersFragment, query, item);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object, Object object2) {
        N4.S item = (N4.S) object;
        String text = (String) object2;
        Boolean item2 = this.a(item, text);
        return item2;
    }
}
