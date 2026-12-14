package com.adguard.android.ui.fragment.preferences.filters;

/** FiltersFragment.kt */
public final class FiltersFragment$d extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public FiltersFragment$d(Object object) {
        super(2, object, com.adguard.android.ui.fragment.preferences.filters.FiltersFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
    }

    public final void b(int value, android.os.Bundle bundle) {
        Object object = this.receiver;
        com.adguard.android.ui.fragment.preferences.filters.FiltersFragment filtersFragment = (com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) object;
        com.adguard.android.ui.fragment.preferences.filters.FiltersFragment.G(filtersFragment, value, bundle);
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        int value = number.intValue();
        android.os.Bundle bundle = (android.os.Bundle) object2;
        this.b(value, bundle);
        e7.E item = e7.E.a;
        return item;
    }
}
