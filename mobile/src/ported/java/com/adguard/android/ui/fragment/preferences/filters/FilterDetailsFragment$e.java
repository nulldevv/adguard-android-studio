package com.adguard.android.ui.fragment.preferences.filters;

/** FilterDetailsFragment.kt */
public final class FilterDetailsFragment$e extends N4.v {
    public final X4.a g;

    public FilterDetailsFragment$e(String sourceUrl, X4.a colorStrategy) {
        super((t7.o) new com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$e$a(sourceUrl, colorStrategy), (t7.a) null, (kotlin.jvm.functions.Function1) com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$e$b.e, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$e$c(colorStrategy), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) sourceUrl, "sourceUrl");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.g = colorStrategy;
    }

    public static final X4.a i(com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$e item) {
        return item.g;
    }
}
