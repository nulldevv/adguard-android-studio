package com.adguard.android.ui.fragment.preferences.filters;

/** FilterDetailsFragment.kt */
public final class FilterDetailsFragment$h extends N4.x {
    public final boolean g;
    public final X4.a h;
    public final com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment i;

    public FilterDetailsFragment$h(com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment, int value, boolean flag, X4.a colorStrategy) {
        super((t7.o) new com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h$a(colorStrategy, flag, filterDetailsFragment, value), (t7.a) null, (kotlin.jvm.functions.Function1) com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h$b.e, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h$c(flag, colorStrategy), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.i = filterDetailsFragment;
        this.g = flag;
        this.h = colorStrategy;
    }

    public static final X4.a i(com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h item) {
        return item.h;
    }

    public final boolean j() {
        return this.g;
    }
}
