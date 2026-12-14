package com.adguard.android.ui.fragment.preferences.filters;

/** FilterDetailsFragment.kt */
public final class FilterDetailsFragment$h$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment e;
    public final int i;

    public FilterDetailsFragment$h$a$a(com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment, int value) {
        super(1);
        this.e = filterDetailsFragment;
        this.i = value;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment = this.e;
        I2.x item = com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment.K(filterDetailsFragment);
        int value = this.i;
        item.o(value, flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
