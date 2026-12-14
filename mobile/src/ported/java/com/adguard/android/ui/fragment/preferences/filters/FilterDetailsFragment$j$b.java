package com.adguard.android.ui.fragment.preferences.filters;

/** FilterDetailsFragment.kt */
public final class FilterDetailsFragment$j$b extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment e;
    public final com.adguard.android.model.filter.FilterGroup i;
    public final C5.b j;

    public FilterDetailsFragment$j$b(com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment, com.adguard.android.model.filter.FilterGroup filterGroup, C5.b item) {
        super(0);
        this.e = filterDetailsFragment;
        this.i = filterGroup;
        this.j = item;
    }

    public final Boolean invokeTyped() {
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment = this.e;
        com.adguard.android.model.filter.FilterGroup filterGroup = this.i;
        boolean flag = com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment.H(filterDetailsFragment, filterGroup);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        C5.b item = this.j;
        Object object = item.a();
        I2.x$a item2 = (I2.x$a) object;
        if (item2 == null) {
            return Boolean.valueOf(false);
        }
        boolean flag2 = item2.g();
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
