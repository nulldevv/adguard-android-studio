package com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt */
public final class FiltersGroupFragment$i$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment e;
    public final com.adguard.android.model.filter.FilterGroup i;
    public final C5.b j;

    public FiltersGroupFragment$i$a(com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment, com.adguard.android.model.filter.FilterGroup filterGroup, C5.b item) {
        super(0);
        this.e = filtersGroupFragment;
        this.i = filterGroup;
        this.j = item;
    }

    public final Boolean invokeTyped() {
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment = this.e;
        com.adguard.android.model.filter.FilterGroup filterGroup = this.i;
        boolean flag = com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.A(filtersGroupFragment, filterGroup);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        C5.b item = this.j;
        Object object = item.a();
        I2.z$a item2 = (I2.z$a) object;
        if (item2 == null) {
            return Boolean.valueOf(false);
        }
        boolean flag2 = item2.f();
        if (flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
