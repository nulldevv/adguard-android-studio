package com.adguard.android.ui.fragment.preferences.filters;

/** FilterDetailsFragment.kt */
public final class FilterDetailsFragment$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment e;
    public final p1.d i;

    public FilterDetailsFragment$m(com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment, p1.d item) {
        super(1);
        this.e = filterDetailsFragment;
        this.i = item;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment = this.e;
        I2.x item = com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment.K(filterDetailsFragment);
        p1.d item2 = this.i;
        item.l(item2, flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
