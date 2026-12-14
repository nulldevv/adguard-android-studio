package com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt */
public final class FiltersGroupFragment$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;

    public FiltersGroupFragment$a$c(boolean flag) {
        super(1);
        this.e = flag;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = this.e;
        boolean flag2 = com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a.i(it);
        if (flag != flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a item = (com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
