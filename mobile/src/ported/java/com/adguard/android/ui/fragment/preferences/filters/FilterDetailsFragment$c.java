package com.adguard.android.ui.fragment.preferences.filters;

/** FilterDetailsFragment.kt */
public final class FilterDetailsFragment$c extends N4.v {
    public final String g;
    public final X4.a h;

    public FilterDetailsFragment$c(String date, X4.a colorStrategy) {
        super((t7.o) new com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$c$a(date, colorStrategy), (t7.a) null, (kotlin.jvm.functions.Function1) com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$c$b.e, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$c$c(date, colorStrategy), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) date, "date");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.g = date;
        this.h = colorStrategy;
    }

    public static final X4.a i(com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$c item) {
        return item.h;
    }

    public static final String j(com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$c item) {
        return item.g;
    }
}
