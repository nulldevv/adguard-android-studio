package com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt */
public final class FiltersGroupFragment$i$h extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.model.filter.FilterGroup e;
    public final com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment i;

    public FiltersGroupFragment$i$h(com.adguard.android.model.filter.FilterGroup filterGroup, com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment) {
        super(0);
        this.e = filterGroup;
        this.i = filtersGroupFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.model.filter.FilterGroup filterGroup = this.e;
        com.adguard.android.model.filter.FilterGroup filterGroup2 = com.adguard.android.model.filter.FilterGroup.Custom;
        if (filterGroup != filterGroup2) {
            return;
        }
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment = this.i;
        I2.z item = com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.E(filtersGroupFragment);
        z.e item2 = z.e.FullVersionRequiredToastNotification;
        ((M5.a) item).b((J3.k) item2, (J3.k) null);
    }
}
