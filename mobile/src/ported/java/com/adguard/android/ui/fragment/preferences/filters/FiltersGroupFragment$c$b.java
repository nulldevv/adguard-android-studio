package com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt */
public final class FiltersGroupFragment$c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final p1.d e;

    public FiltersGroupFragment$c$b(p1.d item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        p1.d item = it.k();
        int value = item.b();
        p1.d item2 = this.e;
        int value2 = item2.b();
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c item = (com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
