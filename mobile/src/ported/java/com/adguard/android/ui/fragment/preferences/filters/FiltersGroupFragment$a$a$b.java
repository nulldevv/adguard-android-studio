package com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt */
public final class FiltersGroupFragment$a$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment e;

    public FiltersGroupFragment$a$a$b(com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment) {
        super(2);
        this.e = filtersGroupFragment;
    }

    public final void a(D.a filterInfo, boolean flag) {
        kotlin.jvm.internal.p.g((Object) filterInfo, "filterInfo");
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment = this.e;
        I2.z item = com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.E(filtersGroupFragment);
        item.f(filterInfo, flag);
    }

    public Object invoke(Object object, Object object2) {
        D.a item = (D.a) object;
        Boolean item2 = (Boolean) object2;
        boolean flag = item2.booleanValue();
        this.a(item, flag);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
